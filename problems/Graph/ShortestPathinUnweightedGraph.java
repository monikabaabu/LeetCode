class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        Queue<int[]> q = new LinkedList<>();
        int[] dist = new int[adj.size()];
        Arrays.fill(dist,Integer.MAX_VALUE);
        q.offer(new int[]{src,0});
        dist[src] =0;
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int node = curr[0];
            int dis = curr[1];
            for(int n : adj.get(node)){
                if(dist[n] > dis+1){
                    dist[n] = Math.min(dist[n], dis+1);
                    q.offer(new int[] {n,dis+1});
                }
            }
        }
        for(int i=0;i<dist.length;i++){
            if(dist[i] == Integer.MAX_VALUE) dist[i]=-1;
        }
        return dist[dest];
    }
}