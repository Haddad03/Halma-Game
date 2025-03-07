package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StarModelFactoryTestExtra {

    @Test
    public void testCreateModelValid() {
        ModelFactory factory = new StarModelFactory();
        Model model = factory.createModel(3, new String[]{"Alice", "Bob"});
        assertNotNull(model);
    }

    @Test
    public void testCreateModelNullPlayers() {
        ModelFactory factory = new StarModelFactory();
        assertThrows(ModelInitializationException.class, () -> factory.createModel(3, null));
    }

    @Test
    public void testCreateModelEmptyPlayers() {
        ModelFactory factory = new StarModelFactory();
        assertThrows(ModelInitializationException.class, () -> factory.createModel(3, new String[]{}));
    }

    @Test
    public void testCreateModelInvalidSize() {
        ModelFactory factory = new StarModelFactory();
        assertThrows(ModelInitializationException.class, () -> factory.createModel(0, new String[]{"Alice", "Bob"}));
    }

    @Test
    public void testCreateModelSinglePlayer() {
        ModelFactory factory = new StarModelFactory();
        assertThrows(ModelInitializationException.class, () -> factory.createModel(3, new String[]{"Alice"}));
    }
}
