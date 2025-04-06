package ca.uqam.info.solanum.inf2050.f24halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import java.util.Collections;
import java.util.List;
import org.junit.Assert;
import org.junit.Test;

/**
 * Tests for testing the halma controller, specifically for star shaped layouts.
 *
 * @author Maximilian Schiedermeier
 */
public abstract class AbstractStarControllerTest extends AbstractControllerTest {

  @Override
  public Controller getControllerForMinimalImplementingShape() {
    return getController(1, new String[] {"Max", "Hafedh", "Jean"});
  }

  @Override
  public Controller getControllerForDefaultImplementingShape() {
    return getController(2, new String[] {"Max", "Hafedh", "Jean"});
  }

  /**
   * Star specific simple initial test, to check if moves for blank test game are correctly
   * produced.
   */
  @Test
  public void testGetMovesNewStarGame() {
    // At start for default star game, current player must have 6 valid moves.
    testGetMovesNewGame(6);
  }

  @Test
  public void testMinimalStarGameInitialMoves() {

    String expectedMovesSerialized = "[(00,03) -> (01,02), (00,03) -> (01,04)]";

    // Create star shaped game with base size 1 (smallest possible)
    assertOfferedMovesEquals(expectedMovesSerialized, getControllerForMinimalImplementingShape());
  }

  @Test
  public void testDefaultStarGameInitialMoves() {

    String expectedMovesSerialized =
        "[(01,05) -> (02,04), (01,05) -> (02,06), (00,06) => (02,04), (00,06) => (02,08), (01,07)"
            + " -> (02,06), (01,07) -> (02,08)]";

    // Create star shaped game with base size 2 (default)
    assertOfferedMovesEquals(expectedMovesSerialized, getControllerForDefaultImplementingShape());
  }

  @Test
  public void testLargeStarGameInitialMoves() {

    String expectedMovesSerialized =
        "[(02,07) -> (03,06), (02,07) -> (03,08), (01,08) => (03,06), (01,08) => (03,10), (02,09)"
            + " -> (03,08), (02,09) -> (03,10), (01,10) => (03,08), (01,10) => (03,12), (02,11) "
            + "-> (03,10), (02,11) -> (03,12)]";

    // Create star shaped game with base size 3 (large)
    assertOfferedMovesEquals(expectedMovesSerialized,
        getController(3, new String[] {"Max", "Hafedh", "Jean"}));
  }

  @Test
  public void testJumpFollowUp() {
    Controller defaultSizeController = getControllerForDefaultImplementingShape();

    assertOfferedMovesEquals(
        "[(01,05) -> (02,04), (01,05) -> (02,06), (00,06) => (02,04), (00,06) => (02,08), (01,07)"
            + " -> (02,06), (01,07) -> (02,08)]", defaultSizeController);

    // Let player 0 perform a jump.
    // Verify it is still player 0s turn after the jump, and the subsequent list of possible
    // moves contains only a null jump.
    makeMoveAndAssertOutcome(Move.deserializeMove("(00,06) => (02,04)"), defaultSizeController,
        "[(02,04), (01,05), (01,07)]", "(02,04) == (02,04)");
  }

  @Test
  public void testPostJumpMultiOptions() {

    Controller defaultSizeController = getControllerForDefaultImplementingShape();

    // Maneuver into situation where consecutive jumps are possible.
    defaultSizeController.performMove(Move.deserializeMove("(01,05) -> (02,06)"));
    // let the other two players anything (does not matter what exactly they do, as long as no
    // jumps)
    defaultSizeController.performMove(Move.deserializeMove("(05,01) -> (04,02)"));
    defaultSizeController.performMove(Move.deserializeMove("(05,11) -> (05,09)"));

    // Only perform first jump.
    // Verify it is player0's turn
    Assert.assertEquals("Should be player 0's turn, but the model says otherwise.",
        defaultSizeController.getModel().getCurrentPlayer(), 0);
    defaultSizeController.performMove(Move.deserializeMove("(00,06) => (02,08)"));

    // Verify it is still player 0's turn and verify the two expected options.
    Assert.assertEquals("Should be player 0's turn, but the model says otherwise.",
        defaultSizeController.getModel().getCurrentPlayer(), 0);
    List<Move> expectedMoves = Move.deserializeMoveList("(02,08) == (02,08), (02,08) => (02,04)");
    List<Move> controllerProducedMoves = defaultSizeController.getPlayerMoves();
    Collections.sort(expectedMoves);
    Collections.sort(controllerProducedMoves);

    Assert.assertEquals(
        "After previous jump, player 0 should have two options: Null jump and continuing to jump",
        expectedMoves, controllerProducedMoves);
  }

