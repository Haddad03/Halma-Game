package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.*;

import java.util.Set;

public class ModelImpl implements Model{

    private final BoardImpl board;
    private final String[] players;


    public ModelImpl(int baseSize, String[] players) {
        this.players = players;
        this.board = new BoardImpl (baseSize, players);
    }

    @Override
    public Board getBoard() {
        return this.board;
    }

    @Override
    public int getCurrentPlayer() {

        return 0;
    }

    @Override
    public Set<Field> getPlayerFields(int i) {
            return Set.of();
    }

    @Override
    public String[] getPlayerNames() {
        return players;
    }

    @Override
    public boolean isClear(Field field) throws FieldException {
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