package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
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

  /**
   * Retourne le plateau de jeu actuel.
   *
   * @return Le plateau de jeu associé à ce modèle.
   */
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

  /**
   * Définit le joueur actuel en fonction de son index.
   *
   * @param playerIndex L'index du joueur à définir comme joueur actuel.
   * @throws ModelAccessConsistencyException Si l'index du joueur est invalide.
   */
  @Override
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

  /**
   * Retourne une copie du tableau contenant les noms des joueurs.
   *
   * @return Un tableau contenant les noms des joueurs.
   */
  @Override
  public String[] getPlayerNames() {
    return Arrays.copyOf(players, players.length);
  }

  /**
   * Vérifie si une case du plateau est libre, c'est-à-dire non occupée par un joueur.
   *
   * @param field La case à vérifier.
   * @return true si la case est libre, false si elle est occupée.
   * @throws FieldException Si la case spécifiée est invalide.
   */
  @Override
  public boolean isClear(Field field) throws FieldException {
    if (field.x() < 0 || field.y() < 0) {
      throw new FieldException("Field invalide");
    }
    for (int i = 0; i < playerFields.length; i++) {
      if (playerFields[i].contains(field)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Compare cette instance de ModelImpl avec un autre objet pour vérifier s'ils sont égaux.
   * <p>
   * Deux instances de ModelImpl sont considérées comme égales si :
   * - Elles ont le même joueur actuel.
   * - Elles partagent le même plateau de jeu.
   * - Elles ont la même liste de joueurs.
   * - Elles possèdent les mêmes ensembles de cases occupées par chaque joueur.
   * </p>
   *
   * @param other L'objet à comparer avec cette instance.
   * @return true si les deux instances sont égales, false sinon.
   */
  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof ModelImpl)) {
      return false;
    }
    ModelImpl model = (ModelImpl) other;
    return basicAttributesEqual(model) && playerFieldsEqual(model);
  }

  /**
   * Vérifie si les attributs de base du modèle courant sont égaux à ceux d'un autre modèle.
   * <p>
   * Compare l'indice du joueur courant, le plateau de jeu et les noms des joueurs.
   * </p>
   *
   * @param model l'autre modèle à comparer
   * @return {@code true} si les attributs de base sont égaux, {@code false} sinon
   */
  private boolean basicAttributesEqual(ModelImpl model) {
    return currentPlayer == model.currentPlayer
        && board.equals(model.board)
        && Arrays.equals(players, model.players);
  }

  /**
   * Vérifie si les ensembles de positions des pions des joueurs sont identiques
   * entre le modèle courant et un autre modèle.
   *
   * @param model l'autre modèle à comparer
   * @return {@code true} si tous les ensembles de positions de pions sont égaux,{@code false} sinon
   */
  private boolean playerFieldsEqual(ModelImpl model) {
    if (playerFields.length != model.playerFields.length) {
      return false;
    }
    for (int i = 0; i < playerFields.length; i++) {
      if (!playerFields[i].equals(model.playerFields[i])) {
        return false;
      }
    }
    return true;
  }

  /**
   * Vérifie s'il existe au moins un ensemble de positions de pions
   * qui diffère entre le modèle courant et un autre modèle.
   *
   * @param model l'autre modèle à comparer
   * @return {@code true} s'il existe des ensembles de positions différents, {@code false} sinon
   */
  private boolean ensembleCaseNonEgausx(ModelImpl model) {
    for (int i = 0; i < playerFields.length; i++) {
      if (!playerFields[i].equals(model.playerFields[i])) {
        return true;
      }
    }
    return false;
  }

  /**
   * Assigne une case à un joueur en fonction de son index.
   * <p>
   * Cette méthode vérifie si l'index du joueur est valide, si la case est libre,
   * puis l'occupe avec la pièce du joueur spécifié.
   * </p>
   *
   * @param playerIndex L'index du joueur qui occupe la case.
   * @param field       La case à occuper.
   * @throws IllegalArgumentException Si l'index du joueur est invalide ou si la case est
   *                                  {@code null}.
   * @throws FieldException           Si la case spécifiée est déjà occupée.
   */
  public void occupyField(int playerIndex, Field field) throws FieldException {
    if (playerIndex < 0 || playerIndex >= players.length) {
      throw new IllegalArgumentException("Index du joueur invalide : " + playerIndex);
    }
    if (!board.getAllFields().contains(field)) {
      throw new FieldException("Le champ ne peut pas être null.");
    }
    if (!isClear(field)) {
      throw new ModelAccessConsistencyException("La case spécifiée est déja occupée.");
    }
    playerFields[playerIndex].add(field);
  }

  /**
   * Supprime une pièce d'un joueur d'une case donnée sur le plateau.
   * <p>
   * Cette méthode vérifie si la case est occupée par un joueur et la libère.
   * Si la case est vide ou n'existe pas, une exception est levée.
   * </p>
   *
   * @param field La case à vider.
   * @throws IllegalArgumentException        Si la case est null.
   * @throws ModelAccessConsistencyException Si la case spécifiée n'est pas occupée.
   */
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

  /**
   * Vérifie si le joueur spécifié a gagné la partie.
   * <p>
   * Un joueur a gagné si tous ses pions occupent les cases de sa zone cible.
   * </p>
   *
   * @param playerIndex l'indice du joueur à vérifier
   * @return {@code true} si le joueur a gagné, {@code false} sinon
   */
  public boolean hasPlayerWon(int playerIndex) {
    Set<Field> targetFields = board.getTargetFieldsForPlayer(playerIndex);
    return playerFields[playerIndex].containsAll(targetFields);
  }
}