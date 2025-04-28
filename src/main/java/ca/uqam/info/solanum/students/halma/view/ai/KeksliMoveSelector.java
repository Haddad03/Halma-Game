package ca.uqam.info.solanum.students.halma.view.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.Collections;
import java.util.List;

/**
 * KeksliMoveSelector est une implémentation simple de l'interface MoveSelector.
 * <p>
 * Cette intelligence artificielle trie tous les mouvements disponibles et sélectionne
 * systématiquement le premier mouvement après le tri.
 * </p>
 */
public class KeksliMoveSelector implements MoveSelector {
    /**
     * Sélectionne un mouvement parmi les mouvements disponibles.
     * Trie la liste des mouvements et retourne le premier mouvement.
     *
     * @param availableMoves la liste des mouvements possibles pour le joueur courant
     * @return le mouvement sélectionné, ou {@code null} si aucun mouvement n'est disponible
     */
  @Override
  public Move selectMove(List<Move> availableMoves) {

    if (availableMoves == null || availableMoves.isEmpty()) {
      return null;
    }

    Collections.sort(availableMoves);
    return availableMoves.get(0);
  }
}
