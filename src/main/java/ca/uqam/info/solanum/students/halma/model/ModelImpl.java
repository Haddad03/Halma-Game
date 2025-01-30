package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.*;

import java.util.Set;

public class ModelImpl implements Model{
    @Override
    public Board getBoard() {
        return new BoardImpl();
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
        return new String[0];
    }

    @Override
    public boolean isClear(Field field) throws FieldException {
        return false;
    }
}