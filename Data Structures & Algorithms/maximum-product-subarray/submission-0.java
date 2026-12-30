class Solution {
    public int maxProduct(int[] nums) {
        // what is the range of array length?
        // what is the range of array elements?
        // test cases:
        // 1) input=[1,2,3,-3,-2], output: 36
        // 1) input=[1,2,3,-1,-2,-16], output: 32
        // 2) input=[1,2,3,0,-2], output: 6
        // 3) input=[1,2,-3,0,-2], output: 2
        // 2) input=[1,2,3,0,-2], output: 6
        // 3) input=[1,2,-3,0,-2], output: 2
        // solution approaches:
        // 1) nested loop: TC:O(N^2), SC: O(1)
        // 2) Interate the array and look for cur max and cur min, take max of both at every element and return the result. TC:0(N), SC:O(1)
        if(nums == null || nums.length == 0) return 0;
        int res = nums[0];
        int curMax = 1;
        int curMin = 1;
        for(int i=0; i<nums.length; ++i) {//[1,2,3,-3,-2]
            int temp = curMax * nums[i];
            curMax = Math.max(Math.max(curMax * nums[i], curMin * nums[i]), nums[i]);//1,2,6,-3,36
            curMin = Math.min(Math.min(temp, curMin * nums[i]), nums[i]);//1,2,6,-18,-2
            res = Math.max(res, Math.max(curMax, curMin));//1,2,6,6,36
        }
        return res;
    }
}
