package model.data;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TileTest {

    @Test
    void testToString_NumberTile() {
        Tile tile = new Tile(TileType.MANZU, 1);
        assertEquals("一萬", tile.toString());
    }

    @Test
    void testToString_HonorTile() {
        Tile tile = new Tile(TileType.JIHAI, 1); // 1: 東
        assertEquals("東", tile.toString());
    }
}
