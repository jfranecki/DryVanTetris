package com.justin;

public enum Shape {

    O(new int[][] { {0,0}, {0,1}, {1,0}, {1,1} }),
    I(new int[][] { {0,0}, {0,1}, {0,2}, {0,3} }),
    S(new int[][] { {0,0}, {1,0}, {1,1}, {2,1} }),
    Z(new int[][] { {0,1}, {1,1}, {1,0}, {2,0} }),
    L(new int[][] { {0,0}, {0,1}, {0,2}, {1,0} }),
    J(new int[][] { {0,0}, {1,0}, {1,1}, {1,2} }),
    T(new int[][] { {0,1}, {1,1}, {2,1}, {1,0} });

    private final int[][] offsets;

    Shape(int[][] offsets) {
        this.offsets = offsets;
    }

    public int[][] getOffsets() {
        return offsets;
    }

}
