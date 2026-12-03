class Solution {
    public int rob(int[] nums) {
        // length of the nums? if it is less than 10000 then it can be solved with dfs as well.
        // test cases:
        // input: [1,2,3,4,5] output: 9
        // input: [1,2,3,40,5] output: 42
        // input: null or empty output: 0
        // solution approaches:
        // 1) dfs TC: O(2^N), SC: O(N)
        // 2) dfs with memory (top down) TC: O(N), SC: O(N)
        // 3) dynamic programming (bottom up) TC: O(N), SC: O(N)
        if(nums == null || nums.length == 0) return 0;
        // return dfs(nums, 0);
        // int[] mem = new int[nums.length];
        // Arrays.fill(mem, -1);
        // return dfsWithMemory(nums, 0, mem);
        return dynamic(nums);
    }

    private int dynamic(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] mem = new int[nums.length];
        mem[0] = nums[0];
        mem[1] = Math.max(mem[0], nums[1]);
        for(int i=2; i<nums.length; ++i) {
            mem[i] = Math.max(nums[i] + mem[i-2], mem[i-1]);
        }
        return mem[nums.length-1];
    }

    private int dfs(int[] nums, int idx) {
        if(idx >= nums.length) return 0;
        return Math.max(nums[idx] + dfs(nums, idx+2), dfs(nums, idx+1));
    }

    private int dfsWithMemory(int[] nums, int idx, int[] mem) {
        if(idx >= nums.length) return 0;
        if(mem[idx] != -1) return mem[idx];
        mem[idx] = Math.max(nums[idx] + dfsWithMemory(nums, idx+2, mem), dfsWithMemory(nums, idx+1, mem));
        return mem[idx];
    }
}
