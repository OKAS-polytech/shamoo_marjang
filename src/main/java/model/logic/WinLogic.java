package model.logic;

import model.data.Hand;
import model.data.ScoreResult;
import model.data.Tile;
import model.data.TileType;
import model.data.Yaku;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinLogic {

    public boolean isWin(Hand hand) {
        List<Tile> tiles = hand.getTiles();
        if (tiles.size() != 14) {
            return false;
        }

        // Sort tiles to make combinations easier to check
        tiles.sort(Comparator.comparing(Tile::getType).thenComparing(Tile::getNumber));

        int[] counts = new int[38]; // 0-8: Man, 9-17: Pin, 18-26: Sou, 27-33: Honors
        for (Tile tile : tiles) {
            counts[getTileIndex(tile)]++;
        }

        // Check for Kokushi Musou (Thirteen Orphans) - special case
        // Not required by the current test, but good to have.
        // We will skip this for now to keep the implementation minimal.

        // Check for Chiitoitsu (Seven Pairs) - special case
        // Not required by the current test, but good to have.
        // We will skip this for now to keep the implementation minimal.


        // Check for standard win (4 melds, 1 pair)
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] >= 2) {
                // Assume 'i' is the pair
                int[] tempCounts = counts.clone();
                tempCounts[i] -= 2;
                if (canFormMelds(tempCounts)) {
                    return true;
                }
            }
        }

        return false;
    }

    public ScoreResult calculateScore(Hand hand) {
        List<Yaku> yakuList = new ArrayList<>();

        // Tsumo
        yakuList.add(Yaku.TSUMO);

        // Tanyao (All simples)
        boolean isTanyao = true;
        for (Tile tile : hand.getTiles()) {
            if (isTerminalOrHonor(tile)) {
                isTanyao = false;
                break;
            }
        }
        if (isTanyao) {
            yakuList.add(Yaku.TANYAO);
        }

        int score = yakuList.stream().mapToInt(Yaku::getScore).sum();
        return new ScoreResult(yakuList, score);
    }

    private boolean isTerminalOrHonor(Tile tile) {
        if (tile.getType() == TileType.JIHAI) {
            return true;
        }
        return tile.getNumber() == 1 || tile.getNumber() == 9;
    }

    private boolean canFormMelds(int[] counts) {
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                // Try to form a triplet
                if (counts[i] >= 3) {
                    counts[i] -= 3;
                    if (canFormMelds(counts)) {
                        counts[i] += 3; // backtrack
                        return true;
                    }
                    counts[i] += 3; // backtrack
                }
                // Try to form a sequence
                if (i < 27 && (i % 9) < 7 && counts[i + 1] > 0 && counts[i + 2] > 0) {
                    counts[i]--;
                    counts[i + 1]--;
                    counts[i + 2]--;
                    if (canFormMelds(counts)) {
                        counts[i]++; // backtrack
                        counts[i + 1]++; // backtrack
                        counts[i + 2]++; // backtrack
                        return true;
                    }
                    counts[i]++; // backtrack
                    counts[i + 1]++; // backtrack
                    counts[i + 2]++; // backtrack
                }
                // If we are here, no meld can be formed with this tile, so this path is invalid
                return false;
            }
        }
        // If we get through the loop, all tiles have been formed into melds
        return true;
    }

    private int getTileIndex(Tile tile) {
        switch (tile.getType()) {
            case MANZU:
                return tile.getNumber() - 1;
            case PINZU:
                return tile.getNumber() - 1 + 9;
            case SOUZU:
                return tile.getNumber() - 1 + 18;
            case JIHAI:
                return tile.getNumber() - 1 + 27;
            default:
                return -1;
        }
    }
}
