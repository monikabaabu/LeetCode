class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int max =0;
        int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};
        for(int i=0;i<n;i++ ){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                    vis[i][j] = true;
                    int a =0;
                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i,j});
                    while(!q.isEmpty()){
                        a++;
                        int[] curr = q.poll();
                        int r = curr[0];
                        int c = curr[1];
                        for(int d=0;d<4;d++){
                            int nr = r + dir[d][0];
                            int nc = c + dir[d][1];
                            if(nr>=0 && nc >=0 && nr < n && nc < m && grid[nr][nc] == 1 && !vis[nr][nc]){

                                q.add(new int[]{nr,nc});
                                vis[nr][nc] = true;
                            }
                        }
                    }
                    max = Math.max(a,max);
                }
            }
        }
        return max;
    }
}
