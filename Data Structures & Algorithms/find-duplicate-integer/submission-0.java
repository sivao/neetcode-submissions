class Solution {
    public int findDuplicate(int[] nums) {
        // what is the length of the nums array?
        // does the repetition of the number be more than once?
        // test cases:
        // 1) 1, 2, 3, 4, 4; output = 4
        // 2) 1, 1; output = 1
        // edge cases: null or empty array is not possible as per the statement.
        // but i will handle the condition for safe side.
        // solution approaches:
        // 1) take one element and compare it with other elements. TC: O(N^2), SC: O(1)
        // 2) Benjment floyd algorithm: slow and fast pointers, move slow pointer from starting position by keeping fast pointer moves as is. TC: O(N), SC:O(1)

        if(nums == null || nums.length == 1) return -1;
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while(slow != fast);

        slow = nums[0];
        while(slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}