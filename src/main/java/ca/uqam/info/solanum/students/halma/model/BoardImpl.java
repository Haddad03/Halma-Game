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
    this.milieuDuBoard = baseSize * 2 + 1;
    allFields = new HashSet<>();
    allFieldsTriangleGauche = new HashSet<>();
    allFieldsTriangleDroit = new HashSet<>();
    int tailleDuTriangleGauche = 3 * baseSize + 1;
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
   *
   * <p>Cette méthode construit la partie gauche de l’étoile en ajoutant des cases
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
        verif = getVerif(tailleDuTriangleGauche, numClonne, i, nbLigne, verif);
      }
    }
  }
  /**
   * Ajoute une case au triangle gauche si la position est valide.
   * Si on est à la dernière colonne du triangle, on ajoute seulement les lignes paires.
   * Sinon, on appelle une méthode pour gérer l'ajout normal.
   *
   * @param tailleDuTriangleGauche taille maximale du triangle gauche
   * @param numClonne colonne actuelle
   * @param i ligne actuelle
   * @param nbLigne nombre total de lignes
   * @param verif compteur utilisé pour alterner les lignes
   * @return compteur mis à jour
   */

  private int getVerif(int tailleDuTriangleGauche, int numClonne, int i, int nbLigne, int verif) {
    if (numClonne == tailleDuTriangleGauche) {
      if (i % 2 == 0) {
        allFieldsTriangleGauche.add(new Field(i, numClonne));
      }
    } else {
      verif = ajouterFieldG(numClonne, i, nbLigne, verif);
    }
    return verif;
  }
  /**
   * Ajoute une case au triangle gauche si elle respecte les limites définies par la colonne et la ligne.
   * Utilise un compteur pour alterner les lignes à ajouter au centre du triangle.
   *
   * @param numClonne colonne actuelle
   * @param i ligne actuelle
   * @param nbLigne nombre total de lignes
   * @param verif compteur pour l’alternance des lignes internes
   * @return compteur mis à jour
   */

  private int ajouterFieldG(int numClonne, int i, int nbLigne, int verif) {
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
    return verif;
  }

  /**
   * Génère le triangle droit du plateau de Halma.
   *
   * <p>Cette méthode construit la partie droite de l’étoile, en ajoutant des cases
   * à partir d’une certaine colonne et en respectant la symétrie du plateau.
   *
   * @param boardSize la taille totale du plateau.
   * @param size      la taille de la base des joueurs.
   * @param numClonne l'index de la colonne en cours de traitement.
   */
  void makeBoardbyColumBis(int boardSize, int size, int numClonne) {
    int verif = 0;
    int nbLigne;
    nbLigne = size * 6 + 1;
    for (int i = 0; i < nbLigne; i++) {
      if (numClonne == boardSize - 1) {
        if (i == nbLigne / 2) {
          allFieldsTriangleDroit.add(new Field(i, numClonne));
        }
      } else {
        verif = getVerifTriangleDroit(boardSize, size, numClonne, i, nbLigne, verif);
      }
    }
  }
  /**
   * Vérifie si une case doit être ajoutée au triangle droit à une position donnée.
   * Si on est à la première colonne du triangle droit, seules les lignes paires sont ajoutées.
   * Sinon, on délègue à {@code ajouterFieldD} pour le traitement normal.
   *
   * @param boardSize taille totale du plateau
   * @param size taille de la base des joueurs
   * @param numClonne colonne actuelle
   * @param i ligne actuelle
   * @param nbLigne nombre total de lignes
   * @param verif compteur d’alternance
   * @return compteur mis à jour
   */

  private int getVerifTriangleDroit(int boardSize, int size, int numClonne, int i, int nbLigne, int verif) {
    if (numClonne == size) {
      if (i % 2 == 0) {
        allFieldsTriangleDroit.add(new Field(i, numClonne));
      }
    } else {
      verif = ajouterFieldD(boardSize, numClonne, i, nbLigne, verif);
    }
    return verif;
  }
  /**
   * Ajoute une case au triangle droit si elle respecte les limites en fonction
   * de la position centrale et de la colonne. Utilise un compteur pour alterner
   * l’ajout des cases au centre du triangle.
   *
   * @param boardSize taille totale du plateau
   * @param numClonne colonne actuelle
   * @param i ligne actuelle
   * @param nbLigne nombre total de lignes
   * @param verif compteur d’alternance
   * @return compteur mis à jour
   */

  private int ajouterFieldD(int boardSize, int numClonne, int i, int nbLigne, int verif) {
    if ((i > nbLigne / 2 - (boardSize - 1 - numClonne))
        && (i < nbLigne / 2 + (boardSize - 1 - numClonne))) {
      if (verif % 2 != 0) {
        allFieldsTriangleDroit.add(new Field(i, numClonne));
      }
      verif++;
    } else {
      if ((i == nbLigne / 2 - (boardSize - 1 - numClonne))
          || (i == nbLigne / 2 + (boardSize - 1 - numClonne))) {
        allFieldsTriangleDroit.add(new Field(i, numClonne));
      }
    }
    return verif;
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
    Set<Field> copyDroit = new HashSet<>(allFieldsTriangleDroit);
    Set<Field> tousLesHomeFields = getAllHomeFields();
    for (Field field : copyGauche) {
      if (tousLesHomeFields.contains(field)) {
        homefieldJoueurPourTrois(playerIndex, field, homeFieldsForPlayer);
      }
    }
    if (playerIndex > 2 ){
      for (Field field : copyDroit) {
        if (tousLesHomeFields.contains(field)) {
          homefieldJoueurPourSix(playerIndex, field, homeFieldsForPlayer);
        }
      }
    }
    return homeFieldsForPlayer;
  }

  /**
   * Ajoute une case à la zone de départ du joueur (pour une partie à 3 joueurs)
   * selon sa position dans le plateau.
   *
   * @param playerIndex index du joueur (0, 1 ou 2)
   * @param field case à vérifier
   * @param homeFieldsForPlayer ensemble des cases de départ du joueur
   */

  private void homefieldJoueurPourTrois(int playerIndex, Field field, Set<Field> homeFieldsForPlayer) {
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
      default:
    }
  }
  /**
   * Ajoute une case à la zone de départ du joueur (pour une partie à 6 joueurs)
   * selon sa position sur le plateau.
   *
   * @param playerIndex index du joueur (3, 4 ou 5)
   * @param field case à vérifier
   * @param homeFieldsForPlayer ensemble des cases de départ du joueur
   */

  private void homefieldJoueurPourSix(int playerIndex, Field field, Set<Field> homeFieldsForPlayer) {
    switch (playerIndex) {
      case 3:
        if (field.x() > milieuDuBoard) {
          homeFieldsForPlayer.add(field);
        }
        break;
      case 4:
        if (field.y() > boardSize && field.x() <= milieuDuBoard) {
          homeFieldsForPlayer.add(field);
        }
        break;
      case 5:
        if (field.y() < boardSize && field.x() <= milieuDuBoard) {
          homeFieldsForPlayer.add(field);
        }
        break;
      default:
    }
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
    //Triangle Gauche
    Set<Field> copyGauche = new HashSet<>(allFieldsTriangleGauche);

    for (Field field : copyDroit) {
      trouverCibleJoueur(playerIndex, field, tousLesHomeFields, targetFieldsForPlayer);
    }
    for (Field field : copyGauche) {
      trouverCibleJoueur(playerIndex, field, tousLesHomeFields, targetFieldsForPlayer);
    }
    return targetFieldsForPlayer;
  }
  /**
   * Détermine si une case donnée fait partie de la zone cible d’un joueur
   * et l’ajoute à son ensemble de cibles si c’est le cas.
   *
   * @param playerIndex index du joueur (0 à 5)
   * @param field case à évaluer
   * @param tousLesHomeFields ensemble de toutes les zones de départ
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur
   */

  private void trouverCibleJoueur(int playerIndex, Field field, Set<Field> tousLesHomeFields,
                         Set<Field> targetFieldsForPlayer) {
    if (tousLesHomeFields.contains(field)) {
      switch (playerIndex) {
        case 0:
          targetpourJoueurZero(field, targetFieldsForPlayer);
          break;
        case 1:
          //Detrmine si le joueur 1 est en dehors de sa zone
          targetPourJoueurUn(field, targetFieldsForPlayer);
          break;
        case 2:
          //Determine si le joueur 2 est en dehors de sa zone
          targetPourJoueurDeux(field, targetFieldsForPlayer);
          break;
        case 3:
          //Determine si le joueur 3 est en dehors de sa zone
          targetPourJoueurTrois(field, targetFieldsForPlayer);
          break;
        case 4:
          //Determine si le joueur 4 est en dehors de sa zone
          targetPourJoueurQuatre(field, targetFieldsForPlayer);
          break;
        case 5:
          //Determine si le joueur 4 est en dehors de sa zone
          targetPourJoueurCinq(field, targetFieldsForPlayer);
          break;
        default:
      }
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 5 si elle respecte les conditions
   * de position (côté supérieur droit du plateau).
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 5
   */

  private void targetPourJoueurCinq(Field field, Set<Field> targetFieldsForPlayer) {
    if (field.y() > boardSize && field.x() >= milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 4 si elle est située
   * dans le côté inférieur droit du plateau.
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 4
   */

  private void targetPourJoueurQuatre(Field field, Set<Field> targetFieldsForPlayer) {
    if (field.y() < boardSize && field.x() >= milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 3 si elle est située
   * dans le côté gauche du plateau.
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 3
   */

  private void targetPourJoueurTrois(Field field, Set<Field> targetFieldsForPlayer) {
    if (field.x() < milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 2 si elle est située
   * dans la moitié inférieure droite du plateau.
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 2
   */

  private void targetPourJoueurDeux(Field field, Set<Field> targetFieldsForPlayer) {
    if (field.y() < boardSize && field.x() >= milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 1 si elle est située
   * dans la moitié supérieure gauche du plateau.
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 1
   */

  private void targetPourJoueurUn(Field field, Set<Field> targetFieldsForPlayer) {
    if (field.y() > boardSize && field.x() <= milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }
  /**
   * Ajoute une case à la zone cible du joueur 0 si elle est située
   * dans la moitié droite du plateau.
   *
   * @param field case à évaluer
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur 0
   */

  private void targetpourJoueurZero(Field field, Set<Field> targetFieldsForPlayer) {
    //Determine si le joueur 0 est en dehors de sa zone
    if (field.x() > milieuDuBoard) {
      targetFieldsForPlayer.add(field);
    }
  }




  /**
   * Retourne les voisins directs d'une case sur le plateau de jeu.
   *
   * @param field La case dont on veut obtenir les voisins.
   * @return Un ensemble non modifiable des cases voisines disponibles.
   * @throws FieldException Si la case donnée n'existe pas sur le plateau.
   */
  public Set<Field> getNeighbours(Field field) {
    if (!allFields.contains(field)) {
      throw new FieldException("Le champ " + field + " n'est pas valide");
    }
    Set<Field> neighbours = new HashSet<>();
    for (Field field1 : allFields) {
      if ((field1.x() == field.x() + 1)
          && ((field1.y() == field.y() - 1) || (field1.y() == field.y() + 1))) {
        neighbours.add(field1);
      } else {
        EstVoisin(field, field1, neighbours);
      }
      
    }
    return Collections.unmodifiableSet(neighbours);
  }
  /**
   * Vérifie si une case donnée est voisine de la case de référence
   * selon les règles de voisinage de Halma, et l'ajoute à l'ensemble des voisins si c'est le cas.
   *
   * @param field case de référence
   * @param field1 case à tester
   * @param neighbours ensemble des voisins à compléter
   */

  private static void EstVoisin(Field field, Field field1, Set<Field> neighbours) {
    if ((field1.x() == field.x() - 1)
        && ((field1.y() == field.y() - 1) || (field1.y() == field.y() + 1))) {
      neighbours.add(field1);
    } else {
      if ((field1.x() == field.x())
          && ((field1.y() == field.y() - 2) || (field1.y() == field.y() + 2))) {
        neighbours.add(field1);
      }
    }
  }

  /**
   * Renvoie le champ prolonge qui est entre origin et neighbour.
   *
   * @param origin    le champ d'origine.
   * @param neighbour le champ voisin au champ d'origine.
   * @return le champ qui se trouve de origin a neighbour.
   */
  public Field getExtendedNeighbour(Field origin, Field neighbour) {
    if (origin == null || neighbour == null) {
      throw new IllegalArgumentException("Les champs ne peuvent pas être null.");
    }
    if (!getNeighbours(neighbour).contains(origin)) {
      throw new FieldException("Le champ 'neighbour' n'est pas voisin de 'origin' ");
    }
    if (!getNeighbours(origin).contains(neighbour)) {
      throw new FieldException("Le champ n'est pas valide.");
    }
    if (!allFields.contains(origin)) {
      throw new FieldException("Le champ d'origine n'est pas valide.");
    }
    if (!allFields.contains(neighbour)) {
      throw new FieldException("Le champ n'est pas valide.");
    }
    //Determine la direction du deplacement entre origin et neighbour
    int newX = neighbour.x() - origin.x();
    int newY = neighbour.y() - origin.y();
    int extendedX = neighbour.x() + newX;
    int extendedY = neighbour.y() + newY;
    Field extendedField = new Field(extendedX, extendedY);
    //Verifie su la case 'extendedField' est sur le plateau
    if (allFields.contains(extendedField)) {
      return extendedField;
    }
    return null;
  }

  /**
   * Vérifie si cette instance est identique à une autre instance de BoardImpl.
   *
   * @param o L'objet à comparer avec cette instance.
   * @return true si les deux objets sont égaux, false sinon.
   */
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
    if (comparerLesEnsemblesField(boardImpl)) {
      return false;
    }
    return true;
  }
  /**
   * Compare les ensembles de cases de deux plateaux pour détecter une différence
   * dans leur structure (toutes les cases, triangle gauche, triangle droit).
   *
   * @param boardImpl autre instance de BoardImpl à comparer
   * @return true s'il y a une différence, false sinon
   */

  private boolean comparerLesEnsemblesField(BoardImpl boardImpl) {
    if (!Objects.equals(allFields, boardImpl.allFields)) {
      return true;
    }
    if (!Objects.equals(allFieldsTriangleGauche, boardImpl.allFieldsTriangleGauche)) {
      return true;
    }
    if (!Objects.equals(allFieldsTriangleDroit, boardImpl.allFieldsTriangleDroit)) {
      return true;
    }
    return false;
  }
  /**
   * Calcule un code de hachage pour le plateau en fonction de ses
   * propriétés internes et de la structure de ses cases.
   *
   * @return le code de hachage du plateau
   */

  @Override
  public int hashCode() {
    return Objects.hash(allFields, boardSize, baseSize, milieuDuBoard, allFieldsTriangleGauche,
        allFieldsTriangleDroit);
  }
}
