package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.awt.font.TextHitInfo;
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
  private Field derniereCaseSautee;
  /**
   * Le Debut de la sequence de saut.
   */
  private Field debutSequenceSaut = null;

  /**
   * Constructeur qui crée un modèle à partir d'une fabrique.
   *
   * @param modelFactory fabrique de modèles
   * @param baseSize     taille de la base des triangles
   * @param playerNames  noms des joueurs
   */
  public ControllerImpl(ModelFactory modelFactory, int baseSize, String[] playerNames) {

    if (modelFactory == null) {
      throw new RuntimeException("modelFactory is null");
    }

    if (playerNames == null || playerNames.length < 2) {
      throw new RuntimeException("playerNames is null or empty");
    }

    if (baseSize <= 0) {
      throw new RuntimeException("baseSize is null or empty");
    }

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
    int joueur = model.getCurrentPlayer();
    BoardImpl board = (BoardImpl) model.getBoard();

    if (derniereCaseSautee != null) {
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(derniereCaseSautee, derniereCaseSautee, dejaVisitees, mouvementsPossibles);
      mouvementsPossibles.add(new Move(derniereCaseSautee, derniereCaseSautee, false));
      return mouvementsPossibles;
    }

    Set<Field> positions = model.getPlayerFields(joueur);
    for (Field origine : model.getPlayerFields(joueur)) {
      for (Field voisin : board.getNeighbours(origine)) {
        if (model.isClear(voisin)) {
          mouvementsPossibles.add(new Move(origine, voisin, false));
        }
      }
      Set<Field> dejaVisitees = new HashSet<>();
      exploreSaute(origine, origine, dejaVisitees, mouvementsPossibles);
    }

    if (mouvementsPossibles.isEmpty()) {
      Field any = model.getPlayerFields(joueur).iterator().next();
      mouvementsPossibles.add(new Move(any, any, false));
    }
    return mouvementsPossibles;
  }

  /**
   * Explore récursivement tous les sauts possibles à partir d'une position courante.
   * Ajoute à la liste de résultats tous les mouvements de
   * saut valides atteignables depuis l'origine.
   *
   * @param origine  La position initiale du pion ayant commencé le saut.
   * @param courant  La position actuelle du pion en cours de saut.
   * @param visites  L'ensemble des cases déjà visitées pour éviter les boucles.
   * @param resultat La liste cumulative des mouvements de saut valides trouvés.
   */
  private void exploreSaute(Field origine, Field courant, Set<Field> visites, List<Move> resultat) {


    visites.add(courant);
    BoardImpl board = (BoardImpl) model.getBoard();

    for (Field voisin : board.getNeighbours(courant)) {
      Field saute = board.getExtendedNeighbour(courant, voisin);
      if (peutSauterVers(courant, voisin, saute, visites)) {
        resultat.add(new Move(origine, saute, true));
        exploreSaute(origine, saute, visites, resultat);
      }
    }
  }

  /**
   * Détermine si un saut est valide entre une case courante et une case "saute".
   *
   * @param courant La position actuelle du pion.
   * @param voisin  La case voisine immédiate de courant.
   * @param saute   La case cible du saut (au-delà du voisin).
   * @param visites Les cases déjà visitées pour éviter les cycles.
   * @return true si le saut est valide selon les règles du jeu, false sinon.
   */
  private boolean peutSauterVers(Field courant, Field voisin, Field saute, Set<Field> visites) {
    if (saute == null) {
      return false;
    }
    if (visites.contains(saute)) {
      return false;
    }
    if (model.isClear(voisin)) {
      return false;
    }
    if (!model.isClear(saute)) {
      return false;
    }
    if (debutSequenceSaut != null && saute.equals(debutSequenceSaut)) {
      return false;
    }
    return true;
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
  //  @Override
  //  public void performMove(Move move) {
  //    //Verifie que le mouvement n'est pas null
  //    if (move == null) {
  //      throw new IllegalArgumentException("Le mouvement ne peut pas etre null");
  //    }
  //    //Recupere l'indice du joueur actuel
  //    int currentPlayer = model.getCurrentPlayer();
  //    //Retirer la piece sur la case d'origine
  //    model.clearField(move.origin());
  //    //Placer la piece sur la case cible
  //    model.occupyField(currentPlayer, move.target());
  //    //Logique de saut
  //    if (move.jump()) {
  //      //Si origin == target,
  //      // on arrete la sequence de saut et on passe au joueur suivant
  //      if (move.origin().equals(move.target())) {
  //        //Fin sequence de saut
  //        derniereCaseSautee = null;
  //        debutSequenceSaut = null;
  //        passerAuJoueurSuivant();
  //      } else {
  //        //On continue le saut, sans passer au joueur suivant
  //        if (debutSequenceSaut == null) {
  //          debutSequenceSaut = move.origin();
  //        }
  //        derniereCaseSautee = move.target();
  //      }
  //    } else {
  //      derniereCaseSautee = null;
  //      debutSequenceSaut = null;
  //      passerAuJoueurSuivant();
  //    }
  //  }
  @Override
  public void performMove(Move move) {
    if (move == null) {
      throw new IllegalArgumentException("Le mouvement ne peut pas être null.");
    }

    BoardImpl board = (BoardImpl) model.getBoard();
    Field origine = move.origin();
    Field cible   = move.target();
    int joueur    = model.getCurrentPlayer();

    if (!board.getAllFields().contains(origine)) {
      throw new ModelAccessConsistencyException("Origine hors de la zone de jeu.");
    }
    if (model.isClear(origine)) {
      throw new ModelAccessConsistencyException("Origine vide");
    }
    if (!model.getPlayerFields(joueur).contains(origine)) {
      throw new ModelAccessConsistencyException("Origine n’appartient pas au joueur courant.");
    }

    if (!move.jump()) {
      if (!origine.equals(cible)
          && !board.getNeighbours(origine).contains(cible)) {
        throw new RuntimeException("Déplacement simple illégal.");
      }
    } else {
      if (!origine.equals(cible)) {
        boolean sautValide = false;
        for (Field nbr : board.getNeighbours(origine)) {
          Field atterri = board.getExtendedNeighbour(origine, nbr);
          if (atterri != null
              && atterri.equals(cible)
              && !model.isClear(nbr)
              && model.isClear(atterri)) {
            sautValide = true;
            break;
          }
        }
        if (!sautValide) {
          throw new RuntimeException("Saut illégal.");
        }
      }
    }

    model.clearField(origine);
    model.occupyField(joueur, cible);

    if (move.jump()) {
      if (origine.equals(cible)) {
        derniereCaseSautee = null;
        debutSequenceSaut  = null;
        passerAuJoueurSuivant();
      } else {
        if (debutSequenceSaut == null) {
          debutSequenceSaut = origine;
        }
        derniereCaseSautee = cible;
      }
    } else {
      derniereCaseSautee = null;
      debutSequenceSaut  = null;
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
}
