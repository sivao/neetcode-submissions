class Solution {
    public boolean canJump(int[] nums) {
        // 1, 2, 0, 1, 0
        // T  T  F  T  T

        // 1, 2, 1, 0, 1
        // F  F  F  F  F
        // greedy(nums);
        int[] mem = new int[nums.length];
        dfs(nums, 0, mem);
        return mem[nums.length-1] == 2;
    }

    private int dfs(int[] nums, int idx, int[] mem) {
        if(nums.length-1 == idx) {
            mem[idx] = 2;
            return 2;
        }
        if(mem[idx] != 0) return mem[idx];
        int end = idx+nums[idx];
        for(int i=idx+1; i<=end; ++i) {
            mem[i] = dfs(nums, i, mem);
            if(mem[i] == 2) return mem[i];
        }
        mem[idx] = 1;
        return mem[idx];
    }

    private boolean greedy(int[] nums) {
        // greedy approach - TC: O(N), SC: O(1)
        int target = nums.length-1;
        for(int i=nums.length-2; i>=0; --i) {
            if(i+nums[i] >= target) {
                target = i;
            }
        }
        return target == 0;
    }
}
