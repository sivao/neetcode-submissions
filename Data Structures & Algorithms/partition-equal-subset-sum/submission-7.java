class Solution {
    public boolean canPartition(int[] nums) {
        // what is the length of num array?
        // what are the elements the nums array has?
        // test cases:
        // 1) input: [1,2,3,4], output: true ([2,3], [1,4])
        // 2) input: [1,2,3,5], output: false
        // 3) input: [], output: false
        // solution approaches:
        // 1) dfs: TC: O(N.S), SC: O(N), S~ total of nums / 2;
        if(nums == null || nums.length <= 1) return false;
        int total = 0;
        int maxNum = 0;
        for(int num: nums) {
            total += num;
            maxNum = Math.max(maxNum, num);
        }
        if((total & 1) != 0) return false;
        int target = total >>> 1;
        if(maxNum == target) return true;
        if(maxNum > target) return false;
        
        boolean[][] dp = new boolean[nums.length+1][target+1];
        for(int i=0; i<dp.length; ++i)
            dp[i][0] = true;
        
        for(int i=1; i <= nums.length; ++i) {
            for(int j=1; j<=target; ++j) {
                if(j < nums[i-1]) {
                    dp[i][j] = dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j-nums[i-1]] || dp[i-1][j];
                }
            }
        }
        return dp[nums.length][target];

        // boolean[][] failed = new boolean[nums.length][target+1];
        // return dfs(nums, 0, target, failed);
    }

    //                       [1,2,3,4]
    //                     1
    //                2    3  4
    //              3  4  4
    //            4
    // 
    // 

    private boolean dfs(int[] nums, int idx, int remaining, boolean[][] failed) {
        if(remaining == 0) return true;
        if(remaining < 0 || idx == nums.length || failed[idx][remaining]) return false;
        
        if(dfs(nums, idx+1, remaining - nums[idx], failed)
            || dfs(nums, idx+1, remaining, failed))
            return true;
        
        failed[idx][remaining] = true;
        return false;
    }
}
