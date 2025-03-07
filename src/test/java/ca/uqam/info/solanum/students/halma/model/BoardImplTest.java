package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

public class BoardImplTest {

    @Test
    public void testGetNeighbours() {
        BoardImpl board = new BoardImpl(3);
        // Prendre une case qui existe sur le plateau
        Field testField = board.getAllFields().iterator().next();
        Set<Field> neighbours = board.getNeighbours(testField);
        assertNotNull(neighbours);
        assertFalse(neighbours.isEmpty(), "La case doit avoir au moins un voisin.");
    }

    @Test
    public void testGetExtendedNeighbourValid() {
        BoardImpl board = new BoardImpl(3);
        // Sélectionner une case qui existe sur le plateau
        Field var1 = board.getAllFields().iterator().next(); // Prend une case valide au hasard
        Field var2 = board.getNeighbours(var1).iterator().next(); // Prend un voisin valide
        assertNotNull(var2, "var1 doit avoir au moins un voisin");
        Field extended = board.getExtendedNeighbour(var1, var2);
        assertNotNull(extended);
    }

    @Test
    public void testGetExtendedNeighbourOnHexagonalBoard() {
        BoardImpl board = new BoardImpl(3);
        // Sélectionner une case intérieure du plateau
        Field var1 = new Field(0, 9);
        Field var2 = new Field(1, 10); // Supposé voisin diagonal
        Field extended = board.getExtendedNeighbour(var1, var2);
        // Vérifier si le voisin étendu est bien placé
        assertNotNull(extended, "Le voisin étendu ne devrait pas être null.");
        assertTrue(board.getAllFields().contains(extended), "Le voisin étendu doit être sur le plateau.");
    }

    @Test
    public void testGetAllFieldsNotEmpty() {
        BoardImpl board = new BoardImpl(3);
        assertFalse(board.getAllFields().isEmpty());
    }
}
