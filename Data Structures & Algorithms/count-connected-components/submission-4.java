class Solution {

    
    public int countComponents(int n, int[][] edges) {
        // what is the range of n?
        // what is the range of edges?
        // test cases:
        // n=5, edges=[[0,1],[1,2],[3,4]]
        // n=1, edges=[[0,0]]
        // n=4, edges=[] return 4.
        // solution approaches:
        // 1) dfs, tc: O(V+E), SC: O(V)
        // 2) disjoint set union, tc: O(V+E.alpha(V)), SC: O(V)
        if(n <= 0) return 0;
        if(edges == null || edges.length == 0) return n;
        
        DSU dsu = new DSU(n);

        int connected = n;
        for(int[] edge: edges) {
            if(dsu.union(edge[0], edge[1])) {
                --connected;
            }
        }

        return connected;
    }

    
}

class DSU {
    private int[] parent;
    private int[] rank;
    DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for(int i=0; i<n;++i) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    private int find(int x) {
        if(x == parent[x]) return x;
        return parent[x] = find(parent[x]);
    }

    private boolean union(int x, int y) {
        int parentX = find(x);
        int parentY = find(y);
        if(parentX == parentY) return false;
        if(rank[parentX] >= rank[parentY]) {
            parent[parentY] = parentX;
            rank[parentX]+=rank[parentY];
        } else {
            parent[parentX] = parentY;
            rank[parentY]+=rank[parentX];
        }
        return true;
    }
}
