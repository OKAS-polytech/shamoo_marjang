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
        TileType[] types = {TileType.MANZU, TileType.PINZU, TileType.SOUZU};
        for (TileType type : types) {
            for (int i = 1; i <= 9; i++) {
                for (int j = 0; j < 4; j++) {
                    tiles.add(new Tile(type, i));
                }
            }
        }
        for (int i = 1; i <= 7; i++) { // For simplicity, we assign numbers 1-7 to honor tiles
            for (int j = 0; j < 4; j++) {
                tiles.add(new Tile(TileType.JIHAI, i));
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
