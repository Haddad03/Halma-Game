package ca.uqam.info.solanum.students.halma.controller;

import static ca.uqam.info.solanum.inf2050.f24halma.controller.Move.deserializeMoveList;
import static ca.uqam.info.solanum.inf2050.f24halma.model.Field.deserializeSetOfFields;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import junit.framework.Assert;
import org.junit.Test;

/**
 * Generic functionality for all controller tests, regardless of board shape.
 */
public abstract class AbstractControllerTest {

  public abstract Controller getController(int baseSize, String[] players);

  public abstract Controller getControllerForMinimalImplementingShape();

  public abstract Controller getControllerForDefaultImplementingShape();

  /**
   * Shape independent test, to check access on nonexistent board field. Must throw exception.
   */
  @Test(expected = FieldException.class)
  public void testRejectInvalidClearQuery() {
    Controller controller = getControllerForDefaultImplementingShape();
    controller.getModel().isClear(new Field(-1, -1));
  }

  /**
   * Verify that home zones do not change when performing player move.
   */
  @Test
  public void testHomeZonesUnchanged() {
    Controller controller = getControllerForDefaultImplementingShape();
    Set<Field> originalHomeZones = controller.getModel().getBoard().getAllHomeFields();
    controller.performMove(controller.getPlayerMoves().getFirst());
    Assert.assertEquals("Home-Zones must not evolve during gameplay.", originalHomeZones,
        controller.getModel().getBoard().getAllHomeFields());
  }

  /**
   * Helper for shape specific test, to check if moves for blank test game are correctly produced.
   */
  protected void testGetMovesNewGame(int amountMovesExpected) {
    Controller controller = getControllerForDefaultImplementingShape();
    List<Move> moves = controller.getPlayerMoves();
    Assert.assertEquals(amountMovesExpected, moves.size());
  }

  /**
   * Helper method to compare a list of controller-generated solutions to a serialized list of
   * expected moves.
   */
  protected void assertOfferedMovesEquals(String expectedMovesSerialized, Controller controller) {
    List<Move> expectedMoves = deserializeMoveList(expectedMovesSerialized);
    // Compare to actual offered list of moves:
    List<Move> offeredMoves = controller.getPlayerMoves();
    // Make deep copy before test
    offeredMoves = Move.deserializeMoveList(offeredMoves.toString());
    Collections.sort(offeredMoves);
    org.junit.Assert.assertEquals(
        "Controller returned list of player moves differs from expected result.", expectedMoves,
        offeredMoves);
  }

  protected void assertPlayerPositionsEquals(String expectedPositionsSerialized,
                                             int preMovePlayerIndex, Controller controller) {
    Set<Field> expectedPositionsSet = deserializeSetOfFields(expectedPositionsSerialized);
    Set<Field> positionsAfterMove = controller.getModel().getPlayerFields(preMovePlayerIndex);
    org.junit.Assert.assertEquals("Player figures are not at expected positions after move.",
        expectedPositionsSet, positionsAfterMove);
  }

  protected void makeMoveAndAssertOutcome(Move move, Controller controller,
                                          String expectedSerializedFieldsSet,
                                          String expectedFollowupMoveOptionsSerialized) {
    // Index of current player, before move is made.
    int playerIndexPreMove = controller.getModel().getCurrentPlayer();
    // Request doing the given move
    int expectedFollowUpPlayer = analyzeMoveForPlayerMoveOn(playerIndexPreMove, move, controller);
    controller.performMove(move);

    // Verify if resulting player is correct
    assertCurrentPlayerEquals(expectedFollowUpPlayer, controller);

    // Verify if resulting figure positions are correct
    assertPlayerPositionsEquals(expectedSerializedFieldsSet, playerIndexPreMove, controller);

    // Verify if options for follow-up move are correct
    List<Move> followUpMovesExpected =
        Move.deserializeMoveList(expectedFollowupMoveOptionsSerialized);
    List<Move> followUpMovesComputedByController = controller.getPlayerMoves();
    // Potentially an immutable object... I create a deep copy before I sort
    followUpMovesComputedByController =
        Move.deserializeMoveList(followUpMovesComputedByController.toString());
    org.junit.Assert.assertEquals("Controller provided options for follow-up moves incorrect.",
        followUpMovesExpected, followUpMovesComputedByController);
  }

  /**
   * Analyzes a provided move and returns the expected next player.
   *
   * @param move       as the move to be executed
   * @param controller as the controller to access the halma game instance
   * @return index of either next player or current player, depending on move nature.
   */
  protected int analyzeMoveForPlayerMoveOn(int playerIndexPreMove, Move move,
                                           Controller controller) {
    int nextPlayerInOrder =
        (playerIndexPreMove + 1) % controller.getModel().getPlayerNames().length;

    // If not a jump, next player is next in order
    if (!move.jump()) {
      return nextPlayerInOrder;
    }

    // If a null jump, next player is next in order
    if (move.jump() && (move.origin().equals(move.target()))) {
      return nextPlayerInOrder;
    }

    // Otherwise it was a jump the player remains the same
    return controller.getModel().getCurrentPlayer();
  }

  /**
   * Verifies if current player matches the expected index.
   *
   * @param expectedPlayer   as the expected player index.
   * @param squareController as the controller returning the current player.
   */
  protected void assertCurrentPlayerEquals(int expectedPlayer, Controller squareController) {
    // Verify outcome (must be turn of next player)
    int currentPlayer = squareController.getModel().getCurrentPlayer();
    org.junit.Assert.assertEquals(
        "Game did not pass on to next player after last possible move decision.", expectedPlayer,
        currentPlayer);
  }

  @Test
  public void testAntiJumpRejected() {
    Controller controller = getControllerForDefaultImplementingShape();

    // Find a sample jump (the first object in list of all moves that is a jump
    Optional<Move> jumpOptional =
        controller.getPlayerMoves().stream().filter(Move::jump).findFirst();
    Move jump;
    if (jumpOptional.isPresent()) {
      jump = jumpOptional.get();
    } else {
      throw new RuntimeException(
          "Cannot extract jump from sample game. The layout contains no jumps at game start.");
    }

    // Create the inverted jump
    Move antiJump = new Move(jump.target(), jump.origin(), true);

    // Perform jump, and verify the antijump is not allowed afterwards.
    controller.performMove(jump);
    org.junit.Assert.assertFalse(
        "Anti jump must not be contained in move list, after jumps has been performed.",
        controller.getPlayerMoves().contains(antiJump));
  }
}
