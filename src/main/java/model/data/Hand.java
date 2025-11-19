package model.data;

import java.util.List;

public class Hand {
    private final List<Tile> tiles;

    public Hand(List<Tile> tiles) {
        this.tiles = tiles;
    }

    public void add(Tile tile) {
        tiles.add(tile);
    }

    public void remove(int index) {
        tiles.remove(index);
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public void sort() {
        tiles.sort((t1, t2) -> {
            if (!t1.getType().equals(t2.getType())) {
                return t1.getType().compareTo(t2.getType());
            }
            return Integer.compare(t1.getNumber(), t2.getNumber());
        });
    }
}
