package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.HashSet;
import java.util.Set;

public class BoardImpl implements Board {

    private Set<Field> allFields;
    public int boardSize;
    public int baseSize;
    private Set<Field> allFieldsTriangleGauche;
    private Set<Field> allFieldsTriangleDroit;

    public BoardImpl(int baseSize) {
        this.baseSize = baseSize;
        this.boardSize = baseSize * 4 + 1;
        int tailleDuTriangleGauche = 3 * baseSize + 1 ;

        allFields = new HashSet<>();
        allFieldsTriangleGauche = new HashSet<>();
        allFieldsTriangleDroit = new HashSet<>();

        for (int j = 0; j < tailleDuTriangleGauche; j++) {
            makeBoardbyColum(tailleDuTriangleGauche, baseSize, j);
        }
        allFieldsTriangleGauche = swapCoordinates(allFieldsTriangleGauche);

        for (int k = baseSize; k < boardSize; k++) {
            makeBoardbyColumBis(boardSize, baseSize, k);
        }
        allFieldsTriangleDroit = swapCoordinates(allFieldsTriangleDroit);

        allFields.addAll(allFieldsTriangleGauche);
        allFields.addAll(allFieldsTriangleDroit);


    }


    void makeBoardbyColum(int tailleDuTriangleGauche,int size, int numClonne){
        int verif = 0;
        int nbLigne = size * 6 + 1;

        for (int i = 0; i < nbLigne; i++) {
            if (numClonne == 0){
                if (i == nbLigne / 2){
                    allFieldsTriangleGauche.add(new Field(i , numClonne));
                }
            }
            else{
                if (numClonne == tailleDuTriangleGauche){
                    if (i % 2 == 0){
                        allFieldsTriangleGauche.add(new Field(i , numClonne));
                    }
                }
                else {
                    if (i > nbLigne / 2 - numClonne && i < nbLigne / 2 + numClonne) {
                        if (verif % 2 != 0){
                            allFieldsTriangleGauche.add(new Field(i , numClonne));
                        }
                        verif++;
                    }
                    else {
                        if ((i == nbLigne / 2 - numClonne) || (i == nbLigne / 2 + numClonne)){
                            allFieldsTriangleGauche.add(new Field(i , numClonne));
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
                    allFieldsTriangleDroit.add(new Field(i , numClonne));
                }
            }
            else{
                if (numClonne == Size ){
                    if (i % 2 == 0){
                        allFieldsTriangleDroit.add(new Field(i , numClonne));
                    }
                }
                else {
                    if ((i > nbLigne / 2 - (boardSize -1 - numClonne)) && (i < nbLigne / 2 +  (boardSize-1 - numClonne)) ){

                        if (verif % 2 != 0){
                            allFieldsTriangleDroit.add(new Field(i , numClonne));
                        }
                        verif++;
                    }
                    else {
                        if ((i == nbLigne / 2 - (boardSize - 1 -numClonne)) || (i == nbLigne / 2 + (boardSize- 1 - numClonne))){
                            allFieldsTriangleDroit.add(new Field(i , numClonne));
                        }
                    }
                }
            }
        }
    }


    public Set<Field> swapCoordinates(Set<Field> a) {
        Set<Field> swappedFields = new HashSet<>();

        for (Field field : a) {
            int x = field.x();
            int y = field.y();
            Field swappedField = new Field(y, x);
            swappedFields.add(swappedField);
        }

        return swappedFields;
    }
    

    public Set<Field> getAllFields() {
        return allFields;
    }


    public Set<Field> getHomeFieldsForPlayer(int playerIndex) {
        return Set.of();
    }

    public Set<Field> getAllHomeFields(){
        Set<Field> allHomeFields = new HashSet<>();
        Set<Field> copyGauche = new HashSet<>(allFieldsTriangleGauche);
        Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);

        copyGauche.removeAll(allFieldsTriangleDroit);
        copyDroit.removeAll(allFieldsTriangleGauche);

        allHomeFields.addAll(copyGauche);
        allHomeFields.addAll(copyDroit);

        return allHomeFields;
    }


    public boolean compareFields(Field field1, Field field2){
        if (field1.x() == field2.x() && field1.y() == field2.y()){
            return true;
        }
        else {
            return false;
        }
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
