class Solution {
    public int missingNumber(int[] nums) {
        // what is the range of integers? is summing of all integers fit in 32 bit integer?
        int sum = Arrays.stream(nums).sum();
        return (nums.length * (nums.length +1) / 2) - sum;
    }
}
