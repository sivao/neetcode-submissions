class Solution {
    public boolean canPartition(int[] nums) {
        // what is the length of num array?
        // what are the elements the nums array has?
        // test cases:
        // 1) input: [1,2,3,4], output: true ([2,3], [1,4])
        // 2) input: [1,2,3,5], output: false
        // 3) input: [], output: false
        // solution approaches:
        // 1) dfs: TC: O(N.2^N), SC: O(N)
        if(nums == null || nums.length <= 1) return false;
        int total = 0;
        for(int num: nums) total += num;
        if((total & 1) != 0) return false;
        Map<String, Boolean> dp = new HashMap<>();
        return dfs(nums, 0, total/2, dp);
    }

    //                       [1,2,3,4]
    //                     1
    //                2    3  4
    //              3  4  4
    //            4
    // 
    // 

    private boolean dfs(int[] nums, int idx, int remaining, Map<String, Boolean> dp) {
        if(remaining == 0) return true;
        if(remaining < 0 || idx == nums.length) return false;
        String key = idx + "#" + remaining;
        Boolean subValue = dp.get(key);
        if(subValue != null) return subValue;
        
        boolean include = dfs(nums, idx+1, remaining - nums[idx], dp);
        if(include) return true;
        boolean skip = dfs(nums, idx+1, remaining, dp);
        if(skip) return true;
        
        dp.put(key, false);
        return false;
    }
}
