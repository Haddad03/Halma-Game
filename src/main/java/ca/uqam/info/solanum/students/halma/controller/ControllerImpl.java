package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import java.util.List;

public class ControllerImpl implements Controller {

  private final ModelReadOnly model;


  public ControllerImpl(Model model) {
    this.model = model; //le fait de stocker un modelimpl dans celui ci enleve les methode de modification de
    // model
  }

  @Override
  public ModelReadOnly getModel(){
    return model;
  }


  @Override
  public List<Move> getPlayerMoves(){
    return null;
  }

  @Override
  public void performMove(Move move){

  }

  @Override
  public boolean isGameOver(){
    boolean fin = false;
    for (int i = 0; i < getModel().getPlayerNames().length && !fin; i++) {
      if (getModel().getBoard().getTargetFieldsForPlayer(i).containsAll(getModel().getPlayerFields(i))){
        fin = true;
      }
    }
    return fin;
  }

  /*  @Override
  public boolean isGameOver() {
    return IntStream.range(0, getModel().getPlayerNames().length)
        .anyMatch(i -> isPlayerGameOver(i));
  }

  private boolean isPlayerGameOver(int playerIndex) {
    return getModel().getBoard().getTargetFieldsForPlayer(playerIndex).containsAll(getModel().getPlayerFields(playerIndex));
  }*/
}
