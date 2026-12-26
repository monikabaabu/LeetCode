
class DisjointSet {
    int[] parent, size;

    DisjointSet(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int findUPar(int node) {
        if (parent[node] == node)
            return node;

        return parent[node] = findUPar(parent[node]);
    }

    void unionBySize(int u, int v) {
        int pu = findUPar(u);
        int pv = findUPar(v);

        if (pu == pv) return;

        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}

class Solution {
    public List<List<String>> accountsMerge(
            List<List<String>> accounts) {

        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                if (!map.containsKey(email)) {
                    map.put(email, i);
                } else {
                    ds.unionBySize(i, map.get(email));
                }
            }
        }


        List<List<String>> merged = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            merged.add(new ArrayList<>());
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            String email = entry.getKey();
            int node = ds.findUPar(entry.getValue());

            merged.get(node).add(email);
        }

        // Step 3: Sort emails and build answer
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (merged.get(i).isEmpty()) continue;

            Collections.sort(merged.get(i));

            List<String> temp = new ArrayList<>();

            temp.add(accounts.get(i).get(0));
            temp.addAll(merged.get(i));

            ans.add(temp);
        }

        return ans;
    }
}
