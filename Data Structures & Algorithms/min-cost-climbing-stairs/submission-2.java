class Solution {
    public int minCostClimbingStairs(int[] cost) {
        
        // solution approaches:
        // 1) 
        // 2) dynamic programming with memory - TC:O(N), SC:O(N)
        int[] mem = new int[cost.length+1];
        mem[0] = 0;
        mem[1] = 0;
        return Math.min(dfsWithMem(cost, 0, mem), dfsWithMem(cost, 1, mem));
        // return Math.min(dfs(cost, 0), dfs(cost, 1));
        // return dynamic(cost);
    }

    private int dynamic(int[] cost) {
        if(cost == null || cost.length < 2) return 0;
        int[] mem = new int[cost.length+1];
        // 1, 2, 3
        // 0, 0, 1, 2,

        // 1,2,1,2,1,1,1
        // 0,0,1,2,2,3,3,4

        mem[0] = 0;
        mem[1] = 0;
        for(int i=2; i<mem.length; ++i) {
            mem[i] = Math.min(mem[i-2] + cost[i-2], mem[i-1] + cost[i-1]);
        }
        return mem[cost.length];
    }

    // bruteforce: TC:O(2^N), SC:O(N)
    private int dfs(int[] cost, int idx) {
        if(idx >= cost.length) return 0;
        return cost[idx] + Math.min(dfs(cost, idx+1) , dfs(cost, idx+2));
        // 1,2,3
        // 1+ min(2+min(3+min()),)
    }

    // dfs with memory: TC:O(N), SC:O(N)
    private int dfsWithMem(int[] cost, int idx, int[] mem) {
        if(idx >= cost.length) return 0;
        if(mem[idx] > 0) return mem[idx];
        mem[idx] = cost[idx] + Math.min(dfsWithMem(cost, idx+1, mem) , dfsWithMem(cost, idx+2, mem));
        return mem[idx];
        // 1,2,3
        // 1+ min(2+min(3+min()),)
    }
}
