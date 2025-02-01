package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.Collections;
import java.util.Objects;
import java.util.HashSet;
import java.util.Set;

public class BoardImpl implements Board {

    private Set<Field> allFields;
    private int boardSize;
    private int baseSize;
    private int milieuDuBoard;
    private Set<Field> allFieldsTriangleGauche;
    private Set<Field> allFieldsTriangleDroit;

    public BoardImpl(int baseSize) {
        this.baseSize = baseSize;
        this.boardSize = baseSize * 4 + 1;
        int tailleDuTriangleGauche = 3 * baseSize + 1;
        this.milieuDuBoard = baseSize * 2 + 1;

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


    void makeBoardbyColum(int tailleDuTriangleGauche, int size, int numClonne) {
        int verif = 0;
        int nbLigne = size * 6 + 1;

        for (int i = 0; i < nbLigne; i++) {
            if (numClonne == 0) {
                if (i == nbLigne / 2) {
                    allFieldsTriangleGauche.add(new Field(i, numClonne));
                }
            } else {
                if (numClonne == tailleDuTriangleGauche) {
                    if (i % 2 == 0) {
                        allFieldsTriangleGauche.add(new Field(i, numClonne));
                    }
                } else {
                    if (i > nbLigne / 2 - numClonne && i < nbLigne / 2 + numClonne) {
                        if (verif % 2 != 0) {
                            allFieldsTriangleGauche.add(new Field(i, numClonne));
                        }
                        verif++;
                    } else {
                        if ((i == nbLigne / 2 - numClonne) || (i == nbLigne / 2 + numClonne)) {
                            allFieldsTriangleGauche.add(new Field(i, numClonne));
                        }
                    }
                }
            }
        }
    }


    void makeBoardbyColumBis(int boardSize, int Size, int numClonne) {
        int verif = 0;
        int nbLigne = Size * 6 + 1;

        for (int i = 0; i < nbLigne; i++) {
            if (numClonne == boardSize - 1) {
                if (i == nbLigne / 2) {
                    allFieldsTriangleDroit.add(new Field(i, numClonne));
                }
            } else {
                if (numClonne == Size) {
                    if (i % 2 == 0) {
                        allFieldsTriangleDroit.add(new Field(i, numClonne));
                    }
                } else {
                    if ((i > nbLigne / 2 - (boardSize - 1 - numClonne)) && (i < nbLigne / 2 + (boardSize - 1 - numClonne))) {

                        if (verif % 2 != 0) {
                            allFieldsTriangleDroit.add(new Field(i, numClonne));
                        }
                        verif++;
                    } else {
                        if ((i == nbLigne / 2 - (boardSize - 1 - numClonne)) || (i == nbLigne / 2 + (boardSize - 1 - numClonne))) {
                            allFieldsTriangleDroit.add(new Field(i, numClonne));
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
        return Collections.unmodifiableSet(allFields);
    }


    public Set<Field> getHomeFieldsForPlayer(int playerIndex) {

        Set<Field> homeFieldsForPlayer = new HashSet<>();
        Set<Field> copyGauche = new HashSet<>(allFieldsTriangleGauche);
        //Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);
        Set<Field> tousLesHomeFields = getAllHomeFields();


        for (Field field : copyGauche) {
            if (tousLesHomeFields.contains(field)) {
                switch (playerIndex) {
                    case 0:
                        if (field.x() < milieuDuBoard) {
                            homeFieldsForPlayer.add(field);
                        }
                        break;

                    case 1:
                        if (field.y() < boardSize && field.x() >= milieuDuBoard) {
                            homeFieldsForPlayer.add(field);
                        }
                        break;

                    case 2:
                        if (field.y() > boardSize && field.x() >= milieuDuBoard) {
                            homeFieldsForPlayer.add(field);
                        }
                        break;
                }
            }
        }
        return homeFieldsForPlayer;
    }

    public Set<Field> getAllHomeFields() {
        Set<Field> allHomeFields = new HashSet<>();
        Set<Field> copyGauche = new HashSet<>(allFieldsTriangleGauche);
        Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);

        copyGauche.removeAll(allFieldsTriangleDroit);
        copyDroit.removeAll(allFieldsTriangleGauche);

        allHomeFields.addAll(copyGauche);
        allHomeFields.addAll(copyDroit);

        return allHomeFields;
    }


    public Set<Field> getTargetFieldsForPlayer(int playerIndex) {
        Set<Field> targetFieldsForPlayer = new HashSet<>();
        Set<Field> tousLesHomeFields = getAllHomeFields();
        //Triangle droit
        Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);

        for (Field field : copyDroit) {
            if (tousLesHomeFields.contains(field)) {
                switch (playerIndex) {
                    case 0:
                        //Determine si le joueur 0 est en dehors de sa zone
                        if (field.x() > milieuDuBoard) {
                            targetFieldsForPlayer.add(field);
                        }
                        break;

                    case 1:
                        //Detrmine si le joueur 1 est en dehors de sa zone
                        if (field.y() > boardSize && field.x() <= milieuDuBoard) {
                            targetFieldsForPlayer.add(field);
                        }
                        break;

                    case 2:
                        //Determine si le joueur 2 est en dehors de sa zone
                        if (field.y() < boardSize && field.x() >= milieuDuBoard) {
                            targetFieldsForPlayer.add(field);
                        }
                        break;
                }
            }
        }
        return targetFieldsForPlayer;
    }

    public Set<Field> getNeighbours(Field field) {
        throw new RuntimeException("Not yet implemented");
    }

    public Field getExtendedNeighbour(Field var1, Field var2) {
        throw new RuntimeException("Not yet implemented");
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true; 
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        BoardImpl boardImpl = (BoardImpl) o;

        if (boardSize != boardImpl.boardSize) return false;
        if (baseSize != boardImpl.baseSize) return false;
        if (milieuDuBoard != boardImpl.milieuDuBoard) return false;

        // Comparer les ensembles de Field
        if (!Objects.equals(allFields, boardImpl.allFields)) return false;
        if (!Objects.equals(allFieldsTriangleGauche, boardImpl.allFieldsTriangleGauche)) return false;
        if (!Objects.equals(allFieldsTriangleDroit, boardImpl.allFieldsTriangleDroit)) return false;

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(allFields, boardSize, baseSize, milieuDuBoard, allFieldsTriangleGauche, allFieldsTriangleDroit);
    }
}
