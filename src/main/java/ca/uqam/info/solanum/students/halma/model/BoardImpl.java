package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.HashSet;
import java.util.Set;

public class BoardImpl implements Board {

    private Set<Field> allFields;
    public int boardSize;
    public int baseSize;

    public BoardImpl(int baseSize) {
        this.baseSize = baseSize;
        this.boardSize = baseSize * 4 + 1;
        int tailleDuTriangleGauche = 3 * baseSize + 1 ;
        allFields = new HashSet<>();

        for (int j = 0; j < tailleDuTriangleGauche; j++) {
            makeBoardbyColum(tailleDuTriangleGauche, baseSize, j);
        }

        for (int k = baseSize; k < boardSize; k++) {
            makeBoardbyColumBis(boardSize, baseSize, k);
        }
        swapCoordinates();

    }


    void makeBoardbyColum(int tailleDuTriangleGauche,int size, int numClonne){
        int verif = 0;
        int nbLigne = size * 6 + 1;

        for (int i = 0; i < nbLigne; i++) {
            if (numClonne == 0){
                if (i == nbLigne / 2){
                    allFields.add(new Field(i , numClonne));
                }
            }
            else{
                if (numClonne == tailleDuTriangleGauche){
                    if (i % 2 == 0){
                        allFields.add(new Field(i , numClonne));
                    }
                }
                else {
                    if (i > nbLigne / 2 - numClonne && i < nbLigne / 2 + numClonne) {
                        if (verif % 2 != 0){
                            allFields.add(new Field(i , numClonne));
                        }
                        verif++;
                    }
                    else {
                        if ((i == nbLigne / 2 - numClonne) || (i == nbLigne / 2 + numClonne)){
                            allFields.add(new Field(i , numClonne));
                        }
                    }
                }
            }
        }
    }


    void makeBoardbyColumBis(int boardSize, int Size, int numClonne){
        int verif = 0;
        int nbLigne = Size * 6 + 1;

        for (int i = 0; i < nbLigne; i++) {
            if (numClonne == boardSize - 1){
                if (i == nbLigne / 2){
                    allFields.add(new Field(i , numClonne));
                }
            }
            else{
                if (numClonne == Size ){
                    if (i % 2 == 0){
                        allFields.add(new Field(i , numClonne));
                    }
                }
                else {
                    if ((i > nbLigne / 2 - (boardSize -1 - numClonne)) && (i < nbLigne / 2 +  (boardSize-1 - numClonne)) ){

                        if (verif % 2 != 0){
                            allFields.add(new Field(i , numClonne));
                        }
                        verif++;
                    }
                    else {
                        if ((i == nbLigne / 2 - (boardSize - 1 -numClonne)) || (i == nbLigne / 2 + (boardSize- 1 - numClonne))){
                            allFields.add(new Field(i , numClonne));
                        }
                    }
                }
            }
        }
    }


    public void swapCoordinates() {
        Set<Field> swappedFields = new HashSet<>();

        for (Field field : allFields) {
            int x = field.x();
            int y = field.y();
            Field swappedField = new Field(y, x);
            swappedFields.add(swappedField);
        }

        allFields = swappedFields;
    }




/*                             En cours                  */

    public Set<Field> getAllFields() {
        return allFields;
    }


    public Set<Field> getHomeFieldsForPlayer(int playerIndex) {
        return Set.of();
    }

    public Set<Field> getAllHomeFields(){
        Set<Field> allHomeFields = new HashSet<>();

        for (Field field : allFields) {
            if( (field.x() < baseSize) || (field.x() >= 3 * baseSize +1 )){
                allHomeFields.add(field);
            }
            else{
                if (((field.x() < 2 * baseSize ) || (field.x() > 2 * baseSize ))  && (field.y() < baseSize + 1 )){
                    allHomeFields.add(field);
                }
                else{
                    if ((field.x() == baseSize && field.y() == baseSize + 1)|| ((field.x()== 3 * baseSize) && (field.y() == baseSize + 1))){
                        allHomeFields.add(field);
                    }
                }
            }
        }

        // Zone de départ du Joueur 2 : zone gauche (x < baseSize)
//        for (Field field : allFields) {
//            if ((field.x() < baseSize  && field.y() >= baseSize)||(field.x() > boardSize  && field.y() >= baseSize)) { // Les cases dans la zone gauche
//                allHomeFields.add(field); //ne pas touchuer
//            }
//        }
//
//        // Zone de départ du Joueur 3 : zone droite (x >= boardSize - baseSize)
//        for (Field field : allFields) {
//            if ( ((field.x() <= baseSize * 2) || (field.x() >= baseSize * 2 )) && field.y() >= baseSize * 6 + 1 - baseSize) { // Les cases dans la zone droite
//                allHomeFields.add(field);
//            }
//        }

        return allHomeFields;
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
}
