package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Set;

public class BoardImplTest {
    private BoardImpl board;

    @Before
    public void setUp() {
        board = new BoardImpl(3);
    }

    @Test
    public void testGetNeighbours() {
        Field testField = board.getAllFields().iterator().next();
        Set<Field> neighbours = board.getNeighbours(testField);
        assertNotNull(neighbours);
        assertFalse(neighbours.isEmpty());
    }

    @Test
    public void testGetExtendedNeighbourValid() {
        Field var1 = board.getAllFields().iterator().next();
        Field var2 = board.getNeighbours(var1).iterator().next();
        assertNotNull(var2);
        Field extended = board.getExtendedNeighbour(var1, var2);
        assertNotNull(extended);
    }

    @Test
    public void testGetExtendedNeighbourOnHexagonalBoard() {
        Field var1 = new Field(0, 9);
        Field var2 = new Field(1, 10);
        Field extended = board.getExtendedNeighbour(var1, var2);
        assertNotNull(extended);
        assertTrue(board.getAllFields().contains(extended));
    }

    @Test
    public void testGetAllFieldsNotEmpty() {
        assertFalse(board.getAllFields().isEmpty());
    }

    @Test
    public void testAllHomeFieldsNotEmpty() {
        Set<Field> homeFields = board.getAllHomeFields();
        assertNotNull(homeFields);
        assertFalse(homeFields.isEmpty());
    }

    @Test
    public void testTargetFieldsAllPlayers() {
        for (int i = 0; i < 6; i++) {
            Set<Field> targets = board.getTargetFieldsForPlayer(i);
            assertNotNull("Target fields for player " + i + " should not be null", targets);
        }
    }

    @Test
    public void testEqualsWithNull() {
        BoardImpl board = new BoardImpl(3);
        assertFalse(board.equals(null));
    }

    @Test
    public void testEqualsWithDifferentType() {
        BoardImpl board = new BoardImpl(3);
        assertFalse(board.equals("not a board"));
    }

    @Test
    public void testEqualsSelf() {
        assertTrue(board.equals(board));
    }

    @Test
    public void testNotEqualsNull() {
        assertFalse(board.equals(null));
    }

    @Test
    public void testNotEqualsDifferentType() {
        assertFalse(board.equals("not a board"));
    }



}
