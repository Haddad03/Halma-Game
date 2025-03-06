package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import org.junit.Assert;
import org.junit.Test;

import java.util.Set;

public class BoardImplTest {

    @Test
    public void testGetNeighbours() {
        BoardImpl board = new BoardImpl(3);

        // Prendre une case qui existe sur le plateau
        Field testField = board.getAllFields().iterator().next();

        Set<Field> neighbours = board.getNeighbours(testField);

        Assert.assertNotNull(neighbours);
        Assert.assertFalse("La case doit avoir au moins un voisin.", neighbours.isEmpty());
    }

    @Test
    public void testGetExtendedNeighbourValid() throws Exception {
        BoardImpl board = new BoardImpl(3);

        // Sélectionner une case qui existe sur le plateau
        Field var1 = board.getAllFields().iterator().next(); // Prend une case valide au hasard
        Field var2 = board.getNeighbours(var1).iterator().next(); // Prend un voisin valide

        Assert.assertNotNull("var1 doit avoir au moins un voisin", var2);

        Field extended = board.getExtendedNeighbour(var1, var2);
        Assert.assertNotNull(extended);
    }

    @Test
    public void testGetExtendedNeighbourOnHexagonalBoard() throws Exception {
        BoardImpl board = new BoardImpl(3);

        // Sélectionner une case intérieure du plateau
        Field var1 = new Field(0, 9);
        Field var2 = new Field(1, 10); // Supposé voisin diagonal

        Field extended = board.getExtendedNeighbour(var1, var2);

        // Vérifier si le voisin étendu est bien placé
        Assert.assertNotNull("Le voisin étendu ne devrait pas être null.", extended);
        Assert.assertTrue("Le voisin étendu doit être sur le plateau.", board.getAllFields().contains(extended));
    }

    @Test
    public void testGetAllFieldsNotEmpty() {
        BoardImpl board = new BoardImpl(3);
        Assert.assertFalse(board.getAllFields().isEmpty());
    }
}
