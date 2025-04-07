package ca.uqam.info.solanum.students.halma.controller;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.util.Set;
import org.junit.Test;

public class ControllerImplTest3 {
  @Test
  public void testPerformMoveSimpleDeplacement() {
    // Création d'un modèle pour le test
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    StarModelFactory factory = new StarModelFactory();
    ModelImpl model = (ModelImpl) factory.createModel(2, players);
    // Création du contrôleur avec le modèle
    ControllerImpl controller = new ControllerImpl(model);
    // Obtenir des cases valides du plateau
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> allFields = board.getAllFields();
    // Trouver deux cases adjacentes
    Field origine = null;
    Field voisin = null;
    for (Field field : allFields) {
      Set<Field> neighbours = board.getNeighbours(field);
      if (!neighbours.isEmpty()) {
        origine = field;
        voisin = neighbours.iterator().next(); // Premier voisin
        break;
      }
    }
    assertNotNull("Impossible de trouver des cases valides pour le test", origine);
    assertNotNull("Impossible de trouver des cases valides pour le test", voisin);
    // Nettoyer les cases pour notre test
    try {
      model.clearField(origine);
    } catch (Exception e) { /* Ignorer */ }
    try {
      model.clearField(voisin);
    } catch (Exception e) { /* Ignorer */ }
    // Noter le joueur actuel
    int currentPlayer = model.getCurrentPlayer();
    // Placer un pion du joueur actuel sur l'origine
    model.occupyField(currentPlayer, origine);
    // Vérifier que le pion est bien placé
    assertTrue(model.getPlayerFields(currentPlayer).contains(origine));
    assertTrue(model.isClear(voisin));
    // Créer un mouvement simple (non-saut)
    Move simpleMove = new Move(origine, voisin, false);
    // Exécuter le mouvement
    controller.performMove(simpleMove);
    // Vérifier que le pion a été déplacé
    assertFalse(model.getPlayerFields(currentPlayer).contains(origine));
    // Le joueur actuel devrait avoir changé car c'est un déplacement simple
    int nouveauJoueur = model.getCurrentPlayer();
    assertNotEquals("Le joueur actuel devrait avoir changé après un déplacement simple",
        currentPlayer, nouveauJoueur);
  }

  @Test
  public void testPerformMoveFinSequenceSaut() {
    // Création d'un modèle pour le test
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    StarModelFactory factory = new StarModelFactory();
    ModelImpl model = (ModelImpl) factory.createModel(2, players);
    // Création du contrôleur avec le modèle
    ControllerImpl controller = new ControllerImpl(model);
    // Obtenir des cases valides du plateau
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> allFields = board.getAllFields();
    // Trouver trois cases adjacentes pour simuler un saut
    Field origine = null;
    Field voisin = null;
    Field saute = null;
    for (Field field : allFields) {
      Set<Field> neighbours = board.getNeighbours(field);
      if (!neighbours.isEmpty()) {
        for (Field n : neighbours) {
          Field potentialSaute = board.getExtendedNeighbour(field, n);
          if (potentialSaute != null) {
            origine = field;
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
    assertNotNull("Impossible de trouver des cases valides pour le test", origine);
    assertNotNull("Impossible de trouver des cases valides pour le test", voisin);
    assertNotNull("Impossible de trouver des cases valides pour le test", saute);
    // Nettoyer les cases pour notre test
    try {
      if (!model.isClear(origine)) {
        model.clearField(origine);
      }
    } catch (Exception e) { /* Ignorer */ }
    try {
      if (!model.isClear(voisin)) {
        model.clearField(voisin);
      }
    } catch (Exception e) { /* Ignorer */ }
    try {
      if (!model.isClear(saute)) {
        model.clearField(saute);
      }
    } catch (Exception e) { /* Ignorer */ }
    // Noter le joueur actuel
    int currentPlayer = model.getCurrentPlayer();
    // Placer un pion du joueur actuel sur l'origine
    model.occupyField(currentPlayer, origine);
    // Placer un pion adverse sur le voisin
    int adversaire = (currentPlayer + 1) % players.length;
    model.occupyField(adversaire, voisin);
    // Vérifier que les pions sont bien placés
    assertTrue(model.getPlayerFields(currentPlayer).contains(origine));
    assertTrue(model.getPlayerFields(adversaire).contains(voisin));
    assertTrue(model.isClear(saute));
    // Étape 1: Faire un saut initial
    Move sautMove = new Move(origine, saute, true);
    controller.performMove(sautMove);
    // Étape 2: Fin de la séquence de saut (même case origine et destination)
    // Mais le paramètre jump doit être false selon l'API de Move
    Move finSautMove = new Move(saute, saute, false);
    controller.performMove(finSautMove);
    // Vérifier que le joueur a changé après la fin de la séquence de saut
    int nouveauJoueur = model.getCurrentPlayer();
    assertNotEquals("Le joueur actuel devrait avoir changé après la fin d'une séquence de saut",
        currentPlayer, nouveauJoueur);
  }
}
