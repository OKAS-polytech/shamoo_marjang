package model.logic;

import model.data.Hand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GameControllerTest {

    private GameController gameController;

    @BeforeEach
    void setUp() {
        gameController = new GameController();
    }

    @Test
    void testStartGame() {
        gameController.startGame();
        Hand hand = gameController.getHand();
        assertNotNull(hand);
        assertEquals(13, hand.getTiles().size());
    }

    @Test
    void testDrawTile() {
        gameController.startGame();
        gameController.drawTile();
        assertEquals(14, gameController.getHand().getTiles().size());
    }

    @Test
    void testDiscardTile() {
        gameController.startGame();
        gameController.drawTile();
        gameController.discardTile(0);
        assertEquals(13, gameController.getHand().getTiles().size());
    }
}
