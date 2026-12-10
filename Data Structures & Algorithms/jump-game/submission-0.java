class Solution {
    public boolean canJump(int[] nums) {
        // 1, 2, 0, 1, 0
        // T  T  F  T  T

        // 1, 2, 1, 0, 1
        // F  F  F  F  F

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
