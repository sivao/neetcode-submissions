class Solution {
    public List<List<Integer>> permute(int[] nums) {
        // what is the length of the array? is it less than or equal 10 as 20! ~ 2.43 * 10^18 crosses heap memory.
        // what is the element range? is it signed 32 bit range?
        // test cases:
        // 1) input: [1,2] output: [[1,2][2,1]]
        // 2) input: [1] output: [[1]]
        // 3) input: [] output: []
        // 4) input: null return []

        // solution approaches:
        // 1) backtrack: TC: O(N.N!), SC: O(N)
        List<List<Integer>> res = new ArrayList<>();
        if(nums == null) return res;
        if(nums.length == 0) {
            // res.add(new ArrayList<>());
            return res;
        }
        // boolean[] used = new boolean[nums.length];
        // dfs(res, new ArrayList<>(), nums, 0, used);
        // inplaceDfs(res, nums, 0);
        dfsBitmask(res, new ArrayList<>(), nums, 0, 0);
        return res;
    }

    private void dfs(List<List<Integer>> res, List<Integer> set, int[] nums, int start, boolean[] used) {
        if(start == nums.length) {
            res.add(new ArrayList(set));
            return;
        }
        for(int i=0; i<nums.length; ++i) {
            if(!used[i]) {
                set.add(nums[i]);
                used[i] = true;
                dfs(res, set, nums, start+1, used);
                set.remove(set.size()-1);
                used[i] = false;
            }
        }
    }

    private void dfsBitmask(List<List<Integer>> res, List<Integer> set, int[] nums, int start, int mask) {
        if(start == nums.length) {
            res.add(new ArrayList(set));
            return;
        }
        for(int i=0; i<nums.length; ++i) {
            if((mask & 1 << i) == 0) {
                set.add(nums[i]);
                dfsBitmask(res, set, nums, start+1, mask | 1 << i);
                set.remove(set.size()-1);
            }
        }
    }

    private void inplaceDfs(List<List<Integer>> res, int[] nums, int idx) {
        if(idx == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for(int num: nums) {
                perm.add(num);
            }
            res.add(perm);
            return;
        }
        for(int i=idx; i<nums.length; ++i) {
                swap(nums, idx, i);
                inplaceDfs(res, nums, idx+1);
                swap(nums, idx, i);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
