class Solution {
    private int ROWS, COLS;

    public int longestIncreasingPath(int[][] matrix) {
        ROWS = matrix.length;
        COLS = matrix[0].length;

        int[][] indeg = new int[ROWS][COLS];
        int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> queue = new LinkedList<>();
        
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                for (int[] dir : dirs) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if (!outOfBounds(nr, nc) && matrix[nr][nc] < matrix[r][c]) {
                        indeg[r][c]++;
                    }
                }
                if (indeg[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        int LIP = 0;
        while(!queue.isEmpty()) {
            for (int i = queue.size(); i > 0; i--) {
                int[] node = queue.poll();
                int r = node[0], c = node[1];

                for (int[] dir : dirs) {
                    int nr = r + dir[0], nc = c + dir[1];
                    if (!outOfBounds(nr, nc) && matrix[nr][nc] > matrix[r][c]) {
                        if(--indeg[nr][nc] == 0) {
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
            ++LIP;
        }

        return LIP;
    }

    private boolean outOfBounds(int r, int c) {
        return r < 0 || r >= ROWS || c < 0 || c >= COLS;
    }
}
