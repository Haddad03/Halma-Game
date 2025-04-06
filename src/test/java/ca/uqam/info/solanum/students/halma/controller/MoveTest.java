package ca.uqam.info.solanum.inf2050.f24halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.junit.Assert;
import org.junit.Test;

/**
 * Extra tests for Move record. Tests in this class are independent of board layout.
 *
 * @author Maximilian Schiedermeier
 */
public class MoveTest {
  @Test
  public void testMovesDetectedEqual() {
    // Test normal moves
    Move moveNormal = Move.deserializeMove("(00,00) -> (00,01)");
    Move moveNormal2 = Move.deserializeMove("(00,00) -> (00,01)");
    Assert.assertEquals("Semantically identical moves not detected equal", moveNormal, moveNormal2);
    // Test jumps
    Move moveJump = Move.deserializeMove("(00,00) => (00,02)");
    Move moveJump2 = Move.deserializeMove("(00,00) => (00,02)");
    Assert.assertEquals("Semantically identical moves not detected equal", moveJump, moveJump2);
    Assert.assertNotEquals("Semantically not identical moves not detected unequal", moveNormal,
        moveJump);
    // Test null jumps
    Move nullJump = Move.deserializeMove("(00,00) == (00,00)");
    Move nullJump2 = Move.deserializeMove("(00,00) == (00,00)");
    Assert.assertEquals("Semantically identical moves not detected equal", nullJump, nullJump2);
    Assert.assertNotEquals("Semantically not identical moves not detected unequal", nullJump,
        moveJump);
    Assert.assertNotEquals("Semantically not identical moves not detected unequal", nullJump,
        moveNormal);
  }

  @Test
  public void testMoveListsDetectedEqual() {
    List<Move> list1 = new LinkedList<>();
    List<Move> list2 = new LinkedList<>();
    // standard moves
    String stringMove1 = "(00,00) -> (00,01)";
    list1.add(Move.deserializeMove(stringMove1));
    list2.add(Move.deserializeMove(stringMove1));
    String stringMove2 = "(00,01) -> (00,02)";
    list1.add(Move.deserializeMove(stringMove2));
    list2.add(Move.deserializeMove(stringMove2));
    // jump
    String stringMove3 = "(00,00) => (00,02)";
    list1.add(Move.deserializeMove(stringMove3));
    list2.add(Move.deserializeMove(stringMove3));
    // null jump
    String stringMove4 = "(00,00) == (00,00)";
    list1.add(Move.deserializeMove(stringMove4));
    list2.add(Move.deserializeMove(stringMove4));
    Assert.assertEquals("List of moves not detected equal, although semantically identical", list1,
        list2);
    Assert.assertEquals("List of moves not detected equal, although semantically identical", list1,
        list2);
    Assert.assertEquals("List of moves not detected equal, although semantically identical", list1,
        list2);
    // Check if lists are considered equal
    Assert.assertEquals("List of moves not detected equal, although semantically identical", list1,
        list2);
  }

  @Test
  public void testMoveListDeserializeEquals() {
    String serializedList = "[(02,00) == (02,00), (02,00) => (02,02)]";
    List<Move> deserializedList = Move.deserializeMoveList(serializedList);
    List<Move> constructedList = new LinkedList<>();
    constructedList.add(new Move(new Field(02, 00), new Field(02, 00), false));
    constructedList.add(new Move(new Field(02, 00), new Field(02, 02), true));
    // Verify if lists are detected as equal
    Assert.assertEquals("Two deserialized move lists are not detected as equal", deserializedList,
        constructedList);
  }

  /**
   * Tests if move records can be correctly sorted. This test is excluded from grading, for the move
   * record is provided and sorting requires no student action to work.
   */
  @Test
  public void testMoveSorting() {
    List<Move> orderedMoves = new LinkedList<>();
    // Order of declaration is also the order expected by automated sorting
    // 0,0 -> 1,0
    Move originToRight = new Move(new Field(0, 0), new Field(1, 0), false);
    // 0,0 => 2,0
    Move originToRightJump = new Move(new Field(0, 0), new Field(2, 0), true);
    // 1,1 -> 2,1
    Move secondRowToRight = new Move(new Field(1, 1), new Field(2, 1), false);
    // 1,1 => 3,1
    Move secondRowToRightJump = new Move(new Field(1, 1), new Field(3, 1), true);
    orderedMoves.add(originToRight);
    orderedMoves.add(originToRightJump);
    orderedMoves.add(secondRowToRight);
    orderedMoves.add(secondRowToRightJump);
    List<Move> shuffledMoves = new LinkedList<>();
    shuffledMoves.addAll(orderedMoves);
    // Verify order can be restored after shuffling
    Collections.shuffle(shuffledMoves);
    Collections.sort(shuffledMoves);
    junit.framework.Assert.assertEquals("Sorting did not restore order of shuffled copy",
        orderedMoves, shuffledMoves);
  }

  @Test
  public void jumpDeserializeTest() {
    Move jumpMove = new Move(new Field(0, 0), new Field(1, 1), true);
    String serializedJumpMoveExpected = "(00,00) => (01,01)";
    Assert.assertEquals("Move serialization incorrect", jumpMove.toString(),
        serializedJumpMoveExpected);

    // Next test deserialization
    Move deserializedJumpMove = Move.deserializeMove(serializedJumpMoveExpected);
    Assert.assertEquals("Deserialized move does not correspond to original", jumpMove,
        deserializedJumpMove);
  }

  @Test
  public void nullJumpDeserializeTest() {
    // Null jumps are NOT considered jumps
    Move nullJumpMove = new Move(new Field(2, 8), new Field(2, 8), false);
    String serializedJumpMoveExpected = "(02,08) == (02,08)";
    Assert.assertEquals("Move serialization incorrect", nullJumpMove.toString(),
        serializedJumpMoveExpected);

    // Next test deserialization
    Move deserializedJumpMove = Move.deserializeMove(serializedJumpMoveExpected);
    Assert.assertEquals("Deserialized move does not correspond to original", nullJumpMove,
        deserializedJumpMove);
  }

  @Test
  public void testSerializedMoveListComparison() {
    Move jumpMove = new Move(new Field(2, 8), new Field(2, 4), true);
    Move nullJumpMove = new Move(new Field(2, 8), new Field(2, 8), false);
    List<Move> moves = new LinkedList<>();
    moves.add(jumpMove);
    moves.add(nullJumpMove);

    String serializedListExpected = "[(02,08) => (02,04), (02,08) == (02,08)]";
    Assert.assertEquals("Move list serialization incorrect", moves.toString(),
        serializedListExpected);

    // Test deserialization
    List<Move> deserializedMoves = Move.deserializeMoveList(serializedListExpected);
    Assert.assertEquals("Deserialized list does not match original", deserializedMoves, moves);
  }
}
