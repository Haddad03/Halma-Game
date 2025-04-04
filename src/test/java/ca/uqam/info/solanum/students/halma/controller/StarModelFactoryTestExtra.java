package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class StarModelFactoryTestExtra {
    private ModelFactory factory;

    @Before
    public void setUp() {
        factory = new StarModelFactory();
    }

    @Test
    public void testCreateModelValid() {
        Model model = factory.createModel(3, new String[]{"Alice", "Bob"});
        assertNotNull(model);
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelNullPlayers() {
        factory.createModel(3, null);
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelEmptyPlayers() {
        factory.createModel(3, new String[]{});
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelInvalidSize() {
        factory.createModel(0, new String[]{"Alice", "Bob"});
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelSinglePlayer() {
        factory.createModel(3, new String[]{"Alice"});
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelWithNoPlayersThrows() {
        ModelFactory factory = new StarModelFactory();
        factory.createModel(2, new String[]{});
    }

}
