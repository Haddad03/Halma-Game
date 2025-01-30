package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.Set;

public class BoardImpl implements Board {

    public Set<Field> getAllFields() {

    }


    public Set<Field> getHomeFieldsForPlayer(int playerIndex) {

    }

    public Set<Field> getAllHomeFields(){

    }

    public Set<Field> getTargetFieldsForPlayer(int playerIndex) {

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