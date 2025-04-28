package ca.uqam.info.solanum.students.halma.view;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.InteractiveMoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import ca.uqam.info.solanum.inf2050.f24halma.view.TextualVisualizer;
import ca.uqam.info.solanum.students.halma.controller.ControllerImpl;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import ca.uqam.info.solanum.students.halma.view.ai.KeksliMoveSelector;
import ca.uqam.info.solanum.students.halma.view.ai.MadMaxMoveSelector;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Lanceur alternatif pour le TP4 de Halma étoile.
 *
 * <p>Cette classe permet d'exécuter directement la méthode runTp04.
 */
public class OtherConsoleLauncher {
  public static void main(String[] args) {
    runTp04(args);
  }

  private static void runTp04(String[] args) {

    if (args.length < 2) {
      throw new IllegalArgumentException("Wrong number of arguments");
    }

    // Parse runtime parameters
    int baseSize = Integer.parseInt(args[0]);

    //Verification du nombre de joueurs
    if (args.length != 4 && args.length != 7) {
      throw new IllegalArgumentException("Le nombre de joueurs doit etre 3 ou 6");
    }

    String[] playerNames = Arrays.copyOfRange(args, 1, args.length);

    //Creation du profil de L'IA (madMax)
    String profilIa = "MadMax";
    if (args.length > 1 + playerNames.length) {
      profilIa = args[playerNames.length - 1]; //Dernier argument est celui de l'IA
    }

    ModelFactory modelFactory = new StarModelFactory();
    // Set move selectors (InteractiveMoveSelector for human players, AI
    // implementing MoveSelector depending on current build profile)
    MoveSelector[] moveSelectors = playerNamesToMoveSelectors(playerNames);

    // Initialize controller
    Controller controller = new ControllerImpl(modelFactory, baseSize, playerNames);

    // Initialize visualizer
    boolean useColours = true;
    TextualVisualizer visualizer = new TextualVisualizer(useColours);

    // Proceed until game end
    while (!controller.isGameOver()) {
      printAndRequestAndPerformAction(controller, visualizer, moveSelectors);
    }
    System.out.println(visualizer.stringifyModel(controller.getModel()));
    System.out.println("GAME OVER!");
  }

  private static void printAndRequestAndPerformAction(Controller controller,
                                                      TextualVisualizer visualizer,
                                                      MoveSelector[] moveSelectors) {
    visualizer.clearScreen();

    System.out.println(visualizer.stringifyModel(controller.getModel()));

    System.out.println(visualizer.getCurrentPlayerAnnouncement(controller.getModel()));
    System.out.println(visualizer.announcePossibleMoves(controller.getPlayerMoves()));

    int currentPlayer = controller.getModel().getCurrentPlayer();
    List<Move> availableMoves = controller.getPlayerMoves();

    Collections.sort(availableMoves);
    Move selectedMove = moveSelectors[currentPlayer].selectMove(availableMoves);

    System.out.println(visualizer.getChoseMoveAnnouncement(selectedMove, currentPlayer));

    if (selectedMove != null) {
      controller.performMove(selectedMove);
    } else {
      System.out.println("Aucun mouvement disponible pour le joueur " + currentPlayer);
    }

    System.out.println("\n\n");
  }


  private static MoveSelector[] playerNamesToMoveSelectors(String[] playerNames) {
    MoveSelector[] selectors = new MoveSelector[playerNames.length];
    for (int i = 0; i < playerNames.length; i++) {
      if (playerNames[i].equalsIgnoreCase("AI")) {
        selectors[i] = getAiSelector();
      } else {
        selectors[i] = new InteractiveMoveSelector();
      }
    }
    return selectors;
  }

  private static MoveSelector getAiSelector() {
    String aiType = System.getProperty("halma.ai", "madmax");
    return switch (aiType.toLowerCase()) {
      case "keksli" -> new KeksliMoveSelector();
      case "madmax" -> new MadMaxMoveSelector();
      default -> throw new IllegalArgumentException("Profil IA inconnu : " + aiType);
    };
  }
}
