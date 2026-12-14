class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // what is the size of candidates?
        // what is the range of candidate?
        // what is the range of target?
        // what is the return type?
        // test cases:
        // 1) input: [1,1,2], target=3, output: [[1,2]]
        // 2) input: [1,1,2], target=4, output: [[1,1,2]]
        // 3) input: [], target=4, output: []
        // 4) input: null, target=4, output: []
        // solution approaches:
        // 1. dfs. TC: O(N.2^N), SC:O(N)
        List<List<Integer>> res = new ArrayList<>();
        if(candidates == null || candidates.length == 0) return res;
        Arrays.sort(candidates);
        dfs(candidates, res, new ArrayList<>(), target, 0);
        return res;
    }

    private void dfs(int[] candidates, List<List<Integer>> res, List<Integer> set, int remaining, int idx) {
        if(remaining == 0) {
            res.add(new ArrayList<>(set));
            return;
        }
        for(int i=idx; i<candidates.length; ++i) {
            if(i!=idx && candidates[i-1] == candidates[i]) continue;
            if(remaining >= candidates[i]) {
                set.add(candidates[i]);
                dfs(candidates, res, set, remaining - candidates[i], i+1);
                set.remove(set.size()-1);
            }
        }
    }
}
