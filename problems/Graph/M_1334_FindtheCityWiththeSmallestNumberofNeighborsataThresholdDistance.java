class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist = new int[n][n];

        //  Arrays.fill(dist,Integer.MAX_VALUE);
        for(int i=0;i<edges.length;i++){
            dist[edges[i][0]][edges[i][1]] = edges[i][2];
            dist[edges[i][1]][edges[i][0]] = edges[i][2];
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dist[i][j] == 0 && i != j)   dist[i][j] = 100000000;
                if(i == j) dist[i][j] = 0;
            }
        }
        for(int k=0;k<n;k++){
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    dist[i][j] = Math.min(dist[i][j],
                            dist[i][k] + dist[k][j]);
                }
            }
        }
        int max = Integer.MAX_VALUE;
        int ans = -1;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=0;j<n;j++){
                if(i!=j && dist[i][j]<=distanceThreshold) sum++;

            }
            if(sum<=max){
                max = sum;
                ans = i;
            }
        }
        return ans;
    }
}