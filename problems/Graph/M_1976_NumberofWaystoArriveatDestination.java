class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<long[]>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<roads.length;i++){
            adj.get(roads[i][0]).add(new long[]{roads[i][1],roads[i][2]});
            adj.get(roads[i][1]).add(new long[]{roads[i][0],roads[i][2]});
        }
        long[] dis = new long[n];
        int[] ways = new int[n];
        for(int i=0;i<n;i++) {
            dis[i] = Long.MAX_VALUE;
            adj.add(new ArrayList<>());
        }
        dis[0] = 0;
        ways[0]=1;
        PriorityQueue<long[]> q = new PriorityQueue<>((a,b)-> Long.compare(a[0],b[0]));
        q.add(new long[]{0,0});
        int mod = 1000000007;
        while(!q.isEmpty()){
            long[] curr = q.poll();
            long dist = curr[0];
            int node = (int) curr[1];
            if(dist>dis[node]) continue;
            for(int i=0;i<adj.get(node).size();i++){
                int nei = (int) adj.get(node).get(i)[0];
                long w = adj.get(node).get(i)[1];
                if(dist + w < dis[nei]){
                    dis[nei] = dist + w ;
                    q.offer(new long[] { dis[nei], nei});
                    ways[nei] = ways[node];
                }
                else if( dist+ w == dis[nei]){
                    ways[nei ]= (ways[nei] + ways[node]) % mod;
                }
            }
        }
        return ways[n-1]%mod;
    }
}