package ca.uqam.info.solanum.students.halma.integration;

import ca.uqam.info.solanum.inf2050.f24halma.integration.AbstractStarArtificialIntelligenceRunnerIntegrationTest;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.students.halma.controller.ControllerImpl;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;

public class StarArtificialIntelligenceRunnerIT extends AbstractStarArtificialIntelligenceRunnerIntegrationTest {

    @Override
    protected Controller createController(ModelFactory modelFactory, int baseSize, String[] playerNames) {
        return new ControllerImpl(modelFactory, baseSize, playerNames);
    }

    @Override
    protected String getAIName() {
        return "AI";
    }

    @Override
    protected ModelFactory createModelFactory() {
        return new StarModelFactory();
    }

    @Override
    protected boolean isWithTraces() {
        return false; // ou true si tu veux voir la sortie console
    }
}
