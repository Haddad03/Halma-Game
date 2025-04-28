package ca.uqam.info.solanum.students.halma.view.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;

import java.util.List;
import java.util.Random;

public class MadMaxMoveSelector implements MoveSelector {

    private static final Random RANDOM = new Random();

    @Override
    public Move selectMove(List<Move> availableMoves) {
        if (availableMoves == null || availableMoves.isEmpty()) {
            return null;
        }
        return availableMoves.get(RANDOM.nextInt(availableMoves.size()));
    }
}
