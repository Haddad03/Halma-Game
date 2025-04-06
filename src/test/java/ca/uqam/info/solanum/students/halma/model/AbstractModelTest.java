package ca.uqam.info.solanum.inf2050.f24halma.model;

import java.util.Arrays;
import java.util.Set;
import junit.framework.Assert;
import org.junit.Test;

public abstract class AbstractModelTest {
  public AbstractModelTest() {
  }

  public abstract Model getModel(int var1);

  public Model getModelForMinimalImplementingShape() {
    return this.getModel(1);
  }

  public Model getModelForDefaultImplementingShape() {
    return this.getModel(2);
  }

  @Test
  public void testPlayersUnmodifiable() {
    ModelReadOnly model = this.getModelForDefaultImplementingShape();
    String[] playerNames = model.getPlayerNames();
    playerNames[0] = "-";
    String[] unmodifiedPlayerNames = model.getPlayerNames();
    Assert.assertFalse(Arrays.equals(playerNames, unmodifiedPlayerNames));
  }

  @Test
  public void testModelEquals() {
    ModelReadOnly model1 = this.getModelForDefaultImplementingShape();
    ModelReadOnly model2 = this.getModelForDefaultImplementingShape();
    Assert.assertEquals("Model objects should be equal", model1, model2);
  }

  @Test
  public void testModelsNotEqual() {
    ModelReadOnly model1 = this.getModelForDefaultImplementingShape();
    Model model2 = this.getModelForDefaultImplementingShape();
    model2.setCurrentPlayer(1);
    boolean modelsEqual = model1.equals(model2);
    Assert.assertFalse("Model objects should not be equal", modelsEqual);
    model2 = this.getModelForDefaultImplementingShape();
    Field someFieldCurrentlyInUse = (Field)model2.getPlayerFields(0).iterator().next();
    model2.clearField(someFieldCurrentlyInUse);
    modelsEqual = model1.equals(model2);
    Assert.assertFalse("Model objects should not be equal", modelsEqual);
  }

  @Test(
      expected = UnsupportedOperationException.class
  )
  public void testModelPlayerFieldsUnmodifiable() {
    ModelReadOnly model = this.getModelForDefaultImplementingShape();
    Set<Field> playerFields = model.getPlayerFields(0);
    playerFields.add(new Field(99, 99));
  }

  @Test(
      expected = UnsupportedOperationException.class
  )
  public void testBoardFieldsImmutable() {
    Board board = this.getModelForDefaultImplementingShape().getBoard();
    board.getAllFields().add(new Field(-1, -1));
  }

  @Test(
      expected = UnsupportedOperationException.class
  )
  public void testHomeZonesUnmodifiable() {
    Board board = this.getModel(2).getBoard();
    board.getAllHomeFields().add(new Field(-1, -1));
  }

  @Test
  public void testClearField() {
    Model model = this.getModel(1);
    Field initialFieldPlayer0 = (Field)model.getPlayerFields(0).iterator().next();
    model.clearField(initialFieldPlayer0);
    Assert.assertTrue("Field should be clear after removing figure, but model says it is not.", model.isClear(initialFieldPlayer0));
    Assert.assertFalse("Field should be clear after removing figure, but model says it still has a figure of player 0 on it.", model.getPlayerFields(0).contains(initialFieldPlayer0));
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testClearFieldInconsistent() {
    Model model = this.getModel(1);
    Field initialFieldPlayer0 = (Field)model.getPlayerFields(0).iterator().next();
    model.clearField(initialFieldPlayer0);
    model.clearField(initialFieldPlayer0);
  }

  @Test
  public void testOccupyField() {
    Model model = this.getModel(1);
    Field fieldToOccupy = new Field(1, 0);
    Assert.assertTrue(model.isClear(fieldToOccupy));
    model.occupyField(0, fieldToOccupy);
    Assert.assertFalse("Field should be occupied after placing figure, but model says it is not.", model.isClear(fieldToOccupy));
    Assert.assertTrue("Field should be occupied after placing figure, but model says it has no figure on it.", model.getPlayerFields(0).contains(fieldToOccupy));
  }

  @Test
  public void testModifyCurrentPlayer() {
    Model model = this.getModel(1);
    model.setCurrentPlayer(1);
    Assert.assertTrue("Currently player was set to 1, but the model does not return player 1 as current player", model.getCurrentPlayer() == 1);
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testModifyOutOfBoundsPlayer() {
    Model model = this.getModel(1);
    model.setCurrentPlayer(100);
  }

  @Test(
      expected = FieldException.class
  )
  public void testIllegalFieldClearAndOccupy() {
    Model model = this.getModel(1);
    Field illegalField = new Field(100, 100);
    model.occupyField(1, illegalField);
    model.clearField(illegalField);
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testOccupyFieldInconsistent() {
    Model model = this.getModel(1);
    Field vacantField = new Field(1, 0);
    model.occupyField(0, vacantField);
    model.occupyField(0, vacantField);
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testModifyNegativePlayer() {
    Model model = this.getModel(1);
    model.setCurrentPlayer(-1);
  }
}

