class Solution {
    private int longestPath;
    private int ROWS, COLS;
    private int[][] dp;

    public int longestIncreasingPath(int[][] matrix) {
        longestPath = 1;
        ROWS = matrix.length;
        COLS = matrix[0].length;

        dp = new int[ROWS][COLS];
        for (int i = 0; i < ROWS; i++) {
            Arrays.fill(dp[i], -1);
        }

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                longestPath = Math.max(longestPath, findPath(row, col, matrix));
            }
        }

        return longestPath;
    }

    private int findPath(int row, int col, int[][] matrix) {
        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        int path = 1;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] dir : dirs) {
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];
            int currPath = 0;

            if (!outOfBounds(nextRow, nextCol) && matrix[nextRow][nextCol] > matrix[row][col]) {
                currPath = 1 + findPath(nextRow, nextCol, matrix);
            }
            path = Math.max(path, currPath);
        }

        return dp[row][col] = path;
    }

    private boolean outOfBounds(int row, int col) {
        return row < 0 || row >= ROWS || col < 0 || col >= COLS ;
    }
}
