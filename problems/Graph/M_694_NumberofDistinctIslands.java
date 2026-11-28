class Solution {

    int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    void dfs(int[][] grid, int r, int c,
             int baseR, int baseC,
             List<String> shape) {

        int n = grid.length;
        int m = grid[0].length;

        grid[r][c] = 0;

        shape.add((r - baseR) + "," + (c - baseC));

        for (int[] d : directions) {

            int nr = r + d[0];
            int nc = c + d[1];

            if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m &&
                    grid[nr][nc] == 1) {

                dfs(grid, nr, nc, baseR, baseC, shape);
            }
        }
    }

    int countDistinctIslands(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        Set<List<String>> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {

                    List<String> shape = new ArrayList<>();

                    dfs(grid, i, j, i, j, shape);

                    set.add(shape);
                }
            }
        }

        return set.size();
    }
}
