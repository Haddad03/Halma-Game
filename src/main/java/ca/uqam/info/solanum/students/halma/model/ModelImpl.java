package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Modèle du jeu Halma.
 * Gère l'état du jeu, les joueurs et leur progression.
 */
public class ModelImpl implements Model {

  /**
   * Plateau du jeu.
   */
  private final BoardImpl board;

  /**
   * Liste des joueurs.
   */
  private final String[] players;
  //L'ensemble des cases occupees par chaque joueur
  private final Set<Field>[] playerFields;
  /**
   * Joueur en cours.
   */
  private int currentPlayer;

  /**
   * Constructeur du modèle.
   *
   * @param baseSize taille de la base des joueurs.
   * @param players  noms des joueurs.
   */
  public ModelImpl(int baseSize, String[] players) {

    this.players = players;
    this.board = new BoardImpl(baseSize);
    //On commence par le joueur 0
    this.currentPlayer = 0;
    //Initialisation des ensembles pour chaque joueur
    this.playerFields = new Set[players.length];

    for (int i = 0; i < players.length; i++) {
      this.playerFields[i] = new HashSet<>();
    }
    //Chaque joueur occupe les cases d'une zone de depart
    for (int i = 0; i < players.length; i++) {
      Set<Field> homeFields = board.getHomeFieldsForPlayer(i);
      playerFields[i].addAll(homeFields);
    }
  }

  @Override
  public Board getBoard() {

    return this.board;
  }

  /**
   * Retourne l’index du joueur actuel.
   *
   * @return index du joueur.
   */
  @Override
  public int getCurrentPlayer() {

    return this.currentPlayer;
  }

    public void setCurrentPlayer(int playerIndex) throws ModelAccessConsistencyException {
      if (playerIndex < 0 || playerIndex >= players.length) {
        throw new ModelAccessConsistencyException("Index du joueur invalide : " + playerIndex);
      }
      this.currentPlayer = playerIndex;
    }

  /**
   * Retourne les cases occupées par un joueur.
   *
   * @param playerIndex index du joueur.
   * @return un ensemble de cases occupées.
   * @throws IllegalArgumentException si l’index du joueur est invalide.
   */
  @Override
  public Set<Field> getPlayerFields(int playerIndex) {

    if (playerIndex < 0 || playerIndex >= this.players.length) {
      throw new IllegalArgumentException();
    }
    return Collections.unmodifiableSet(playerFields[playerIndex]);
  }

  @Override
  public String[] getPlayerNames() {
    return Arrays.copyOf(players, players.length);
  }

  @Override
  public boolean isClear(Field field) throws FieldException {

    for (int i = 0; i < playerFields.length; i++) {
      if (playerFields[i].contains(field)) {
        return false;
      }

    }
    return true;
  }

  @Override
  public boolean equals(Object other) {

    if (this == other) {
      return true;
    }

    if (other == null || getClass() != other.getClass()) {
      return false;
    }

    ModelImpl model = (ModelImpl) other;

    // Comparer tous les attributs
    if (currentPlayer != model.currentPlayer) {
      return false;
    }
    if (!board.equals(model.board)) {
      return false;
    }
    if (!Arrays.equals(players, model.players)) {
      return false;
    }

    // Comparer les ensembles de cases occupées par chaque joueur
    if (playerFields.length != model.playerFields.length) {
      return false;
    }
    for (int i = 0; i < playerFields.length; i++) {
      if (!playerFields[i].equals(model.playerFields[i])) {
        return false;  // Si les ensembles de cases occupées ne sont pas égaux
      }
    }
    return true;
  }

  public void occupyField(int playerIndex, Field field) throws FieldException {
    if (playerIndex < 0 || playerIndex >= players.length) {
      throw new IllegalArgumentException("Index du joueur invalide : " + playerIndex);
    }
    if (field == null) {
      throw new IllegalArgumentException("Le champ ne peut pas être null.");
    }
    if (!isClear(field)) {
      throw new FieldException("La case spécifiée est déja occupée.");
    }
    playerFields[playerIndex].add(field);
  }

  public void clearField(Field field) throws ModelAccessConsistencyException {
    if (field == null) {
      throw new IllegalArgumentException("Le champ ne peut pas être null.");
    }

    boolean isFieldOccupied = false;

    for (int i = 0; i < playerFields.length; i++) {
      if (playerFields[i].contains(field)) {
        playerFields[i].remove(field);
        isFieldOccupied = true;
        break;
      }
    }

    if (!isFieldOccupied) {
      throw new ModelAccessConsistencyException("La case spécifiée n'est pas occupée.");
    }
  }
}