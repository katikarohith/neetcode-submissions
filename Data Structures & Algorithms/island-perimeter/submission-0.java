class Solution {
    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    return dfs(grid, i, j);
                }
            }
        }

        return 0;
    }

    public int dfs(int[][] grid, int i, int j) {

        // Out of bounds or water
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length
                || grid[i][j] == 0) {
            return 1;
        }

        // Already visited
        if (grid[i][j] == 2) {
            return 0;
        }

        // Mark visited
        grid[i][j] = 2;

        int perimeter = 0;

        perimeter += dfs(grid, i - 1, j); // Top
        perimeter += dfs(grid, i + 1, j); // Bottom
        perimeter += dfs(grid, i, j - 1); // Left
        perimeter += dfs(grid, i, j + 1); // Right

        return perimeter;
    }
}