  @Test
  public void testSmallStarGameInitialMovesSequence() {

    // Create star shaped game with base size 2 (default)
    Controller defaultShapeController = getControllerForMinimalImplementingShape();

    // Test a programmed series of moves, and verify the outcome
    // Player 0, ordinary move
    defaultShapeController.performMove(Move.deserializeMove("(00,03) -> (01,04)"));
    // Player 1, ordinary move
    defaultShapeController.performMove(Move.deserializeMove("(03,00) -> (02,01)"));
    // Player 2, ordinary move
    defaultShapeController.performMove(Move.deserializeMove("(03,06) -> (02,05)"));
    // Player 0, jump move
    defaultShapeController.performMove(Move.deserializeMove("(01,04) => (03,06)"));

    // Verify it is still player 0's turn (previous move was a jump)
    Assert.assertEquals("Current player should be 0", 0,
        defaultShapeController.getModel().getCurrentPlayer());

    // Verify position of figures on board
    Assert.assertEquals("Player 0 figure position incorrect",
        Field.deserializeSetOfFields("[(03,06)]"),
        defaultShapeController.getModel().getPlayerFields(0));
    Assert.assertEquals("Player 1 figure position incorrect",
        Field.deserializeSetOfFields("[(02,01)]"),
        defaultShapeController.getModel().getPlayerFields(1));
    Assert.assertEquals("Player 2 figure position incorrect",
        Field.deserializeSetOfFields("[(02,05)]"),
        defaultShapeController.getModel().getPlayerFields(2));
  }

