class Solution {
    public int maxSubArray(int[] nums) {
        // what is the length of the nums array?
        // does summation of the elements overflow 32vbit integer?
        // 2, -3, 4, -2, 2, 1, -1, 4
        // 2, -1, 4, 2, 4, 5, 4, 8
        // bruteforce: TC: O(N^2), SC: O(1)
        // dfs: ??
        // dynamic programming: TC: O(N), SC: O(N)
        if(nums == null || nums.length == 0) return 0;
        int[] mem = new int[nums.length];
        mem[0] = nums[0];
        for(int i=1; i<nums.length; ++i) {
            mem[i] = Math.max(mem[i-1] + nums[i], nums[i]);
        }
        return Arrays.stream(mem).max().getAsInt();
    }
}
