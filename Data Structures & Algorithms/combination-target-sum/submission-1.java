class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        // what is the size of the array? is it less than 10? slightly larger as the result will not be 2^N
        // are the numbers of 32 bit signed int range? yes
        // is target always positive? yes, and the combination of unique elements is always less than 150.
        // are the numbers -ve, 0 and +ve? it is only +ve.
        // 
        // test cases:
        // 1) input: [2,3,4], target: 7; output: [2,2,3], [4,3]
        // 2) input: [], target: 0; output: []
        // 2) input: null, target: 0; output: []
        // 2) input: [1,2,3], target: -10; output: []

        // sort the input array, subsets with repetition TC: O(N.2^N), SC: O(N)
        List<List<Integer>> res = new ArrayList<>();
        if(nums == null || nums.length == 0) return res;
        if(target < 0) return res;
        backtrack(res, new ArrayList<>(), nums, target, 0);
        return res;
    }

    private void backtrack(List<List<Integer>> res, List<Integer> set, int[] nums, int remaining, int idx) {
        if(remaining == 0) {
            res.add(new ArrayList<>(set));
            return;
        }
        for(int i=idx; i<nums.length; ++i) {
            if(nums[i] <= remaining) {
                set.add(nums[i]);
                backtrack(res, set, nums, remaining - nums[i], i);
                set.remove(set.size()-1);
            }
        }
    }
}
