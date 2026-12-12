class Solution {
    public int countComponents(int n, int[][] edges) {
        boolean[] vis = new boolean[n];
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            list.get(edges[i][0]).add(edges[i][1]);
            list.get(edges[i][1]).add(edges[i][0]);
        }
        int c =0;
        for(int i=0;i<n;i++){
            if(!vis[i]) {
                c++;
                bfs(i,vis,list);
            }
        }
        return c;
    }
    private static void bfs(int node , boolean[] vis, List<List<Integer>> list){
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        vis[node] = true;
        while(!q.isEmpty()){
            int n = q.poll();
            for(int i=0;i<list.get(n).size();i++){
                if(!vis[list.get(n).get(i)]) {
                    vis[list.get(n).get(i)] = true;
                    q.add(list.get(n).get(i));
                }
            }
        }
    }
}
