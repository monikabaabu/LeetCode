class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new  ArrayList<>();
        int[] dis = new int[n];
        for(int i=0; i<n;i++){
            adj.add(new ArrayList<>());
            dis[i] = Integer.MAX_VALUE;
        }
        dis[src] =0;
        for(int i=0; i<flights.length;i++){
            adj.get(flights[i][0]).add(new int[]{flights[i][1],flights[i][2]});
        }
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,src,0});
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int stop = curr[0];
            int node = curr[1];
            int cost = curr[2];
            if(stop > k) continue;
            for(int i=0;i<adj.get(node).size();i++){
                int nei = adj.get(node).get(i)[0];
                int w = adj.get(node).get(i)[1];
                if(cost + w < dis[nei]){
                    dis[nei] = cost + w;
                    q.offer(new int[]{stop+1, nei, dis[nei]});
                }
            }
        }
        if(dis[dst] == Integer.MAX_VALUE) return -1;
        return dis[dst];
    }
}