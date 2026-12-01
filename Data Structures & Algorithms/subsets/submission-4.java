class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        // what is the length of the nums array?
        // what is the range of integers?
        // test cases:
        // 1) input: [1,2,3], output: [[],[1],[1,2],[1,3],[1,2,3],[2],[2,3],[3]]
        // 2) input: [], output: []
        // 3) input: [1], output: [[],[1]]
        // solution approaches:
        // 1) dfs - TC: O(N.2^N), SC: O(N)
        // 2) BFS - TC: O(N.2^N), SC: O(1)
        // List<List<Integer>> res = new ArrayList<>();
        // if(nums == null) return res;
        // dfs(res, new ArrayList<Integer>(), nums, 0);
        // return res;
        return bfs(nums);
    }

    private void dfs(List<List<Integer>> res, List<Integer> set, int[] nums, int d) {
        res.add(new ArrayList<>(set));
        for(int i=d; i<nums.length; ++i) {
            set.add(nums[i]);
            dfs(res, set, nums, i+1);
            set.remove(set.size()-1);
        }
    }

    private List<List<Integer>> bfs(int[] nums) {
        if(nums == null) return new ArrayList<>(0);
        List<List<Integer>> res = new ArrayList<>(1<<nums.length);
        res.add(new ArrayList<>(0));
        for(int num: nums) {
            int currentCount = res.size();
            for(int i = 0; i < currentCount; ++i) {
                List<Integer> set = new ArrayList<>(res.get(i).size()+1);
                set.addAll(res.get(i));
                set.add(num);
                res.add(set);
            }
        }
        return res;
        // 1,2,3
        // #1
        // []
        // [],[1]
        // #2
        // [2]
        // [1,2]
        // [],[1],[2],[1,2]
        // #3
        // [],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]
    }
}
