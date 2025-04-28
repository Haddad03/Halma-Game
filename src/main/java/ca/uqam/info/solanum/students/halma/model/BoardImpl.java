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
   * Vérifie si une case donnée est voisine de la case de référence
   * selon les règles de voisinage de Halma, et l'ajoute à l'ensemble des voisins si c'est le cas.
   *
   * @param field      case de référence
   * @param field1     case à tester
   * @param neighbours ensemble des voisins à compléter
   */
  private static void estVoisin(Field field, Field field1, Set<Field> neighbours) {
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
   * @param numClonne              colonne actuelle
   * @param i                      ligne actuelle
   * @param nbLigne                nombre total de lignes
   * @param verif                  compteur utilisé pour alterner les lignes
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
   * Ajoute une case au triangle gauche si elle respecte les limites
   * définies par la colonne et la ligne.
   * Utilise un compteur pour alterner les lignes à ajouter au centre du triangle.
   *
   * @param numClonne colonne actuelle
   * @param i         ligne actuelle
   * @param nbLigne   nombre total de lignes
   * @param verif     compteur pour l’alternance des lignes internes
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
   * @param size      taille de la base des joueurs
   * @param numClonne colonne actuelle
   * @param i         ligne actuelle
   * @param nbLigne   nombre total de lignes
   * @param verif     compteur d’alternance
   * @return compteur mis à jour
   */
  private int getVerifTriangleDroit(int boardSize, int size, int numClonne, int i, int nbLigne,
                                    int verif) {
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
   * @param i         ligne actuelle
   * @param nbLigne   nombre total de lignes
   * @param verif     compteur d’alternance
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
    if (playerIndex > 2) {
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
   * @param playerIndex         index du joueur (0, 1 ou 2)
   * @param field               case à vérifier
   * @param homeFieldsForPlayer ensemble des cases de départ du joueur
   */
  private void homefieldJoueurPourTrois(int playerIndex, Field field,
                                        Set<Field> homeFieldsForPlayer) {
    boolean isHomeField = switch (playerIndex) {
      case 0 -> field.x() < milieuDuBoard;
      case 1 -> field.y() < boardSize && field.x() >= milieuDuBoard;
      case 2 -> field.y() > boardSize && field.x() >= milieuDuBoard;
      default -> false;
    };
    if (isHomeField) {
      homeFieldsForPlayer.add(field);
    }
  }

  /**
   * Ajoute une case à la zone de départ du joueur (pour une partie à 6 joueurs)
   * selon sa position sur le plateau.
   *
   * @param playerIndex         index du joueur (3, 4 ou 5)
   * @param field               case à vérifier
   * @param homeFieldsForPlayer ensemble des cases de départ du joueur
   */
  private void homefieldJoueurPourSix(int playerIndex, Field field,
                                      Set<Field> homeFieldsForPlayer) {
    boolean isHomeField = switch (playerIndex) {
      case 3 -> field.x() > milieuDuBoard;
      case 4 -> field.y() > boardSize && field.x() <= milieuDuBoard;
      case 5 -> field.y() < boardSize && field.x() <= milieuDuBoard;
      default -> false;
    };
    if (isHomeField) {
      homeFieldsForPlayer.add(field);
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
   * @param playerIndex           index du joueur (0 à 5)
   * @param field                 case à évaluer
   * @param tousLesHomeFields     ensemble de toutes les zones de départ
   * @param targetFieldsForPlayer ensemble des cases cibles du joueur
   */
  private void trouverCibleJoueur(int playerIndex, Field field, Set<Field> tousLesHomeFields,
                                  Set<Field> targetFieldsForPlayer) {
    boolean isHomeField = tousLesHomeFields.contains(field);
    if (isHomeField) {
      handlePlayerTarget(playerIndex, field, targetFieldsForPlayer);
    }
  }

  private void handlePlayerTarget(int playerIndex, Field field, Set<Field> targetFields) {
    switch (playerIndex) {
      case 0 -> targetpourJoueurZero(field, targetFields);
      case 1 -> targetPourJoueurUn(field, targetFields);
      case 2 -> targetPourJoueurDeux(field, targetFields);
      case 3 -> targetPourJoueurTrois(field, targetFields);
      case 4 -> targetPourJoueurQuatre(field, targetFields);
      case 5 -> targetPourJoueurCinq(field, targetFields);
      default -> { /*On ne fait fait rien*/ }
    }
  }

  /**
   * Ajoute une case à la zone cible du joueur 5 si elle respecte les conditions
   * de position (côté supérieur droit du plateau).
   *
   * @param field                 case à évaluer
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
   * @param field                 case à évaluer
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
   * @param field                 case à évaluer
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
   * @param field                 case à évaluer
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
   * @param field                 case à évaluer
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
   * @param field                 case à évaluer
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
        estVoisin(field, field1, neighbours);
      }
    }
    return Collections.unmodifiableSet(neighbours);
  }

  /**
   * Renvoie le champ prolonge qui est entre origin et neighbour.
   *
   * @param origin    le champ d'origine.
   * @param neighbour le champ voisin au champ d'origine.
   * @return le champ qui se trouve de origin a neighbour.
   */
  public Field getExtendedNeighbour(Field origin, Field neighbour) {
    validateInputFields(origin, neighbour);
    Field extendedField = calculateExtendedField(origin, neighbour);
    return allFields.contains(extendedField) ? extendedField : null;
  }

  /**
   * Valide que deux cases d'entrée (origin et neighbour) sont correctes.
   * <p>
   * Vérifie que les deux champs ne sont pas nuls, qu'ils existent sur le plateau
   * et qu'ils sont voisins l'un de l'autre.
   * </p>
   *
   * @param origin la case d'origine
   * @param neighbour la case voisine supposée
   * @throws IllegalArgumentException si l'un des champs est null
   * @throws FieldException si les champs ne sont pas valides ou ne sont pas voisins
   */
  private void validateInputFields(Field origin, Field neighbour) {
    if (origin == null || neighbour == null) {
      throw new IllegalArgumentException("Les champs ne peuvent pas être null.");
    }
    if (!areValidNeighbors(origin, neighbour)) {
      throw new FieldException("Les champs ne sont pas valides ou voisins");
    }
  }

  /**
   * Vérifie si deux cases sont valides et mutuellement voisines sur le plateau.
   *
   * @param origin la case d'origine
   * @param neighbour la case voisine supposée
   * @return true si les deux cases sont valides et voisines, false sinon
   */
  private boolean areValidNeighbors(Field origin, Field neighbour) {
    return allFields.contains(origin)
        && allFields.contains(neighbour)
        && getNeighbours(origin).contains(neighbour)
        && getNeighbours(neighbour).contains(origin);
  }

  /**
   * Calcule la case située à la même distance que {@code neighbour} par rapport à {@code origin},
   * utilisée pour les sauts (extended move).
   *
   * @param origin la case d'origine
   * @param neighbour la case voisine immédiate
   * @return la case située symétriquement au-delà du voisin
   */
  private Field calculateExtendedField(Field origin, Field neighbour) {
    int deltaX = neighbour.x() - origin.x();
    int deltaY = neighbour.y() - origin.y();
    return new Field(neighbour.x() + deltaX, neighbour.y() + deltaY);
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
    return boardSize == boardImpl.boardSize
        &&
        baseSize == boardImpl.baseSize
        &&
        milieuDuBoard == boardImpl.milieuDuBoard
        &&
        !comparerLesEnsemblesField(boardImpl);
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