  /**
   * Test has been disabled due to overly high resource consumption in combination with mutation
   * testing.
   *
   * @Test
   */
  public void testMassiveStarGameInitialMoves() {

    String expectedMovesSerialized =
        "[(28,62) => (30,60), (28,62) => (30,64), (28,64) => (30,62), (28,64) => (30,66), (28,66)"
            + " => (30,64), (28,66) => (30,68), (28,68) => (30,66), (28,68) => (30,70), (28,70) "
            + "=> (30,68), (28,70) => (30,72), (28,72) => (30,70), (28,72) => (30,74), (28,74) =>"
            + " (30,72), (28,74) => (30,76), (28,76) => (30,78), (28,76) => (30,74), (28,78) => "
            + "(30,76), (28,78) => (30,80), (28,80) => (30,78), (28,80) => (30,82), (28,82) => "
            + "(30,80), (28,82) => (30,84), (28,84) => (30,82), (28,84) => (30,86), (28,86) => "
            + "(30,84), (28,86) => (30,88), (28,88) => (30,86), (28,88) => (30,90), (28,90) => "
            + "(30,88), (28,90) => (30,92), (29,61) -> (30,62), (29,61) -> (30,60), (28,92) => "
            + "(30,94), (28,92) => (30,90), (29,63) -> (30,62), (29,63) -> (30,64), (28,94) => "
            + "(30,92), (28,94) => (30,96), (29,65) -> (30,64), (29,65) -> (30,66), (28,96) => "
            + "(30,94), (28,96) => (30,98), (29,67) -> (30,66), (29,67) -> (30,68), (28,98) => "
            + "(30,96), (28,98) => (30,100), (29,69) -> (30,68), (29,69) -> (30,70), (28,100) => "
            + "(30,98), (28,100) => (30,102), (29,71) -> (30,70), (29,71) -> (30,72), (28,102) =>"
            + " (30,100), (28,102) => (30,104), (29,73) -> (30,72), (29,73) -> (30,74), (28,104) "
            + "=> (30,102), (28,104) => (30,106), (29,75) -> (30,74), (29,75) -> (30,76), (28,"
            + "106) => (30,104), (28,106) => (30,108), (29,77) -> (30,78), (29,77) -> (30,76), "
            + "(28,108) => (30,110), (28,108) => (30,106), (29,79) -> (30,78), (29,79) -> (30,80)"
            + ", (28,110) => (30,108), (28,110) => (30,112), (29,81) -> (30,80), (29,81) -> (30,"
            + "82), (28,112) => (30,110), (28,112) => (30,114), (29,83) -> (30,82), (29,83) -> "
            + "(30,84), (28,114) => (30,112), (28,114) => (30,116), (29,85) -> (30,84), (29,85) "
            + "-> (30,86), (28,116) => (30,114), (28,116) => (30,118), (29,87) -> (30,86), (29,"
            + "87) -> (30,88), (28,118) => (30,116), (28,118) => (30,120), (29,89) -> (30,88), "
            + "(29,89) -> (30,90), (29,91) -> (30,90), (29,91) -> (30,92), (29,93) -> (30,94), "
            + "(29,93) -> (30,92), (29,95) -> (30,94), (29,95) -> (30,96), (29,97) -> (30,96), "
            + "(29,97) -> (30,98), (29,99) -> (30,98), (29,99) -> (30,100), (29,101) -> (30,100),"
            + " (29,101) -> (30,102), (29,103) -> (30,102), (29,103) -> (30,104), (29,105) -> "
            + "(30,104), (29,105) -> (30,106), (29,107) -> (30,106), (29,107) -> (30,108), (29,"
            + "109) -> (30,110), (29,109) -> (30,108), (29,111) -> (30,110), (29,111) -> (30,112)"
            + ", (29,113) -> (30,112), (29,113) -> (30,114), (29,115) -> (30,114), (29,115) -> "
            + "(30,116), (29,117) -> (30,116), (29,117) -> (30,118), (29,119) -> (30,118), (29,"
            + "119) -> (30,120)]";

    assertOfferedMovesEquals(expectedMovesSerialized,
        getController(30, new String[] {"Max", "Hafedh", "Jean"}));
  }

  /**
   * A small integration tests for reaching game end on a programmed path.
   */
  @Test
  public void testSmallStarMovesToGameOver() {

    // Create small star
    Controller miniStarController = getControllerForMinimalImplementingShape();

    // Run programmed path of player actions and assert all intermediate steps.
    // Verify its player 0's turn at start
    int currentPlayer = 0;
    Assert.assertEquals("Incorrect current player", currentPlayer++,
        miniStarController.getModel().getCurrentPlayer());

    // Programmed path, leading to game over:
    System.out.println(miniStarController.getPlayerMoves());
    miniStarController.performMove(Move.deserializeMove("(00,03) -> (01,02)"));
    miniStarController.performMove(Move.deserializeMove("(03,00) -> (02,01)"));
    miniStarController.performMove(Move.deserializeMove("(03,06) -> (02,05)"));

    miniStarController.performMove(Move.deserializeMove("(01,02) -> (02,03)"));
    miniStarController.performMove(Move.deserializeMove("(02,01) -> (01,00)"));
    miniStarController.performMove(Move.deserializeMove("(02,05) -> (01,04)"));

    miniStarController.performMove(Move.deserializeMove("(02,03) -> (03,02)"));
    miniStarController.performMove(Move.deserializeMove("(01,00) -> (02,01)"));
    miniStarController.performMove(Move.deserializeMove("(01,04) -> (02,05)"));

    miniStarController.performMove(Move.deserializeMove("(03,02) -> (04,03)"));
    Assert.assertTrue("Game should be over now.", miniStarController.isGameOver());
  }

  // ADVANCED TESTS FOR TP3 GRADING ----------
}
