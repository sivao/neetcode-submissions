class Solution {
    public int findMin(int[] nums) {
        // what is the size of the array?
        // what is the range of values the array contains?
        // does the array contain duplicates?
        // test cases
        // 1) input: [2,3,4,5,6,1], output: [1]
        // 2) input: [1,2,3,4,5,6], output: [1]
        // 2) input: [], output: [-1]
        // 2) input: null, output: [-1]
        // solution approaches;
        // 1) linear search, TC: O(N), SC:O(1)
        // 2) binary search, TC: O(logN), SC:O(1)
        if(nums == null || nums.length == 0) return -1;
        if(nums[0] < nums[nums.length-1]) return nums[0];
        // 3,4,5,6,1,2
        // 0,1,2,3,4,5
        int l=0;
        int r = nums.length-1;
        while(l<r) {
            int mid = l + ((r-l) >>> 1);
            // find for the abnormality
            if(nums[mid] < nums[r])
                r = mid;
            else
                l = mid+1;
        }
        return nums[l];
    }
}
