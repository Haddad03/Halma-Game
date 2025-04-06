package ca.uqam.info.solanum.inf2050.f24halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import java.util.Collections;
import java.util.Set;
import org.junit.Assert;
import org.junit.Test;

/**
 * Class for generic model factory tests that can be reused for all model factory testing regardless
 * of board shape.
 *
 * @author Maximilian Schiedermeier
 */
public abstract class AbstractModelFactoryTest {
  /**
   * Helper method to obtain a ModelFactory instance without knowledge of the concrete field class
   * implementation. Implementations of this method must be tied to a specific board layout, as
   * indicated by the implementing classes name.
   *
   * @return a factory abject capable of initializing halma models.
   */
  public abstract ModelFactory getModelFactory();

  public abstract Model createModelWithMinimumPlayers(int baseSize);

  /**
   * Tests whether it is possible to create boards up to baseSize 10, for implementing board
   * shapes.
   */
  @Test
  public void testModelCreation() {

    // test creation up to board size 10
    for (int baseSize = 1; baseSize <= 10; baseSize++) {
      ModelReadOnly testModel = createModelWithMinimumPlayers(baseSize);
    }
  }

  /**
   * Helper method to test a model instance against a deserializable representation of fields.
   *
   * @param serializedExpectedFields as a String representation of all fields on the model board.
   * @param model                    as a read only representation of an initialized model
   *                                 instance.
   */
  protected void compareModelToExpectedFields(String serializedExpectedFields,
                                              ModelReadOnly model) {

    // Deserialize fields
    Set<Field> expectedFields = Field.deserializeSetOfFields(serializedExpectedFields);

    // Assert that fields are identical
    Assert.assertEquals("Fields in model do not match expected set of fields", expectedFields,
        model.getBoard().getAllFields());
  }

  /**
   * Helper method to test a model instances neighbours for a given field against a deserializable
   * representation of neighbour fields.
   *
   * @param serializedExpectedNeighbours as a String representation of the expected neighbour fields
   *                                     for the origin.
   * @param model                        as a read only representation of an initialized model
   *                                     instance.
   * @param origin                       as the field for which neighbour fields must be
   *                                     determined.
   */
  protected void compareModelNeighboursToExpectedNeighbours(String serializedExpectedNeighbours,
                                                            ModelReadOnly model, Field origin) {

    // Deserialize neighbours
    Set<Field> expectedNeighbours =
        Collections.unmodifiableSet(Field.deserializeSetOfFields(serializedExpectedNeighbours));

    // Assert that neighbours are identical
    Assert.assertEquals(
        "Neighbours of origin field returned by model do not match expected set of fields",
        expectedNeighbours, model.getBoard().getNeighbours(origin));
  }
}
