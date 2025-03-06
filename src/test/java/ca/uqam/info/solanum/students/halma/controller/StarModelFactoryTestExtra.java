package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import org.junit.Assert;
import org.junit.Test;

public class StarModelFactoryTestExtra {

    @Test
    public void testCreateModelValid() {
        ModelFactory factory = new StarModelFactory();
        Model model = factory.createModel(3, new String[]{"Alice", "Bob"});
        Assert.assertNotNull(model);
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelNullPlayers() {
        ModelFactory factory = new StarModelFactory();
        factory.createModel(3, null);
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelEmptyPlayers() {
        ModelFactory factory = new StarModelFactory();
        factory.createModel(3, new String[]{});
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelInvalidSize() {
        ModelFactory factory = new StarModelFactory();
        factory.createModel(0, new String[]{"Alice", "Bob"});
    }

    @Test(expected = ModelInitializationException.class)
    public void testCreateModelSinglePlayer() {
        ModelFactory factory = new StarModelFactory();
        factory.createModel(3, new String[]{"Alice"});
    }
}
