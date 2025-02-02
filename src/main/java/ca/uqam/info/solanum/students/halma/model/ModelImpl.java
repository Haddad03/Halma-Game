package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.*;

import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

/**
 * Modèle du jeu Halma.
 * Gère l'état du jeu, les joueurs et leur progression.
 */
public class ModelImpl implements Model{

    /**
     * Plateau du jeu.
     */
    private final BoardImpl board;

    /**
     * Liste des joueurs.
     */
    private final String[] players;

    /**
     * Joueur en cours.
     */
    private int currentPlayer;

    //L'ensemble des cases occupees par chaque joueur
    private final Set<Field>[] playerFields;

    /**
     * Constructeur du modèle.
     *
     * @param baseSize taille de la base des joueurs.
     * @param players  noms des joueurs.
     */
    public ModelImpl(int baseSize, String[] players) {

        this.players = players;
        this.board = new BoardImpl (baseSize);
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

        return players;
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
    public boolean equals(Object other){

        if (this == other) return true;

        if (other == null || getClass() != other.getClass()) return false;

        ModelImpl model = (ModelImpl) other;

        // Comparer tous les attributs
        // Comparer tous les attributs
        if (currentPlayer != model.currentPlayer) return false;
        if (!board.equals(model.board)) return false;
        if (!Arrays.equals(players, model.players)) return false;

        // Comparer les ensembles de cases occupées par chaque joueur
        if (playerFields.length != model.playerFields.length) return false;
        for (int i = 0; i < playerFields.length; i++) {
            if (!playerFields[i].equals(model.playerFields[i])) {
                return false;  // Si les ensembles de cases occupées ne sont pas égaux
            }
        }

        return true;
    }

    public void setCurrentPlayer(int playerIndex) {
        throw new RuntimeException("Not yet implemented");

    }

    public void occupyField(int playerIndex, Field field) throws FieldException {
        throw new RuntimeException("Not yet implemented");
    }

    public void clearField( Field field) throws FieldException {
        throw new RuntimeException("Not yet implemented");
    }
}