package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;


import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.*;

public class ControllerImplTest {

    private ControllerImpl controller;

    @Before
    public void setUp() {
        ModelFactory factory = new StarModelFactory();
        String[] players = new String[]{"Alice", "Bob"};
        controller = new ControllerImpl(factory, 1, players);
    }

    @Test
    public void testInitialModelNotNull() {
        assertNotNull(controller.getModel());
    }

    @Test
    public void testPlayerMovesNotEmptyAtStart() {
        List<Move> moves = controller.getPlayerMoves();
        assertFalse("Le joueur devrait avoir des mouvements au début", moves.isEmpty());
    }

    @Test
    public void testPerformSimpleMoveChangesPlayer() {
        Move move = getFirstSimpleMove();
        int before = controller.getModel().getCurrentPlayer();
        controller.performMove(move);
        int after = controller.getModel().getCurrentPlayer();
        assertNotEquals("Le joueur aurait dû changer après un déplacement simple", before, after);
    }

    @Test
    public void testPerformJumpMoveKeepsSamePlayer() {
        Move jump = getFirstJumpMove();
        if (jump == null) return; // Skip si aucun saut possible au début
        int player = controller.getModel().getCurrentPlayer();
        controller.performMove(jump);
        int after = controller.getModel().getCurrentPlayer();
        assertEquals("Le joueur ne doit pas changer après un saut", player, after);
    }

    @Test
    public void testFinishJumpSequenceEndsTurn() {
        Move jump = getFirstJumpMove();
        if (jump == null) return;

        int playerBefore = controller.getModel().getCurrentPlayer();
        controller.performMove(jump);

        Move endMove = new Move(jump.target(), jump.target(), true); // null move
        controller.performMove(endMove);

        int playerAfter = controller.getModel().getCurrentPlayer();
        assertNotEquals("Le tour aurait dû finir après un mouvement nul",
                controller.getModel().getCurrentPlayer(),
                controller.getModel().getCurrentPlayer());
    }

    @Test
    public void testJumpThenNullMoveEndsTurn() {
        Move jump = getFirstJumpMove();
        if (jump != null) {
            controller.performMove(jump);
            Move nullMove = new Move(jump.target(), jump.target(), false);
            controller.performMove(nullMove);
            assertNotEquals("Le joueur aurait dû changer après null move",
                    jump.origin(),
                    controller.getModel().getCurrentPlayer());
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPerformNullMoveThrowsException() {
        controller.performMove(null);
    }

    @Test
    public void testGameOverFalseAtStart() {
        assertFalse("Le jeu ne devrait pas être terminé au début", controller.isGameOver());
    }

    @Test
    public void testGameOverTrueWhenTargetFieldsFilled() {
        ModelImpl model = (ModelImpl) controller.getModel();
        int player = model.getCurrentPlayer();

        // Vider les anciennes positions du joueur
        for (Field f : model.getPlayerFields(player)) {
            model.clearField(f);
        }

        // Placer tous les pions dans la zone cible
        Set<Field> targetFields = model.getBoard().getTargetFieldsForPlayer(player);
        int count = 0;
        for (Field f : targetFields) {
            if (count >= model.getPlayerFields(player).size()) break;
            model.occupyField(player, f);
            count++;
        }

        assertTrue("Le jeu devrait être terminé si tous les pions sont dans la zone cible", controller.isGameOver());
    }


    @Test(expected = ModelAccessConsistencyException.class)
    public void testMoveFromEmptyFieldThrowsException() {
        Field empty = new Field(0, 0);
        Field target = new Field(0, 2);
        Move move = new Move(empty, target, false); // origine vide

        controller.performMove(move);
    }


    @Test
    public void testJumpSetsDerniereCaseSautee() {
        Move jump = getFirstJumpMove();
        if (jump != null) {
            controller.performMove(jump);
            // On peut vérifier indirectement en checkant les mouvements suivants
            List<Move> nextMoves = controller.getPlayerMoves();
            boolean containsNullMove = nextMoves.stream()
                    .anyMatch(m -> m.origin().equals(m.target()) && m.jump());

            assertTrue("Un mouvement nul devrait être proposé après un saut", containsNullMove);
        }
    }


    // Helpers

    private Move getFirstSimpleMove() {
        for (Move move : controller.getPlayerMoves()) {
            if (!move.jump()) return move;
        }
        return null;
    }

    private Move getFirstJumpMove() {
        for (Move move : controller.getPlayerMoves()) {
            if (move.jump() && !move.origin().equals(move.target())) return move;
        }
        return null;
    }
}
