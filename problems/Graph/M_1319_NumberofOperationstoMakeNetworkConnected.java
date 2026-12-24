class Solution {
    List<Integer> par = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1) return -1;
        int c=0;

        for(int i=0;i<n;i++){
            par.add(i);
            size.add(1);
        }
        for(int i=0;i<connections.length;i++){
            int ulp_u = findUpar(connections[i][0]);
            int ulp_v = findUpar(connections[i][1]);
            if(ulp_u != ulp_v){

                union(connections[i][0],connections[i][1]);

            }

        }
        for(int i=0;i<n;i++){
            if(par.get(i)==i) c++;
        }

        return c-1;
    }
    private  int findUpar(int i){
        if(par.get(i) == i) return i;
        int ulp = findUpar(par.get(i));
        par.set(i,ulp);
        return ulp;
    }
    private  void union(int u,int v){
        int ulp_u = findUpar(u);
        int ulp_v = findUpar(v);
        if(ulp_u == ulp_v) return;
        else if(size.get(ulp_u)<size.get(ulp_v)){
            par.set(ulp_u,ulp_v);
            size.set(ulp_v, size.get(ulp_v)+ size.get(ulp_u));
        }
        else{
            par.set(ulp_v,ulp_u);
            size.set(ulp_u, size.get(ulp_v)+ size.get(ulp_u));
        }
    }
}