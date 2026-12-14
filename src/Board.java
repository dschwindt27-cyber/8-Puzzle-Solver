/**
 * One n-by-n slider-puzzle board. A Board is IMMUTABLE: once it is built,
 * its tiles never change. neighbors() and twin() build NEW boards.
 *
 * Tiles are the numbers 1 .. n*n-1, and 0 stands for the blank square.
 * Goal board (3-by-3):   1 2 3
 *                        4 5 6
 *                        7 8 0
 *
 * Fill in every method marked TODO, in the order of the handout's steps.
 * Run BoardTests after each step.
 */
public class Board {

    // Suggested fields. You may add more (for example, where the blank is).
    private int[][] tiles;   // your own private copy of the tiles
    private int n;           // the board is n-by-n
    private int hamming;     // Step B2: calculate once in the constructor, then return it
    private int manhattan;   // Step B2: calculate once in the constructor, then return it
    private int blankRow;
    private int blankCol;

    /**
     * Build a board from an n-by-n array, where tiles[row][col] is the tile at (row, col).
     */
    public Board(int[][] tiles) {
        // TODO (Step B1): save n, and COPY the tiles into your own new array.
        //                 Do not just write this.tiles = tiles: the caller could change it later.
        this.n = tiles.length;
        this.tiles = new int[n][n];

        // TODO (Step B2): while you copy, add up hamming and manhattan.
        //                 Skip the blank (0): it is not a tile.
        this.hamming = 0;
        this.manhattan = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                int tile = tiles[row][col];
                this.tiles[row][col] = tile;
                if (tile == 0) {
                    blankRow = row;
                    blankCol = col;
                } else {
                    int goalRow = (tile - 1) / n;
                    int goalCol = (tile - 1) % n;
                    if (row != goalRow || col != goalCol) {
                        this.hamming++;
                    }
                    this.manhattan += Math.abs(row - goalRow) + Math.abs(col - goalCol);
                }
            }
        }
    }

    /** n, then the n rows of tiles (0 for the blank). Example for a 3-by-3 board:
     *   3
     *    8  1  3
     *    4  0  2
     *    7  6  5
     */
    @Override
    public String toString() {
        // TODO (Step B1): build the string with a StringBuilder.
        //                 Tip: String.format("%2d ", tile) lines the numbers up.
        StringBuilder sb = new StringBuilder();
        sb.append(n).append("\n");
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                sb.append(String.format("%2d ", tiles[row][col]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /** The board size n. */
    public int dimension() {
        return n;   // TODO (Step B1)
    }

    /** Number of tiles out of place (the blank does not count). */
    public int hamming() {
        return hamming;  // TODO (Step B2): return the value you calculated in the constructor
    }

    /** Sum, over all tiles, of the rows + columns each tile is away from its goal spot. */
    public int manhattan() {
        return manhattan;  // TODO (Step B2): return the value you calculated in the constructor
    }

    /** Is this the goal board? */
    public boolean isGoal() {
        return hamming == 0;   // TODO (Step B3). Hint: which distance is 0 exactly at the goal?
    }

    /** Same size and the same tile in every position? */
    @Override
    public boolean equals(Object y) {
        // TODO (Step B3):
        //   1. if y is this same object, return true
        //   2. if y is null, or y.getClass() != this.getClass(), return false
        //   3. cast y to a Board; different n means not equal
        //   4. compare every tile
        if (y == this) {
            return true;
        }
        if (y == null || y.getClass() != this.getClass()) {
            return false;
        }
        Board that = (Board) y;
        if (this.n != that.n) {
            return false;
        }
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (this.tiles[row][col] != that.tiles[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }

    /** Every board one move away: 2, 3 or 4 boards depending on where the blank is. */
    public Iterable<Board> neighbors() {
        // TODO (Step B4):
        //   1. find the blank (or remember its position in the constructor)
        //   2. for each direction (up, down, left, right) that stays on the board:
        //        copy the tiles, swap the blank with that tile, and add new Board(copy) to a list
        //   3. return the list (a java.util.ArrayList<Board> is an Iterable<Board>)
        java.util.ArrayList<Board> result = new java.util.ArrayList<Board>();
        int[][] dirs = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };
        for (int[] d : dirs) {
            int nr = blankRow + d[0];
            int nc = blankCol + d[1];
            if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                int[][] copy = new int[n][n];
                for (int r = 0; r < n; r++) {
                    System.arraycopy(tiles[r], 0, copy[r], 0, n);
                }
                copy[blankRow][blankCol] = copy[nr][nc];
                copy[nr][nc] = 0;
                result.add(new Board(copy));
            }
        }
        return result;
    }

    /** A board made by swapping one pair of tiles (never the blank). */
    public Board twin() {
        // TODO (Step B5): copy the tiles and swap the first two tiles of row 0.
        //                 If the blank is in row 0, use row 1 instead.
        int[][] copy = new int[n][n];
        for (int r = 0; r < n; r++) {
            System.arraycopy(tiles[r], 0, copy[r], 0, n);
        }
        int row = (blankRow == 0) ? 1 : 0;
        int temp = copy[row][0];
        copy[row][0] = copy[row][1];
        copy[row][1] = temp;
        return new Board(copy);
    }

    /** Quick check: prints the example board from the assignment page. */
    public static void main(String[] args) {
        int[][] t = { {8, 1, 3}, {4, 0, 2}, {7, 6, 5} };
        Board b = new Board(t);
        System.out.println(b);
        System.out.println("dimension = " + b.dimension());   // 3
        System.out.println("hamming   = " + b.hamming());     // 5
        System.out.println("manhattan = " + b.manhattan());   // 10
        System.out.println("isGoal    = " + b.isGoal());      // false
    }
}
