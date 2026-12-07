class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // what is the range of numbers?
        // what is the length of the nums?
        // what is the return type?
        // test cases:
        // 1) input:[1,2,1], output:[[],[1],[1,2],[1,1],[1,2,1],[2]]
        // 2) input: [1,1], output: [[],[1],[1,1]]
        // 3) input: [], output:[[]]
        // solution approaches:
        // 1) dfs: TC: O(N.2^N), SC: O(N)
        // 2) iterative approach: TC: O(N.2^N), SC: O(1)
        // List<List<Integer>> res = new ArrayList<>();
        // if(nums == null) return res;
        // Arrays.sort(nums);
        // dfs(nums, new ArrayList<>(), res, 0);
        // return res;
        return bfs(nums);
    }

    private void dfs(int[] nums, List<Integer> set, List<List<Integer>> res, int idx) {
        res.add(new ArrayList<>(set));
        for(int i=idx; i<nums.length; ++i) {
            if(i != idx && nums[i] == nums[i-1]) continue;
            set.add(nums[i]);
            dfs(nums, set, res, i+1);
            set.remove(set.size()-1);
        }
    }

    private List<List<Integer>> bfs(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if(nums == null) return res;
        Arrays.sort(nums);
        res.add(new ArrayList<>());
        // 1,1,2
        int startIdx = 0;
        for(int i=0; i<nums.length; ++i) {
            int jStart = (i > 0 && nums[i] == nums[i-1] ? startIdx : 0);
            int size = res.size();
            startIdx = size;
            for(int j=jStart; j<size; ++j) {//[],[1],[1],[1,1]
                List<Integer> set = res.get(j);
                List<Integer> newSet = new ArrayList<>(set);
                newSet.add(nums[i]);
                res.add(newSet);
            }
        }
        return res;
    }
}
