class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0) q.add(new int[]{i,j,0});
            }
        }
        int[][] dir = {{0,1},{1,0},{-1,0},{0,-1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int d = curr[2];
            for(int i =0;i<4;i++){
                int nr = r + dir[i][0];
                int nc = c + dir[i][1];
                if(nr>=0 && nc >=0 && nr < n && nc < m && grid[nr][nc] == 2147483647 && !vis[nr][nc]){
                    vis[nr][nc] = true;
                    grid[nr][nc] = d + 1;
                    q.add(new int[] { nr,nc, d+1});
                }
            }
        }
    }
}
