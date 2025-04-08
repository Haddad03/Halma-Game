package ca.uqam.info.solanum.students.halma.controller;

//package ca.uqam.info.solanum.students.halma.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import org.junit.Before;
import org.junit.Test;

public class StarModelFactoryTest2 {

  private ModelFactory factory;

  @Before
  public void setUp() {
    factory = new StarModelFactory();
  }

  @Test
  public void testCreateModel_NullPlayers_Explicit() {
    boolean exceptionCaught = false;
    try {
      factory.createModel(3, null);
    } catch (ModelInitializationException e) {
      exceptionCaught = true;
      assertEquals("Les noms des joueurs ne peut pas être vide.", e.getMessage());
    }
    assertTrue("L'exception attendue n'a pas été lancée", exceptionCaught);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModel_NullPlayers() {
    // Test que l'exception est lancée lorsque le tableau de joueurs est null
    factory.createModel(3, null);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModel_InsufficientPlayers() {
    // Test que l'exception est lancée lorsque le nombre de joueurs est < 2
    String[] players = new String[1];
    players[0] = "Joueur1";
    factory.createModel(3, players);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModel_EmptyPlayersArray() {
    // Test que l'exception est lancée avec un tableau vide
    String[] players = new String[0];
    factory.createModel(3, players);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModel_InvalidBaseSize_Zero() {
    // Test que l'exception est lancée lorsque baseSize est 0
    String[] players = {"Joueur1", "Joueur2"};
    factory.createModel(0, players);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModel_InvalidBaseSize_Negative() {
    // Test que l'exception est lancée lorsque baseSize est négatif
    String[] players = {"Joueur1", "Joueur2"};
    factory.createModel(-1, players);
  }

  @Test
  public void testCreateModel_ValidParameters() {
    // Test que la méthode fonctionne avec des paramètres valides
    String[] players = {"Joueur1", "Joueur2"};
    Model model = factory.createModel(3, players);
    // Vérifier que le modèle a été créé avec succès
    assert model != null : "Le modèle ne devrait pas être null";
  }

  @Test
  public void testCreateModel_EdgeCase_MinimumValidParameters() {
    // Test avec les valeurs minimales valides
    String[] players = {"Joueur1", "Joueur2"};
    Model model = factory.createModel(1, players);
    // Vérifier que le modèle a été créé avec succès
    assert model != null : "Le modèle ne devrait pas être null avec baseSize=1 et 2 joueurs";
  }
}
