package model.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Wall {
    private List<Tile> tiles;

    public Wall() {
        this.tiles = new ArrayList<>();
        initialize();
    }

    private void initialize() {
        String[] types = {"萬子", "筒子", "索子"};
        for (String type : types) {
            for (int i = 1; i <= 9; i++) {
                for (int j = 0; j < 4; j++) {
                    tiles.add(new Tile(type, i));
                }
            }
        }
        String[] honors = {"東", "南", "西", "北", "白", "發", "中"};
        for (int i = 0; i < honors.length; i++) {
            for (int j = 0; j < 4; j++) {
                // For simplicity, we assign numbers 1-7 to honor tiles
                tiles.add(new Tile("字牌", i + 1));
            }
        }
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public void shuffle() {
        Collections.shuffle(tiles);
    }

    public Tile draw() {
        if (!tiles.isEmpty()) {
            return tiles.remove(0);
        }
        return null; // Or throw an exception
    }
}
