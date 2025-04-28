package ca.uqam.info.solanum.students.halma.integration;

import ca.uqam.info.solanum.students.halma.controller.ControllerImpl;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import ca.uqam.info.solanum.students.halma.view.ai.MadMaxMoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import org.junit.Test;

public class MyMadMaxIntegrationTestIT extends StarArtificialIntelligenceRunnerIT {

    @Test
    public void testSixMadMax() {
        // Base size
        int baseSize = 2;
        // Joueurs IA
        String[] playerNames = {"AI", "AI", "AI", "AI", "AI", "AI"};

        // Créer le modèle et le contrôleur
        ModelFactory modelFactory = new StarModelFactory();
        Controller controller = new ControllerImpl(modelFactory, baseSize, playerNames);

        // Créer les MoveSelectors (6 MadMax)
        MoveSelector[] moveSelectors = new MoveSelector[playerNames.length];
        for (int i = 0; i < moveSelectors.length; i++) {
            moveSelectors[i] = new MadMaxMoveSelector();
        }

        // Lancer le test avec le bon competeArtificialIntelligences
        competeArtificialIntelligences(controller, moveSelectors, baseSize, false, false);
    }
}
