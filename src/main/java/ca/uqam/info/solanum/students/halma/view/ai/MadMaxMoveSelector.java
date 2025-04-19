package ca.uqam.info.solanum.students.halma.view.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;

import java.util.List;
import java.util.Random;

public class MadMaxMoveSelector implements MoveSelector {

    private static final Random RNG = new Random(42); // Déterministe pour les tests

    @Override
    public Move selectMove(List<Move> moves) {
        return moves.get(RNG.nextInt(moves.size()));
    }
}
