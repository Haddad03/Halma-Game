package ca.uqam.info.solanum.students.halma.model;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import java.lang.reflect.Method;
import org.junit.Test;

public class ModelImplTest {
  @Test
  public void testPlayerFieldsEqual() throws Exception {
    // Création de deux modèles identiques
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    ModelImpl model1 = new ModelImpl(2, players);
    ModelImpl model2 = new ModelImpl(2, players);
    // Accès à la méthode privée playerFieldsEqual par réflexion
    Method playerFieldsEqualMethod = ModelImpl.class.getDeclaredMethod(
        "playerFieldsEqual",
        ModelImpl.class
    );
    playerFieldsEqualMethod.setAccessible(true);
    // Test 1: Vérifier que les deux modèles sont initialement égaux
    boolean resultat = (boolean) playerFieldsEqualMethod.invoke(model1, model2);
    assertTrue("Les champs des joueurs devraient être égaux pour deux modèles identiques",
        resultat);
    // Test 2: Modifier un des modèles et vérifier que les champs ne sont plus égaux
    // Trouver une case libre dans le modèle et l'occuper avec le joueur 1
    Field caseLibre = null;
    for (Field field : ((BoardImpl) model1.getBoard()).getAllFields()) {
      if (model1.isClear(field)) {
        caseLibre = field;
        break;
      }
    }
    assertNotNull("Impossible de trouver une case libre pour le test", caseLibre);
    // Occuper cette case avec le joueur 1 uniquement dans le premier modèle
    model1.occupyField(1, caseLibre);
    // Vérifier que les champs ne sont plus égaux
    resultat = (boolean) playerFieldsEqualMethod.invoke(model1, model2);
    assertFalse("Les champs des joueurs ne devraient plus être égaux après modification", resultat);
  }

  @Test
  public void testEnsembleCaseNonEgausx() throws Exception {
    // Création de deux modèles identiques
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    ModelImpl model1 = new ModelImpl(2, players);
    ModelImpl model2 = new ModelImpl(2, players);
    // Accès à la méthode privée ensembleCaseNonEgausx par réflexion
    Method ensembleCaseNonEgausxMethod = ModelImpl.class.getDeclaredMethod(
        "ensembleCaseNonEgausx",
        ModelImpl.class
    );
    ensembleCaseNonEgausxMethod.setAccessible(true);
    // Test 1: Vérifier que les deux modèles sont initialement égaux
    boolean resultat = (boolean) ensembleCaseNonEgausxMethod.invoke(model1, model2);
    assertFalse("Les ensembles de cases devraient être égaux pour deux modèles identiques",
        resultat);
    // Test 2: Modifier un des modèles et vérifier que les ensembles ne sont plus égaux
    // Trouver une case libre dans le modèle et l'occuper avec le joueur 2
    Field caseLibre = null;
    for (Field field : ((BoardImpl) model1.getBoard()).getAllFields()) {
      if (model1.isClear(field)) {
        caseLibre = field;
        break;
      }
    }
    assertNotNull("Impossible de trouver une case libre pour le test", caseLibre);
    // Occuper cette case avec le joueur 2 uniquement dans le premier modèle
    model1.occupyField(2, caseLibre);
    // Vérifier que les ensembles ne sont plus égaux
    resultat = (boolean) ensembleCaseNonEgausxMethod.invoke(model1, model2);
    assertTrue("Les ensembles de cases devraient être différents après modification", resultat);
  }

  @Test
  public void testEquals() {
    // Création de deux modèles identiques
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    ModelImpl model1 = new ModelImpl(2, players);
    ModelImpl model2 = new ModelImpl(2, players);
    // Test 1: Vérifier que model1.equals(model2) retourne true pour deux modèles identiques
    assertTrue("Deux modèles identiques devraient être considérés comme égaux",
        model1.equals(model2));
    assertTrue("La relation d'égalité devrait être symétrique", model2.equals(model1));
    // Test 2: Vérifier que model.equals(model) retourne true (réflexivité)
    assertTrue("Un modèle devrait être égal à lui-même", model1.equals(model1));
    // Test 3: Vérifier que model.equals(null) retourne false
    assertFalse("Un modèle ne devrait pas être égal à null", model1.equals(null));
    // Test 4: Vérifier que model.equals(objetDUnAutreType) retourne false
    assertFalse("Un modèle ne devrait pas être égal à un objet d'un autre type",
        model1.equals("Une chaîne"));
    // Test 5: Modifier le joueur actuel et vérifier que les modèles ne sont plus égaux
    model1.setCurrentPlayer(1);
    assertFalse("Les modèles ne devraient pas être égaux après modification du joueur actuel",
        model1.equals(model2));
    // Test 6: Modifier les positions des pions et vérifier que les modèles ne sont plus égaux
    model2.setCurrentPlayer(1); // Mettre le joueur actuel à égalité
    // Trouver une case libre et l'occuper dans un seul modèle
    Field caseLibre = null;
    for (Field field : ((BoardImpl) model1.getBoard()).getAllFields()) {
      if (model1.isClear(field)) {
        caseLibre = field;
        break;
      }
    }
    assertNotNull("Impossible de trouver une case libre pour le test", caseLibre);
    model1.occupyField(0, caseLibre);
    assertFalse("Les modèles ne devraient pas être égaux après modification des pions",
        model1.equals(model2));
  }

  @Test
  public void testBasicAttributesEqual() throws Exception {
    // Création de deux modèles identiques
    String[] players = {"Joueur1", "Joueur2", "Joueur3"};
    ModelImpl model1 = new ModelImpl(2, players);
    ModelImpl model2 = new ModelImpl(2, players);
    // Accès à la méthode privée basicAttributesEqual par réflexion
    Method basicAttributesEqualMethod = ModelImpl.class.getDeclaredMethod(
        "basicAttributesEqual",
        ModelImpl.class
    );
    basicAttributesEqualMethod.setAccessible(true);
    // Test 1: Vérifier que les attributs de base sont égaux pour deux modèles identiques
    boolean resultat = (boolean) basicAttributesEqualMethod.invoke(model1, model2);
    assertTrue("Les attributs de base devraient être égaux pour deux modèles identiques", resultat);
    // Test 2: Modifier le joueur actuel et vérifier que les attributs ne sont plus égaux
    model1.setCurrentPlayer(1);
    resultat = (boolean) basicAttributesEqualMethod.invoke(model1, model2);
    assertFalse(
        "Les attributs de base ne devraient pas être égaux après changement du joueur actuel",
        resultat);
    // Test 3: Mettre le joueur actuel à égalité et vérifier que les attributs sont à nouveau égaux
    model2.setCurrentPlayer(1);
    resultat = (boolean) basicAttributesEqualMethod.invoke(model1, model2);
    assertTrue("Les attributs de base devraient être égaux après synchronisation du joueur actuel",
        resultat);
    // On ne peut pas facilement tester la modification du plateau ou de la liste des joueurs,
    // car ces attributs sont déclarés comme final dans la classe ModelImpl
  }
}