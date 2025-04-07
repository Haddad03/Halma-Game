package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.AbstractStarControllerTest;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;

public class StarControllerTest extends AbstractStarControllerTest {

  @Override
  public Controller getController(int baseSize, String[] playerNames) {
    ModelFactory modelFactory = new StarModelFactory(); // suppose que le constructeur par défaut fonctionne
    return new ControllerImpl(modelFactory, baseSize, playerNames);
  }
}

