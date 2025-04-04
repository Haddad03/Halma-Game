package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;

import java.util.*;


public class ControllerImpl implements Controller {


  // pb ici je pense
  private final ModelImpl model;
  private Field derniereCaseSautee = null;

  public ControllerImpl(Model model) {
    this.model = (ModelImpl) model;
  }

  public ControllerImpl(ModelFactory modelFactory, int baseSize, String[] playerNames) {
    this.model = (ModelImpl) modelFactory.createModel(baseSize, playerNames);
  }

  @Override
  public ModelReadOnly getModel() {
    return model;
  }
  //Cette méthode retourne tous les mouvements valides qu’un joueur peut faire à son tour
  @Override
  public List<Move> getPlayerMoves() {
    List<Move> mouvementsPossibles = new ArrayList<>();
    int joueur = model.getCurrentPlayer(); //stockage des mouvements
    Set<Field> positions = model.getPlayerFields(joueur); //indice du joeur
    BoardImpl board = (BoardImpl) model.getBoard(); //les cases ou se trouvent les joueurs

    if (derniereCaseSautee != null) {
      // Poursuite de saut : seul le pion déjà bougé peut continuer
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(derniereCaseSautee, derniereCaseSautee, dejaVisitees, mouvementsPossibles);
      mouvementsPossibles.add(new Move(derniereCaseSautee, derniereCaseSautee, false)); // mouvement nul
      return mouvementsPossibles;
    }

    // Cas normal : début de tour
    for (Field origine : positions) {
      // Mouvements simples
      for (Field voisin : board.getNeighbours(origine)) {
        if (model.isClear(voisin)) {
          mouvementsPossibles.add(new Move(origine, voisin, false)); //Si la case est libre, c’est un mouvement simple alors on l’ajoute à la liste.
        }
      }

      // Mouvements par saut
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(origine, origine, dejaVisitees, mouvementsPossibles); //detecter tous les sauts possibles
    }

    return mouvementsPossibles;
  }

  private void exploreSaute(Field origine, Field courant, Set<Field> visites, List<Move> resultat) {
    visites.add(courant); //marque la case pour eviter de sauter au meme endroit
    BoardImpl board = (BoardImpl) model.getBoard();
    Set<Field> voisins = board.getNeighbours(courant);

    for (Field voisin : voisins) { //parcourt chaque voisin
      Field saute = board.getExtendedNeighbour(courant, voisin); //case apres le voisin
      if (saute != null && !visites.contains(saute)
              && !model.isClear(voisin)
              && model.isClear(saute)) { //si case apres le voisin existe + pas encore visiter la case + voisin occupe + case libre
        resultat.add(new Move(origine, saute, true)); //ajout a la liste de mouvement possible
        exploreSaute(origine, saute, visites, resultat);
      }
    }
  }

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

        derniereCaseSautee = null;
        passerAuJoueurSuivant();

      } else {
        //On continue le saut, sans passer au joueur suivant
        derniereCaseSautee = move.target();

      }
    } else {
      //Deplacement simple
      derniereCaseSautee = null;
      passerAuJoueurSuivant();
    }

  }

  private void passerAuJoueurSuivant() {

    int joueurProchain = (model.getCurrentPlayer() + 1 ) % model.getPlayerNames().length;
    model.setCurrentPlayer(joueurProchain);

  }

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
    return getModel().getBoard().getTargetFieldsForPlayer(playerIndex).containsAll(getModel().getPlayerFields(playerIndex));
  }*/
}
