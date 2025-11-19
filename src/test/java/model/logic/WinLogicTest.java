package model.logic;

import model.data.Hand;
import model.data.ScoreResult;
import model.data.Tile;
import model.data.TileType;
import model.data.Yaku;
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
                new Tile(TileType.MANZU, 1), new Tile(TileType.MANZU, 2), new Tile(TileType.MANZU, 3),
                new Tile(TileType.PINZU, 2), new Tile(TileType.PINZU, 3), new Tile(TileType.PINZU, 4),
                new Tile(TileType.SOUZU, 5), new Tile(TileType.SOUZU, 6), new Tile(TileType.SOUZU, 7),
                new Tile(TileType.JIHAI, 1), new Tile(TileType.JIHAI, 1), new Tile(TileType.JIHAI, 1),
                new Tile(TileType.JIHAI, 6), new Tile(TileType.JIHAI, 6)
        ));
        Hand winningHand = new Hand(winningTiles);
        assertTrue(winLogic.isWin(winningHand));
    }

    @Test
    void testIsWin_NotWinning() {
        // Not a winning hand
        List<Tile> losingTiles = new ArrayList<>(List.of(
                new Tile(TileType.MANZU, 1), new Tile(TileType.MANZU, 2), new Tile(TileType.MANZU, 4),
                new Tile(TileType.PINZU, 2), new Tile(TileType.PINZU, 3), new Tile(TileType.PINZU, 5),
                new Tile(TileType.SOUZU, 5), new Tile(TileType.SOUZU, 6), new Tile(TileType.SOUZU, 8),
                new Tile(TileType.JIHAI, 1), new Tile(TileType.JIHAI, 2), new Tile(TileType.JIHAI, 3),
                new Tile(TileType.JIHAI, 6)
        ));
        Hand losingHand = new Hand(losingTiles);
        assertFalse(winLogic.isWin(losingHand));
    }

    @Test
    void testCalculateScore_TsumoOnly() {
        List<Tile> winningTiles = new ArrayList<>(List.of(
                new Tile(TileType.MANZU, 1), new Tile(TileType.MANZU, 2), new Tile(TileType.MANZU, 3),
                new Tile(TileType.PINZU, 1), new Tile(TileType.PINZU, 2), new Tile(TileType.PINZU, 3),
                new Tile(TileType.SOUZU, 1), new Tile(TileType.SOUZU, 2), new Tile(TileType.SOUZU, 3),
                new Tile(TileType.JIHAI, 1), new Tile(TileType.JIHAI, 1), new Tile(TileType.JIHAI, 1),
                new Tile(TileType.JIHAI, 2), new Tile(TileType.JIHAI, 2)
        ));
        Hand winningHand = new Hand(winningTiles);
        ScoreResult result = winLogic.calculateScore(winningHand);
        assertEquals(1000, result.getScore());
        assertTrue(result.getYakuList().contains(Yaku.TSUMO));
        assertFalse(result.getYakuList().contains(Yaku.TANYAO));
    }

    @Test
    void testCalculateScore_TsumoAndTanyao() {
        List<Tile> winningTiles = new ArrayList<>(List.of(
                new Tile(TileType.MANZU, 2), new Tile(TileType.MANZU, 3), new Tile(TileType.MANZU, 4),
                new Tile(TileType.PINZU, 2), new Tile(TileType.PINZU, 3), new Tile(TileType.PINZU, 4),
                new Tile(TileType.SOUZU, 5), new Tile(TileType.SOUZU, 6), new Tile(TileType.SOUZU, 7),
                new Tile(TileType.MANZU, 8), new Tile(TileType.MANZU, 8), new Tile(TileType.MANZU, 8),
                new Tile(TileType.PINZU, 5), new Tile(TileType.PINZU, 5)
        ));
        Hand winningHand = new Hand(winningTiles);
        ScoreResult result = winLogic.calculateScore(winningHand);
        assertEquals(2000, result.getScore());
        assertTrue(result.getYakuList().contains(Yaku.TSUMO));
        assertTrue(result.getYakuList().contains(Yaku.TANYAO));
    }
}
