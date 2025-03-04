package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Plateau de jeu Halma.
 * Cette classe gère la structure et les zones de départ et d’arrivée des joueurs.
 */
public class BoardImpl implements Board {

    /**
     * Ensemble de toutes les cases du plateau.
     */
    private Set<Field> allFields;
    /**
     * Taille totale du plateau.
     */
    private int boardSize;
    /**
     * Taille de la base des joueurs.
     */
    private int baseSize;
    /**
     * Position médiane du plateau.
     */
    private int milieuDuBoard;
    private Set<Field> allFieldsTriangleGauche;
    private Set<Field> allFieldsTriangleDroit;

    /**
     * Constructeur du plateau.
     *
     * @param baseSize la taille de la base des joueurs.
     */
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

    /**
     * Génère le triangle gauche du plateau de Halma, en commençant à la position (0,0).
     * <p>
     * Cette méthode construit la partie gauche de l’étoile en ajoutant des cases
     * selon un motif spécifique, en fonction de la taille du plateau.
     *
     * @param tailleDuTriangleGauche la hauteur maximale du triangle gauche.
     * @param size                   la taille de la base des joueurs.
     * @param numClonne              l'index de la colonne en cours de traitement.
     */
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

    /**
     * Génère le triangle droit du plateau de Halma.
     * <p>
     * Cette méthode construit la partie droite de l’étoile, en ajoutant des cases
     * à partir d’une certaine colonne et en respectant la symétrie du plateau.
     *
     * @param boardSize la taille totale du plateau.
     * @param Size      la taille de la base des joueurs.
     * @param numClonne l'index de la colonne en cours de traitement.
     */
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
                    if ((i > nbLigne / 2 - (boardSize - 1 - numClonne)) &&
                            (i < nbLigne / 2 + (boardSize - 1 - numClonne))) {

                        if (verif % 2 != 0) {
                            allFieldsTriangleDroit.add(new Field(i, numClonne));
                        }
                        verif++;
                    } else {
                        if ((i == nbLigne / 2 - (boardSize - 1 - numClonne)) ||
                                (i == nbLigne / 2 + (boardSize - 1 - numClonne))) {
                            allFieldsTriangleDroit.add(new Field(i, numClonne));
                        }
                    }
                }
            }
        }
    }

    /**
     * Échange les coordonnées X et Y de chaque case dans un ensemble donné.
     *
     * @param a l'ensemble des cases dont les coordonnées doivent être échangées.
     * @return un nouvel ensemble avec les coordonnées échangées.
     */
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

    /**
     * Retourne l'ensemble de toutes les cases du plateau de jeu.
     *
     * @return un ensemble immuable contenant toutes les cases du plateau.
     */
    public Set<Field> getAllFields() {
        return Collections.unmodifiableSet(allFields);
    }

    /**
     * Renvoie les cases de départ d’un joueur.
     *
     * @param playerIndex l’index du joueur.
     * @return un ensemble de cases correspondant à la zone de départ.
     */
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

    /**
     * Retourne l'ensemble de toutes les cases correspondant aux zones de départ des joueurs.
     *
     * @return un ensemble contenant toutes les cases de départ des joueurs.
     */
    public Set<Field> getAllHomeFields() {
        Set<Field> allHomeFields = new HashSet<>();
        Set<Field> copyGauche = new HashSet<>(allFieldsTriangleGauche);
        Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);

        copyGauche.removeAll(allFieldsTriangleDroit);
        copyDroit.removeAll(allFieldsTriangleGauche);

        allHomeFields.addAll(copyGauche);
        allHomeFields.addAll(copyDroit);

        return Collections.unmodifiableSet(allHomeFields);
    }

    /**
     * Renvoie les cases cibles d’un joueur.
     *
     * @param playerIndex l’index du joueur.
     * @return un ensemble de cases correspondant à la zone cible.
     */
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
        Set<Field> neighbours = new HashSet<>();
        for (Field field1 : allFields) {
            if ((field1.x() == field.x() + 1) &&
                    ((field1.y() == field.y() - 1) || (field1.y() == field.y() + 1))) {
                neighbours.add(field1);
            } else {
                if ((field1.x() == field.x() - 1) &&
                        ((field1.y() == field.y() - 1) || (field1.y() == field.y() + 1))) {
                    neighbours.add(field1);
                } else {
                    if ((field1.x() == field.x()) &&
                            ((field1.y() == field.y() - 2) || (field1.y() == field.y() + 2))) {
                        neighbours.add(field1);
                    }
                }
            }
        }
        return Collections.unmodifiableSet(neighbours);
    }

