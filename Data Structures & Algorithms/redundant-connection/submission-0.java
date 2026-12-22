class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu = new DSU(edges.length+1);
        for(int[] edge: edges) {
            if(!dsu.union(edge[0], edge[1])) return new int[]{edge[0], edge[1]};
        }
        return new int[]{-1,-1};
    }
}

class DSU {
    int[] parent;
    int[] size;
    DSU(int n) {
        parent = new int[n];
        size = new int[n];
        for(int i=0; i<n; ++i) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    private int find(int x) {
        while(x != parent[x]) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private boolean union(int x, int y) {
        int parentX = find(x);
        int parentY = find(y);
        if(parentX == parentY) return false;
        if(size[parentX] >= size[parentY]) {
            parent[parentY] = parentX;
            size[parentX] += size[parentY];
        } else {
            parent[parentX] = parentY;
            size[parentY] += size[parentX];
        }
        return true;
    }
}
