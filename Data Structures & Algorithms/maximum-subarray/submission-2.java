class Solution {
    public int maxSubArray(int[] nums) {
        // what is the length of the nums array?
        // does summation of the elements overflow 32vbit integer?
        // 2, -3, 4, -2, 2, 1, -1, 4
        // 2, -1, 4, 2, 4, 5, 4, 8
        // edge cases:
        // 1) input: [2,-3,4,-2,2,1,-1,4], output: 8
        // 2) input: [-5], output: -5
        // 3) input: [1], output: 1
        // 3) input: [0], output: 0
        // bruteforce: TC: O(N^2), SC: O(1)
        // dfs: ??
        // dynamic programming: TC: O(N), SC: O(N)
        // return dynamic(nums);
        return dynamicMemEfficient(nums);
    }

    private int dfs(int[] nums, int idx) {
        if(idx == nums.length-1) return nums[idx];
        return Math.max(dfs(nums, idx+1) + nums[idx], 
                nums[idx]);
    }

    private int dynamic(int[] nums) {
        if(nums == null || nums.length == 0) return 0;
        int[] mem = new int[nums.length];
        mem[0] = nums[0];
        int maxSum = nums[0];
        for(int i=1; i<nums.length; ++i) {
            mem[i] = Math.max(mem[i-1] + nums[i], nums[i]);
            maxSum = Math.max(mem[i], maxSum);
        }
        return maxSum;
    }

    private int dynamicMemEfficient(int[] nums) {
        if(nums == null || nums.length == 0) return 0;
        int prevSum = nums[0];
        int maxSum = nums[0];
        for(int i=1; i<nums.length; ++i) {
            int currentSum = Math.max(prevSum + nums[i], nums[i]);
            maxSum = Math.max(currentSum, maxSum);
            prevSum = currentSum;

        }
        return maxSum;
    }
}
