class Solution {
    public int jump(int[] nums) {
        // what is the size of array?
        // what is the range of numbers?
        // if it is not possible to reach last index, what should be returned?
        // test cases:
        // 1) input= [2,4,1,1,1], output: 2
        // 2) input= [2,2,1,0,1], output: -1
        // 3) input= [], output: -1;
        // 4) input= [0], output: 0;
        // 5) input= [0, 1], output: -1;
        // solution approaches:
        // 0  1  2  3  4  5
        // 2, 4, 1, 1, 1, 1
        // 2  1  3  2  1  0 0
        // 1) Maintain in memory array to track from length-1 towards 0 and update the number of steps to reach last index from that position. TC: O(N^2), SC: O(N)
        if(nums == null || nums.length == 0) return -1;
        if(nums.length == 1) return 0;
        int[] mem = new int[nums.length+1];
        Arrays.fill(mem, nums.length);
        mem[nums.length] = 0;
        mem[nums.length-1] = 0;
        // 0  1  2  3  4  5
        // 2, 4, 1, 1, 1, 1
        // 2  1  3  2  1  0
        for(int i=nums.length-2; i>=0; --i) {
            int end = Math.min(nums.length-1, nums[i]+i);//2
            for(int j=i+1; j<=end; ++j) {//1
                mem[i] = Math.min(mem[i], mem[j]+1);
            }
        }
        return mem[0];
    }
}
