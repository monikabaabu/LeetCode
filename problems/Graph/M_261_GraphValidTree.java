class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        boolean[] vis = new boolean[n];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, -1});
        vis[0] = true;
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int node = curr[0];
            int parent = curr[1];
            for(int nei : adj.get(node)) {

                if(!vis[nei]) {
                    vis[nei] = true;
                    q.add(new int[]{nei, node});
                }
                else if( nei != parent) return false;
            }
        }
        for(boolean v : vis) {
            if(!v) return false;
        }
        return true;
    }
}