package model.logic;

import model.data.Hand;
import model.data.ScoreResult;
import model.data.Tile;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WinLogicTest {

    private final WinLogic winLogic = new WinLogic();

    @Test
    void testIsWin_StandardWin() {
        // 4面子1雀頭 (123m 234p 567s 東東東 中中)
        List<Tile> winningTiles = new ArrayList<>(List.of(
                new Tile("萬子", 1), new Tile("萬子", 2), new Tile("萬子", 3),
                new Tile("筒子", 2), new Tile("筒子", 3), new Tile("筒子", 4),
                new Tile("索子", 5), new Tile("索子", 6), new Tile("索子", 7),
                new Tile("字牌", 1), new Tile("字牌", 1), new Tile("字牌", 1),
                new Tile("字牌", 6), new Tile("字牌", 6)
        ));
        Hand winningHand = new Hand(winningTiles);
        assertTrue(winLogic.isWin(winningHand));
    }

    @Test
    void testIsWin_NotWinning() {
        // Not a winning hand
        List<Tile> losingTiles = new ArrayList<>(List.of(
                new Tile("萬子", 1), new Tile("萬子", 2), new Tile("萬子", 4),
                new Tile("筒子", 2), new Tile("筒子", 3), new Tile("筒子", 5),
                new Tile("索子", 5), new Tile("索子", 6), new Tile("索子", 8),
                new Tile("字牌", 1), new Tile("字牌", 2), new Tile("字牌", 3),
                new Tile("字牌", 6)
        ));
        Hand losingHand = new Hand(losingTiles);
        assertFalse(winLogic.isWin(losingHand));
    }

    @Test
    void testCalculateScore_TsumoOnly() {
        List<Tile> winningTiles = new ArrayList<>(List.of(
                new Tile("萬子", 1), new Tile("萬子", 2), new Tile("萬子", 3),
                new Tile("筒子", 1), new Tile("筒子", 2), new Tile("筒子", 3),
                new Tile("索子", 1), new Tile("索子", 2), new Tile("索子", 3),
                new Tile("字牌", 1), new Tile("字牌", 1), new Tile("字牌", 1),
                new Tile("字牌", 2), new Tile("字牌", 2)
        ));
        Hand winningHand = new Hand(winningTiles);
        ScoreResult result = winLogic.calculateScore(winningHand);
        assertEquals(1000, result.getScore());
        assertTrue(result.getYakuList().contains("門前清自摸和"));
        assertFalse(result.getYakuList().contains("断么九"));
    }

    @Test
    void testCalculateScore_TsumoAndTanyao() {
        List<Tile> winningTiles = new ArrayList<>(List.of(
                new Tile("萬子", 2), new Tile("萬子", 3), new Tile("萬子", 4),
                new Tile("筒子", 2), new Tile("筒子", 3), new Tile("筒子", 4),
                new Tile("索子", 5), new Tile("索子", 6), new Tile("索子", 7),
                new Tile("萬子", 8), new Tile("萬子", 8), new Tile("萬子", 8),
                new Tile("筒子", 5), new Tile("筒子", 5)
        ));
        Hand winningHand = new Hand(winningTiles);
        ScoreResult result = winLogic.calculateScore(winningHand);
        assertEquals(2000, result.getScore());
        assertTrue(result.getYakuList().contains("門前清自摸和"));
        assertTrue(result.getYakuList().contains("断么九"));
    }
}
