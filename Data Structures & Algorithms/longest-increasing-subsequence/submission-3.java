class Solution {
    public int lengthOfLIS(int[] nums) {
        // what is the range of nums?
        // what is the lengthn of the nums?
        // test cases:
        // 1) input: [9, 1, 4, 2, 3, 3, 7], output: 4
        // 2) input: [1, 2, 3, 7], output: 4
        // 3) input: [7, 3, 2, 1], output: 1
        // 4) input: [], output: 0
        // dfs approach: TC: O(2^N), SC: O(N)
        // bottom up dynamic approach: TC: O(N^2), SC: O(N)
        if(nums == null) return 0;
        if(nums.length <= 1) return nums.length;
        return dynamic(nums);
        // int res = 1;
        // for(int i=0; i<nums.length; ++i) {
        //     res = Math.max(res, dfs(nums, i, i-1));
        // }
        // return res;
    }

    private int dynamic(int[] nums) {
        int[] mem = new int[nums.length];
        Arrays.fill(mem, 1);
        // [1,3,6,7,9,4,10,5,6]
        //  1,1,1,1,1,1,6 ,1,1
        int res = 1;
        for(int i=0; i<nums.length; ++i) {
            for(int j=0; j<i; ++j) {
                if(nums[j] < nums[i]) {
                    mem[i] = Math.max(mem[i], mem[j]+1);
                }
            }
            res = Math.max(res, mem[i]);
        }
        return res;
    }

    
    private int dfs(int[] nums, int idx, int prevIdx) {
        if(idx == nums.length) return 0;
        int include = 0;
        if(prevIdx == -1 || nums[prevIdx] < nums[idx]) {
            include = dfs(nums, idx+1, idx)+1;
        }
        int skip = dfs(nums, idx+1, prevIdx);
        return Math.max(skip, include);
    }
}
