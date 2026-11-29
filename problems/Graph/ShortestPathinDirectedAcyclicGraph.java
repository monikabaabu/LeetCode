class Solution {
    static void dfs(int node, ArrayList<ArrayList<int[]>> adj,
                    boolean[] vis, Stack<Integer> st) {
        vis[node] = true;
        for (int[] edge : adj.get(node)) {
            int neighbour = edge[0];
            if (!vis[neighbour]) {
                dfs(neighbour, adj, vis, st);
            }
        }
        st.push(node);
    }
    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new int[]{v, wt});
        }
        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs(i, adj, vis, st);
            }
        }
        int[] dist = new int[V];
        Arrays.fill(dist, (int) 1e9);
        dist[0] = 0;
        while (!st.isEmpty()) {
            int node = st.pop();
            if (dist[node] != (int) 1e9) {
                for (int[] edge : adj.get(node)) {
                    int neighbour = edge[0];
                    int wt = edge[1];
                    if (dist[node] + wt < dist[neighbour]) {
                        dist[neighbour] = dist[node] + wt;
                    }
                }
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (dist[i] == (int) 1e9) {
                ans.add(-1);
            } else {
                ans.add(dist[i]);
            }
        }
        return ans;
    }
}
