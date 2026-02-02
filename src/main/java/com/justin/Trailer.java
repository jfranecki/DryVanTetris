package com.justin;

public class Trailer {

    // Grid: [Row/Y][Column/X]
    private final boolean[][] grid;
    private int maxHeight;

    public Trailer() {
        this.grid = new boolean[53][10];
        maxHeight = 0;
    }

    public int getMaxHeight() {
        return maxHeight;
    }

    public void dropShape(char shapeChar, int inputX) {
        // Get the shape data
        Shape shape = Shape.valueOf(String.valueOf(shapeChar));
        int offsets[][] = shape.getOffsets();

        // Initialize the shape to drop from the top of the trailer
        int currentY = 52;

        // Move shape down one row at a time until collision occurs
        while ( canPlace(offsets, inputX, currentY - 1) ) {
            currentY--;
        }

        placeShape(offsets, inputX, currentY);
    }

    private void placeShape(int[][] offsets, int inputX, int currentY) {
        // Set grid coordinates to true for indicating occupied space
        for(int[] offset : offsets) {
            int x = inputX + offset[0];
            int y = currentY + offset[1];

            grid[y][x] = true;

            if(y > maxHeight) {
                maxHeight = y;
            }
        }
    }

    private boolean canPlace(int[][] offsets, int anchorX, int anchorY) {
        // Check every block within shape to verify it can be placed
        for(int[] offset : offsets) {
            int x = anchorX + offset[0];
            int y = anchorY + offset[1];

            // Block cannot go through the floor
            if (y < 0) {
                return false;
            }

            // Block floating above grid, waiting to be placed
            if (y > 52) {
                continue;
            }

            // Collision with another shape
            if(grid[y][x]) {
                return false;
            }
        }

        // Every block within shape can be placed
        return true;
    }
}
