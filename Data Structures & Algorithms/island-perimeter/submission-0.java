class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    int sides = 4;
                    if (r - 1 >= 0 && grid[r - 1][c] == 1) {
                        sides--;
                    }

                    if (r + 1 < grid.length && grid[r + 1][c] == 1) {
                        sides--;
                    }

                    if (c - 1 >= 0 && grid[r][c - 1] == 1) {
                        sides--;
                    }

                    if (c + 1 < grid[0].length && grid[r][c + 1] == 1) {
                        sides--;
                    }

                    perimeter += sides;
                }
            }
        }

        return perimeter;
    }
}