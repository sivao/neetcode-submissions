class Solution {
    public int search(int[] nums, int target) {
        // is duplicates allowed?
        int l = 0;
        int r = nums.length-1;
        // 3,4,5,6,1,2, target = 1
        // step1: l=0, r=5, mid = 2
        // l=3
        // step2: l=3, r=5, mid = 4
        // second test case
        // 3,1, target = 1
        // l=0,r=1, mid = 0

        while(l<=r) {
            int mid = l+(r-l)/2;
            System.out.println(mid);
            if(target == nums[mid]) return mid;
            // is left side part normal?
            if(nums[l] <= nums[mid]) {//2
                if(nums[l] <= target && target < nums[mid]) {
                    r = mid-1;
                } else {
                    l = mid+1;
                }
            } else {
                // is right side part normal
                if(nums[mid] < target && target <= nums[r]) {
                    l = mid+1;
                } else {
                    r = mid-1;
                }
            }
        }
        return -1;
    }
}
