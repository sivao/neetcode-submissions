class Solution {
    public int missingNumber(int[] nums) {
        // what is the range of integers? is summing of all integers fit in 32 bit integer?
        // return mul(nums);
        return xor(nums);
    }

    private int xor(int[] nums) {
        int sum = 0;
        for(int i=0; i<nums.length; ++i) {
            sum = sum ^ i ^ nums[i];
        }
        return sum ^ nums.length;
    }

    private int mul(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        return (nums.length * (nums.length +1) / 2) - sum;
    }
}
