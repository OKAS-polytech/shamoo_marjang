package model.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import model.data.TileType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HandTest {
    private Hand hand;
    private Tile tile1;
    private Tile tile2;

    @BeforeEach
    void setUp() {
        hand = new Hand(new ArrayList<>());
        tile1 = new Tile(TileType.MANZU, 1);
        tile2 = new Tile(TileType.PINZU, 2);
        hand.add(tile1);
    }

    @Test
    void testAdd() {
        hand.add(tile2);
        assertEquals(2, hand.getTiles().size());
        assertTrue(hand.getTiles().contains(tile2));
    }

    @Test
    void testRemove() {
        hand.remove(0);
        assertEquals(0, hand.getTiles().size());
    }
}
