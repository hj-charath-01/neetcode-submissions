class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        if (m == 1 && n == 1) return 1;

        int[][] dp = new int[m][n];
        
        for (int c = n - 2; c >= 0; c--) {
            if (obstacleGrid[m - 1][c] == 1) {
                break;
            }
            dp[m - 1][c] = 1;
        }

        for (int r = m - 2; r >= 0; r--) {
            if (obstacleGrid[r][n - 1] == 1) {
                break;
            }
            dp[r][n - 1] = 1;
        }

        for (int r = m - 2; r >= 0; r--) {
            for (int c = n - 2; c >= 0; c--) {
                dp[r][c] = obstacleGrid[r][c] == 0 ? dp[r + 1][c] + dp[r][c + 1] : 0;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int c = 0; c < n; c++) {
                System.out.print(dp[i][c] + " ");
            }
            System.out.println();
        }

        return dp[0][0];
    }
}