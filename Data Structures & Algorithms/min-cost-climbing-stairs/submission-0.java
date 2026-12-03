class Solution {
    public int minCostClimbingStairs(int[] cost) {
        if(cost == null || cost.length == 0) return 0;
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
}
