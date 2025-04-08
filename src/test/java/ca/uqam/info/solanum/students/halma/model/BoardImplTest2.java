package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import org.junit.Before;
import org.junit.Test;

import java.util.Set;

import static org.junit.Assert.*;

public class BoardImplTest2 {

  private BoardImpl board;
  private final int baseSize = 3; // Taille de base pour les tests

  @Before
  public void setUp() {
    board = new BoardImpl(baseSize);
  }

  @Test
  public void testGetHomeFieldsForPlayer_Player3() {
    // Obtenir les cases de départ pour le joueur 3
    Set<Field> homeFields = board.getHomeFieldsForPlayer(3);

    // Vérifier que l'ensemble n'est pas vide
    assertFalse("L'ensemble des cases de départ du joueur 3 ne devrait pas être vide",
        homeFields.isEmpty());

    // Calculer le milieu du plateau
    int milieuDuBoard = baseSize * 2 + 1;

    // Vérifier que toutes les cases respectent la condition pour le joueur 3
    for (Field field : homeFields) {
      assertTrue("Toutes les cases de départ du joueur 3 doivent avoir x > " + milieuDuBoard,
          field.x() > milieuDuBoard);
    }
  }

  @Test
  public void testGetHomeFieldsForPlayer_Player4() {
    // Obtenir les cases de départ pour le joueur 4
    Set<Field> homeFields = board.getHomeFieldsForPlayer(4);

    // Vérifier que l'ensemble n'est pas vide
    assertFalse("L'ensemble des cases de départ du joueur 4 ne devrait pas être vide",
        homeFields.isEmpty());

    // Calculer les valeurs nécessaires
    int milieuDuBoard = baseSize * 2 + 1;
    int boardSize = baseSize * 4 + 1;

    // Vérifier que toutes les cases respectent les conditions pour le joueur 4
    for (Field field : homeFields) {
      assertTrue("Les cases de départ du joueur 4 doivent avoir y > " + boardSize,
          field.y() > boardSize);
      assertTrue("Les cases de départ du joueur 4 doivent avoir x <= " + milieuDuBoard,
          field.x() <= milieuDuBoard);
    }
  }

  @Test
  public void testGetHomeFieldsForPlayer_Player5() {
    // Obtenir les cases de départ pour le joueur 5
    Set<Field> homeFields = board.getHomeFieldsForPlayer(5);

    // Vérifier que l'ensemble n'est pas vide
    assertFalse("L'ensemble des cases de départ du joueur 5 ne devrait pas être vide",
        homeFields.isEmpty());

    // Calculer les valeurs nécessaires
    int milieuDuBoard = baseSize * 2 + 1;
    int boardSize = baseSize * 4 + 1;

    // Vérifier que toutes les cases respectent les conditions pour le joueur 5
    for (Field field : homeFields) {
      assertTrue("Les cases de départ du joueur 5 doivent avoir y < " + boardSize,
          field.y() < boardSize);
      assertTrue("Les cases de départ du joueur 5 doivent avoir x <= " + milieuDuBoard,
          field.x() <= milieuDuBoard);
    }
  }

  @Test
  public void testGetHomeFieldsForPlayer_InvalidPlayerIndex() {
    // Obtenir les cases pour un joueur avec un index invalide
    Set<Field> homeFields = board.getHomeFieldsForPlayer(6);

    // Vérifier que l'ensemble est vide pour un index invalide
    assertTrue("L'ensemble des cases de départ devrait être vide pour un index de joueur invalide",
        homeFields.isEmpty());
  }

  @Test
  public void testGetHomeFieldsForPlayer_EnsembleDisjoint() {
    // Vérifier que les zones de départ des joueurs 3, 4 et 5 sont disjointes
    Set<Field> player3Fields = board.getHomeFieldsForPlayer(3);
    Set<Field> player4Fields = board.getHomeFieldsForPlayer(4);
    Set<Field> player5Fields = board.getHomeFieldsForPlayer(5);

    // Vérifier que les ensembles sont disjoints deux à deux
    for (Field field : player3Fields) {
      assertFalse("Les zones des joueurs 3 et 4 doivent être disjointes",
          player4Fields.contains(field));
      assertFalse("Les zones des joueurs 3 et 5 doivent être disjointes",
          player5Fields.contains(field));
    }

    for (Field field : player4Fields) {
      assertFalse("Les zones des joueurs 4 et 5 doivent être disjointes",
          player5Fields.contains(field));
    }
  }
}
