package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.HashSet;
import java.util.Set;

public class BoardImpl implements Board {

    private Set<Field> allFields;
    public int boardSize;

    public BoardImpl(int size, String[] players) {
        this.boardSize = size*4;
        allFields = new HashSet<>();


        for (int x = 0; x <= boardSize; x++) {
            for (int y = 0; y <= boardSize; y++) {
                allFields.add(new Field(x, y));
            }
        }
    }

    public Set<Field> getAllFields() {
        return Set.of();
    }


    public Set<Field> getHomeFieldsForPlayer(int playerIndex) {
        return Set.of();
    }

    public Set<Field> getAllHomeFields(){
        return Set.of();
    }

    public Set<Field> getTargetFieldsForPlayer(int playerIndex) {
        return Set.of();

    }

    public Set<Field> getNeighbours(Field field) {
        throw new RuntimeException("Not yet implemented");
    }

    public Field getExtendedNeighbour(Field var1, Field var2){
        throw new RuntimeException("Not yet implemented");
    }

//ne pas oublier getNeighbours
//
//getExtendedNeighbour
//Vous pouvez simplement lancer une exception dans ces deux méthodes (ainsi que pour les trois méthodes non-utilisés dans votre implémentation Modèle):
//throw new RuntimeException("Not yet implemented");


}