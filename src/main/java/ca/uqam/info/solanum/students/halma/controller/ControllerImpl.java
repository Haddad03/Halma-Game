package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implémentation du contrôleur pour le jeu de Halma.
 * Gère les interactions entre les actions du joueur, les règles du jeu
 * (sauts, déplacements, changement de tour) et l’état du modèle.
 */
public class ControllerImpl implements Controller {
  /**
   * Modèle interne représentant l'état du jeu.
   */
  private final ModelImpl model;
  /**
   * Case courante dans une séquence de sauts.
   */
  private Field derniereCaseSautee = null;

  /**
   * Constructeur prenant un modèle déjà instancié.
   *
   * @param model le modèle du jeu
   */
  public ControllerImpl(Model model) {
    this.model = (ModelImpl) model;
  }

  /**
   * Constructeur qui crée un modèle à partir d'une fabrique.
   *
   * @param modelFactory fabrique de modèles
   * @param baseSize     taille de la base des triangles
   * @param playerNames  noms des joueurs
   */
  public ControllerImpl(ModelFactory modelFactory, int baseSize, String[] playerNames) {
    this.model = (ModelImpl) modelFactory.createModel(baseSize, playerNames);
  }

  /**
   * Retourne le modèle en lecture seule.
   *
   * @return le modèle en lecture seule (ModelReadOnly)
   */
  @Override
  public ModelReadOnly getModel() {
    return model;
  }
  /**
   * Le Debut de la sequence de saut.
   */
  private Field debutSequenceSaut = null;

  /**
   * Retourne tous les mouvements valides que le joueur actif peut effectuer :
   * - mouvements simples vers des voisins vides
   * - sauts valides (avec enchaînements récursifs)
   * - mouvement nul si en cours de saut.
   *
   * @return liste des mouvements possibles
   */
  @Override
  public List<Move> getPlayerMoves() {
    List<Move> mouvementsPossibles = new ArrayList<>();
    int joueur = model.getCurrentPlayer(); //stockage des mouvements
    Set<Field> positions = model.getPlayerFields(joueur); //indice du joeur
    BoardImpl board = (BoardImpl) model.getBoard(); //les cases ou se trouvent les joueurs

    if (derniereCaseSautee != null) {
      // Poursuite de saut : seul le pion déjà bougé peut continuer
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(debutSequenceSaut, derniereCaseSautee, dejaVisitees, mouvementsPossibles);
      mouvementsPossibles.add(
          new Move(derniereCaseSautee, derniereCaseSautee, false)); // mouvement nul
      return mouvementsPossibles;
    }
    // Cas normal : début de tour
    for (Field origine : positions) {
      // Mouvements simples
      for (Field voisin : board.getNeighbours(origine)) {
        if (model.isClear(voisin)) {
          mouvementsPossibles.add(new Move(origine, voisin,
              false)); //Si la case est libre,
          // c’est un mouvement simple alors on l’ajoute à la liste.
        }
      }
      // Mouvements par saut
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(origine, origine, dejaVisitees,
          mouvementsPossibles); //detecter tous les sauts possibles
    }
    return mouvementsPossibles;
  }

  /**
   * Exploration récursive des sauts possibles à partir d'une case.
   *
   * @param origine  case de départ du pion
   * @param courant  position actuelle dans la récursion
   * @param visites  ensemble des cases déjà visitées
   * @param resultat liste accumulée des mouvements trouvés
   */
  private void exploreSaute(Field origine, Field courant, Set<Field> visites, List<Move> resultat) {
    visites.add(courant); //marque la case pour eviter de sauter au meme endroit
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> voisins = board.getNeighbours(courant);
    for (Field voisin : voisins) { //parcourt chaque voisin
      Field saute = board.getExtendedNeighbour(courant, voisin); //case apres le voisin
      if (saute != null && !visites.contains(saute)
          && !model.isClear(voisin)
          && model.isClear(
          saute)) { //si case apres le voisin existe +
        // pas encore visiter la case + voisin occupe + case libre
        if (debutSequenceSaut != null && saute.equals(debutSequenceSaut)) {
          continue;
        }
        resultat.add(new Move(origine, saute, true)); //ajout a la liste de mouvement possible
        exploreSaute(origine, saute, visites, resultat);
      }
    }
  }

  /**
   * Exécute un mouvement choisi par le joueur :
   * - déplace un pion (simple ou saut)
   * - gère la logique de poursuite ou fin de saut
   * - passe au joueur suivant si nécessaire.
   *
   * @param move le mouvement à effectuer
   * @throws IllegalArgumentException si le mouvement est null
   */
  @Override
  public void performMove(Move move) {
    //Verifie que le mouvement n'est pas null
    if (move == null) {
      throw new IllegalArgumentException("Le mouvement ne peut pas etre null");
    }
    //Recupere l'indice du joueur actuel
    int currentPlayer = model.getCurrentPlayer();
    //Retirer la piece sur la case d'origine
    model.clearField(move.origin());
    //Placer la piece sur la case cible
    model.occupyField(currentPlayer, move.target());

    //Logique de saut
    if (move.jump()) {
      //Si origin == target, on arrete la sequence de saut et on passe au joueur suivant
      if (move.origin().equals(move.target())) {
        //Fin sequence de saut
        derniereCaseSautee = null;
        debutSequenceSaut = null;
        passerAuJoueurSuivant();
      } else {
        //On continue le saut, sans passer au joueur suivant
        if (debutSequenceSaut == null) {
          debutSequenceSaut = move.origin();
        }
        derniereCaseSautee = move.target();
      }
    } else {
      derniereCaseSautee = null;
      debutSequenceSaut = null;
      passerAuJoueurSuivant();
    }
  }

  /**
   * Passe au joueur suivant dans l'ordre.
   */
  private void passerAuJoueurSuivant() {
    int joueurProchain = (model.getCurrentPlayer() + 1) % model.getPlayerNames().length;
    model.setCurrentPlayer(joueurProchain);
  }

  /**
   * Vérifie si la partie est terminée, c’est-à-dire si un joueur
   * a tous ses pions dans sa zone d’arrivée.
   *
   * @return true si un joueur a gagné, false sinon
   */
  @Override
  public boolean isGameOver() {
    for (int i = 0; i < model.getPlayerNames().length; i++) {
      if (model.getBoard().getTargetFieldsForPlayer(i).containsAll(model.getPlayerFields(i))) {
        return true;
      }
    }
    return false;
  }

  /*  @Override
  public boolean isGameOver() {
    return IntStream.range(0, getModel().getPlayerNames().length)
        .anyMatch(i -> isPlayerGameOver(i));
  }

  private boolean isPlayerGameOver(int playerIndex) {
    return getModel().getBoard().getTargetFieldsForPlayer(playerIndex).
    containsAll(getModel().getPlayerFields(playerIndex));
  }*/
}
