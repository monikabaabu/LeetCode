class Solution {

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            dfs(i, 0, heights, pacific);
            dfs(i, m - 1, heights, atlantic);
        }

        for(int j = 0; j < m; j++) {
            dfs(0, j, heights, pacific);
            dfs(n - 1, j, heights, atlantic);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(pacific[i][j] && atlantic[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }

    void dfs(int r, int c, int[][] heights, boolean[][] vis) {

        int n = heights.length;
        int m = heights[0].length;

        vis[r][c] = true;

        int[][] dir = {
                {0,1}, {0,-1}, {1,0}, {-1,0}
        };

        for(int[] d : dir) {

            int nr = r + d[0];
            int nc = c + d[1];

            if(nr >= 0 && nc >= 0 &&
                    nr < n && nc < m &&
                    !vis[nr][nc] &&
                    heights[nr][nc] >= heights[r][c]) {

                dfs(nr, nc, heights, vis);
            }
        }
    }
}
