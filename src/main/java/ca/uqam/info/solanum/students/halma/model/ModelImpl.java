package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.*;

import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Set;

public class ModelImpl implements Model{

    // Le plateau de jeu
    private final BoardImpl board;

    // Les noms des joueurs
    private final String[] players;

    // Index du joueur dont c'est le tour
    private int currentPlayer;

    //L'ensemble des cases occupees par chaque joueur
    private final Set<Field>[] playerFields;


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

    @Override
    public int getCurrentPlayer() {

        return this.currentPlayer;
    }

    @Override
    public Set<Field> getPlayerFields(int playerIndex) {

        if (playerIndex < 0 || playerIndex >= this.players.length) {
            throw new IllegalArgumentException();
        }

        return playerFields[playerIndex];
    }

    @Override
    public String[] getPlayerNames() {

        return players;
    }

    @Override
    public boolean isClear(Field field) throws FieldException {
        // A revoir


        if (!(board.getAllFields().contains(field))) {
            return false;
        }
        for (Field field1 : board.getAllFields()) {

        }
        if (field.x() == 0 && field.y() == 0) {
            return true;
        }else {
            return false;
        }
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