//@Override
//public Field getExtendedNeighbour(Field var1, Field var2) throws FieldException {
//    // Vérifier si var1 et var2 sont valides
//    if (var1 == null || var2 == null) {
//        throw new FieldException("Les champs ne peuvent pas être null.");
//    }
//
//    if (!allFields.contains(var1)) {
//        throw new FieldException("var1 n'est pas une case valide du plateau.");
//    }
//
//    if (!getNeighbours(var1).contains(var2)) {
//        throw new FieldException("var2 doit être un voisin direct de var1.");
//    }
//
//    // Déterminer le déplacement entre var1 et var2
//    int deltaX = var2.x() - var1.x();
//    int deltaY = var2.y() - var1.y();
//
//    // Calcul du voisin étendu en appliquant le même déplacement
//    int newX = var2.x() + deltaX;
//    int newY = var2.y() + deltaY;
//    Field extendedField = new Field(newX, newY);
//
//    // Vérifier si la case est sur le plateau
//    if (!allFields.contains(extendedField)) {
//        return null; // Retourne null si hors des limites
//    }
//
//    return extendedField;
//}
    /**
     * Renvoie le champ prolonge qui est entre origin et neighbour.
     *
     * @param origin le champ d'origine.
     * @param neighbour le champ voisin au champ d'origine.
     * @return le champ qui se trouve de origin a neighbour.
     *
     */
    //code de Anis
    public Field getExtendedNeighbour(Field origin, Field neighbour) {
        //Verification des parametres
        if (origin == null || neighbour == null) {
            throw new IllegalArgumentException("Les champs ne peuvent pas être null.");
        }

        //Leve une exception si 'neighbour' n'est pas un voisin de 'origin'
        if (!getNeighbours(neighbour).contains(origin)) {
            throw new FieldException("Le champ 'neighbour' n'est pas voisin de 'origin' ");
        }

        //Leve une exception si 'neighbour' n'est pas un voisin de 'origin'
        if (!getNeighbours(origin).contains(neighbour)) {
            throw new FieldException("Le champ n'est pas valide.");
        }

        //Verifie que 'origin' est sur le plateau
        if (!allFields.contains(origin)) {
            throw new FieldException("Le champ d'origine n'est pas valide.");
        }

        //Verifie que 'neighbour' est sur le plateau
        if (!allFields.contains(neighbour)) {
            throw new FieldException("Le champ n'est pas valide.");
        }


        //Determine la direction du deplacement entre origin et neighbour
        int newX = neighbour.x() - origin.x();
        int newY = neighbour.y() - origin.y();

        //Calcul du champ prolonge
        int extendedX = neighbour.x() + newX;
        int extendedY = neighbour.y() + newY;

        Field extendedField = new Field(extendedX, extendedY);

        //Verifie su la case 'extendedField' est sur le plateau
        if (allFields.contains(extendedField)) {
            return extendedField;
        }
        return null;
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

        if (boardSize != boardImpl.boardSize) {
            return false;
        }
        if (baseSize != boardImpl.baseSize) {
            return false;
        }
        if (milieuDuBoard != boardImpl.milieuDuBoard) {
            return false;
        }

        // Comparer les ensembles de Field
        if (!Objects.equals(allFields, boardImpl.allFields)) {
            return false;
        }
        if (!Objects.equals(allFieldsTriangleGauche, boardImpl.allFieldsTriangleGauche)) {
            return false;
        }
        if (!Objects.equals(allFieldsTriangleDroit, boardImpl.allFieldsTriangleDroit)) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(allFields, boardSize, baseSize, milieuDuBoard, allFieldsTriangleGauche,
                allFieldsTriangleDroit);
    }
}
