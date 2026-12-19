class Solution {
    private int ROWS, COLS;
    private int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int maxAreaOfIsland(int[][] grid) {
        ROWS = grid.length;
        COLS = grid[0].length;

        int maxArea = 0;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (grid[row][col] == 1) {
                    maxArea = Math.max(dfs(grid, row, col), maxArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int row, int col) {
        if (outOfBounds(row, col)) {
            return 0;
        }

        if (grid[row][col] == 0) {
            return 0;
        }

        grid[row][col] = 0;
        
        int area = 1;
        for (int[] dir : dirs) {
            area += dfs(grid, row + dir[0], col + dir[1]);
        }

        return area;
    }

    private boolean outOfBounds(int row, int col) {
        return (row < 0 || row >= ROWS || col < 0 || col >= COLS);
    }
}
