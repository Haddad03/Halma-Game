package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;

import java.util.HashSet;
import java.util.Set;

public class BoardImpl implements Board {
//
//    private Set<Field> allFields;
//   public int boardSize;
//
//    public BoardImpl(int size) {
//        this.boardSize = size * 4 + 1;
//        allFields = new HashSet<>();
//
//
//        for (int x = 0; x < boardSize ; x++) {
//            for (int y = 0; y < 6* size +1; y++) {
//                allFields.add(new Field(x, y));
//            }
//        }
//    }
 //Créer les Field pour chaque colonne dans cette ligne
//

    //triangle un peu bizarre ou lignes devient colonnes
    private Set<Field> allFields;
    public int boardSize;
    public BoardImpl(int size) {
        this.boardSize = size* 4 +1;
        allFields = new HashSet<>();
        for (int i = 0; i < boardSize; i++) {
            makeBoardbyline(boardSize,size, i);
        }

    }
    void makeBoardbyline(int boardSize,int size, int lineIndex){

        // On crée des Field pour chaque colonne de la ligne donnée
        for (int j = size ; j < boardSize -1 -lineIndex; j++) {  // On ajoute x de 0 à lineIndex pour avoir un triangle
            Field field = new Field(lineIndex, j);  // Créer un Field avec les coordonnées (x, y)
            allFields.add(field);  // Ajouter le Field au set
        }
        }
//    private Set<Field> allFields;
//    public int boardSize;
//
//    public BoardImpl(int size) {
//        this.boardSize = size * 4 + 1;
//        allFields = new HashSet<>();
//        for (int i = 0; i < size; i++) {  // On boucle sur 'size' pour le nombre de lignes du triangle
//            makeBoardbyline(boardSize, size, i);
//        }
//    }
//
//    void makeBoardbyline(int boardSize, int size, int lineIndex) {
//        // Position de départ (ligne 0, colonne 3)
//        int startX = 3;  // Colonne de départ pour le sommet du triangle
//
//        // Générer des "Fields" pour chaque ligne
//        for (int j = startX - lineIndex; j <= startX + lineIndex; j++) {
//            if (j >= 0 && j < boardSize) {  // Vérifie que les coordonnées sont dans les limites du plateau
//                Field field = new Field(lineIndex, j);  // Créer un Field avec les coordonnées (x, y)
//                allFields.add(field);  // Ajouter le Field au set
//            }
//        }
//    }




    public Set<Field> getAllFields() {
        return allFields;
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