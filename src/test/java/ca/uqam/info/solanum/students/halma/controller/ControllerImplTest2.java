package ca.uqam.info.solanum.students.halma.controller;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.Test;

public class ControllerImplTest2 {
  @Test
  public void testGetPlayerMovesWithDerniereCaseSautee() throws Exception {
    // Création d'un modèle avec 3 joueurs
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    StarModelFactory factory = new StarModelFactory();
    ModelImpl model = (ModelImpl) factory.createModel(2, players);
    // Création du contrôleur
    ControllerImpl controller = new ControllerImpl(model);
    // Obtenir des cases valides du plateau
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> allFields = board.getAllFields();
    // Trouver trois cases adjacentes
    Field origine = null;
    Field voisin = null;
    Field saute = null;
    // Chercher simplement trois cases qui forment un chemin de saut valide
    for (Field f : allFields) {
      Set<Field> neighbours = board.getNeighbours(f);
      if (!neighbours.isEmpty()) {
        origine = f;
        voisin = neighbours.iterator().next(); // Premier voisin
        saute = board.getExtendedNeighbour(origine, voisin);
        if (saute != null) {
          break;
        }
      }
    }
    assertNotNull("Impossible de trouver des cases valides pour le test", origine);
    assertNotNull("Impossible de trouver des cases valides pour le test", voisin);
    assertNotNull("Impossible de trouver des cases valides pour le test", saute);
    // Nettoyer les cases pour notre test
    try {
      model.clearField(origine);
    } catch (Exception e) { /* Ignorer */ }
    try {
      model.clearField(voisin);
    } catch (Exception e) { /* Ignorer */ }
    try {
      model.clearField(saute);
    } catch (Exception e) { /* Ignorer */ }
    // Placer un pion du joueur actuel sur l'origine
    int currentPlayer = model.getCurrentPlayer();
    model.occupyField(currentPlayer, origine);
    // Placer un pion adverse sur le voisin
    int adversaire = (currentPlayer + 1) % players.length;
    model.occupyField(adversaire, voisin);
    // S'assurer que la case de destination est libre
    assertTrue("La case de destination doit être libre", model.isClear(saute));
    // Exécuter le saut
    Move sautMove = new Move(origine, saute, true);
    controller.performMove(sautMove);
    // Vérifier les mouvements possibles
    List<Move> mouvementsPossibles = controller.getPlayerMoves();
    assertFalse("La liste des mouvements possibles ne devrait pas être vide",
        mouvementsPossibles.isEmpty());
    // Vérifier qu'un mouvement de fin de saut existe
    boolean finDeSautTrouvee = false;
    for (Move move : mouvementsPossibles) {
      if (move.origin().equals(saute) && move.target().equals(saute) && !move.jump()) {
        finDeSautTrouvee = true;
        break;
      }
    }
    assertTrue("La liste des mouvements devrait contenir un mouvement de fin de saut",
        finDeSautTrouvee);
  }

  @Test
  public void testPeutSauterVers() throws Exception {
    // Création d'un modèle réel avec StarModelFactory
    StarModelFactory factory = new StarModelFactory();
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    ModelImpl model = (ModelImpl) factory.createModel(2, players);
    // Création du contrôleur avec le modèle
    ControllerImpl controller = new ControllerImpl(model);
    // Accès à la méthode privée peutSauterVers par réflexion
    Method peutSauterVersMethod = ControllerImpl.class.getDeclaredMethod(
        "peutSauterVers",
        Field.class,
        Field.class,
        Field.class,
        Set.class
    );
    peutSauterVersMethod.setAccessible(true);
    // Obtenir des cases valides du plateau
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> allFields = board.getAllFields();
    // Trouver 3 cases adjacentes pour notre test
    Field courant = null;
    Field voisin = null;
    Field saute = null;
    // Parcourir toutes les cases pour trouver un ensemble valide pour le test
    for (Field f : allFields) {
      Set<Field> neighbours = board.getNeighbours(f);
      if (!neighbours.isEmpty()) {
        for (Field n : neighbours) {
          Field potentialSaute = board.getExtendedNeighbour(f, n);
          if (potentialSaute != null) {
            courant = f;
            voisin = n;
            saute = potentialSaute;
            break;
          }
        }
        if (saute != null) {
          break;
        }
      }
    }
    // Vérifier que nous avons trouvé des cases valides
    assertNotNull("Impossible de trouver des cases valides pour le test", courant);
    assertNotNull("Impossible de trouver des cases valides pour le test", voisin);
    assertNotNull("Impossible de trouver des cases valides pour le test", saute);
    // Préparation des données pour le test
    Set<Field> visites = new HashSet<>();
    // Occuper la case voisine avec le joueur 1
    try {
      model.clearField(voisin);
    } catch (Exception e) {
      // Ignorer si la case n'était pas occupée
    }
    model.occupyField(1, voisin);
    // S'assurer que la case de destination est libre
    try {
      model.clearField(saute);
    } catch (Exception e) {
      // Ignorer si la case n'était pas occupée
    }
    // Vérifier que le voisin est bien occupé et que la destination est libre
    assertFalse("La case voisine doit être occupée", model.isClear(voisin));
    assertTrue("La case de destination doit être libre", model.isClear(saute));
    // Exécuter la méthode avec ces paramètres
    boolean resultat = (boolean) peutSauterVersMethod.invoke(
        controller, courant, voisin, saute, visites
    );
    // Vérifier que le saut est valide
    assertTrue("Le saut devrait être valide avec ces paramètres", resultat);
  }
}