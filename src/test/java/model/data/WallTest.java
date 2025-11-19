package model.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class WallTest {
    private Wall wall;

    @BeforeEach
    void setUp() {
        wall = new Wall();
    }

    @Test
    void testWallCreation() {
        assertEquals(136, wall.getTiles().size());
    }

    @Test
    void testShuffle() {
        List<Tile> originalOrder = List.copyOf(wall.getTiles());
        wall.shuffle();
        List<Tile> shuffledOrder = wall.getTiles();
        assertNotEquals(originalOrder, shuffledOrder);
    }

    @Test
    void testDraw() {
        int initialSize = wall.getTiles().size();
        wall.draw();
        assertEquals(initialSize - 1, wall.getTiles().size());
    }
}
