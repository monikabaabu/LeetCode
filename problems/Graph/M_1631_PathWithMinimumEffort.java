class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b) -> a[0]-b[0]);
        int[][] dis = new int[heights.length][heights[0].length];
        for(int i=0;i<dis.length;i++){
            for(int j=0;j<dis[0].length;j++){
                dis[i][j] = Integer.MAX_VALUE;
            }
        }
        dis[0][0] = 0;
        q.offer(new int[]{0,0,0});
        int[][] dir = {{-1,0},{0,-1},{1,0},{0,1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int diff = curr[0];
            int x = curr[1];
            int y = curr[2];
            if(diff > dis[x][y]) continue;
            if(x == heights.length-1 && y == heights[0].length-1) return diff;
            for(int i=0;i<4;i++){
                int nr = x + dir[i][0];
                int nc = y + dir[i][1];
                if(nr>=0 && nr < heights.length && nc >=0 && nc < heights[0].length ){
                    int effort = Math.max(diff, Math.abs(heights[x][y]-heights[nr][nc]));
                    if(effort< dis[nr][nc]) {
                        dis[nr][nc] = effort;
                        q.offer(new int[]{effort,nr,nc});
                    }
                }
            }
        }
        return 0;
    }
}
