package ca.uqam.info.solanum.students.halma.view.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;

import java.util.Collections;
import java.util.List;

public class KeksliMoveSelector implements MoveSelector {

    @Override
    public Move selectMove(List<Move> moves) {
        Collections.sort(moves); // Trie les mouvements
        return moves.get(0);     // Retourne le premier
    }
}
