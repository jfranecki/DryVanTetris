package com.justin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrailerTest {

    private Trailer trailer;

    @BeforeEach
    void setUp() {
        trailer = new Trailer();
    }

    @Test
    void testSingleShapeOnFloor() {
        // Drop a single 'O' shape at column 0.
        // Highest occupied index should be 1.
        trailer.dropShape('O', 0);
        assertEquals(1, trailer.getMaxHeight(), "Max height should be 1 (top of the O block)");
    }

    @Test
    void testStackingShapes() {
        // Drop a single 'O' shape at column 0.
        trailer.dropShape('O', 0);

        // Drop another O directly on top
        trailer.dropShape('O', 0);

        assertEquals(3, trailer.getMaxHeight(), "Max height should be 3 after stacking two O shapes");
    }

    @Test
    void testTheGapLogic() {
        // 7S (S shape at col 7) -> Lands on floor.
        trailer.dropShape('S', 7);
        int heightAfterS = trailer.getMaxHeight();

        // 7I (Vertical I at col 7) -> Lands on top of S.
        trailer.dropShape('I', 7);
        int heightAfterI = trailer.getMaxHeight();

        assertTrue(heightAfterI > heightAfterS, "I shape should stack on top of S");

        // 5Z (Z shape at col 5)
        // The Z should hit the tower at Col 7 and "hang" in the air over 5 & 6.
        trailer.dropShape('Z', 5);

        // The Z adds 2 units of height to the tower.
        assertTrue(trailer.getMaxHeight() > heightAfterI, "Z shape should land on the tower, not the floor");
    }

    @Test
    void testSeparateColumnsDoNotInterfere() {
        // Drop I at col 0 (Height 3)
        trailer.dropShape('I', 0);

        // Drop I at col 5 (Height 3)
        // This should fall all the way to the floor, NOT get stuck on the first I.
        trailer.dropShape('I', 5);

        // Max height should still be 3 (both towers are equal height)
        assertEquals(3, trailer.getMaxHeight());
    }

    @Test
    void testMaxHeightUpdatesCorrectly() {
        // Drop I at col 0 (Height 3)
        trailer.dropShape('I', 0);
        assertEquals(3, trailer.getMaxHeight());

        // Drop O at col 8 (Height 2) -> Max should STILL be 3
        // Dropping a lower piece should not lower the max height.
        trailer.dropShape('O', 8);
        assertEquals(3, trailer.getMaxHeight());
    }
}
