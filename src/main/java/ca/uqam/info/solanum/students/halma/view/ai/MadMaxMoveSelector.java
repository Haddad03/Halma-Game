package ca.uqam.info.solanum.students.halma.view.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.List;
import java.util.Random;

/**
 * MadMaxMoveSelector est une implémentation de l'interface MoveSelector.
 * <p>
 * Cette intelligence artificielle sélectionne un mouvement au hasard parmi
 * les mouvements disponibles.
 * </p>
 */
public class MadMaxMoveSelector implements MoveSelector {

  /** Générateur de nombres aléatoires utilisé pour sélectionner un mouvement. */
  private static final Random RANDOM = new Random();

  /**
   * Sélectionne un mouvement aléatoirement parmi les mouvements disponibles.
   *
   * @param availableMoves la liste des mouvements possibles pour le joueur courant
   * @return un mouvement choisi aléatoirement, ou {@code null} si aucun mouvement n'est disponible
   */
  @Override
  public Move selectMove(List<Move> availableMoves) {
    if (availableMoves == null || availableMoves.isEmpty()) {
      return null;
    }
    return availableMoves.get(RANDOM.nextInt(availableMoves.size()));
  }
}
