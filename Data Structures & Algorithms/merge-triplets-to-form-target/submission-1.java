class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        // what is the range of triplets size?
        // what is the range of numbers ai, bi, ci, x, y, z in triplets? 
        // test cases:
        // 1) input: [[1,3,4], [2,4,5]], target = [2,4,5]; output = true
        // 2) input: [[2,3,4], [1,4,5]], target = [2,4,5]; output = true
        // 3) input: [[2,3,4], [1,4,5]], target = [5,4,5]; output = false
        // 4) input: [[2,3,6], [1,4,5]], target = [2,4,5]; output = false
        // 5) input: [[1,4,5]], target = [1,4,5]; output = true
        // 6) input: [], target = [1,4,5]; output = false
        // 7) input: null, target = [1,4,5]; output = false
        // solution approaches:
        // 1) two loops and cross verify every two triplets. TC:O(N^2), SC:O(1)
        // 2) one pass. eliminate triplets where the numbers are greater than the elements in target triplet. TC:O(N), SC:O(3) ~ O(1)
        if(triplets == null || triplets.length == 0) return false;
        boolean[] possible = new boolean[3];
        for(int i=0; i<triplets.length; ++i) {
            if(triplets[i][0] > target[0] || triplets[i][1] > target[1] || triplets[i][2] > target[2]) continue;
            if(triplets[i][0] == target[0])
                possible[0] = true;
            if(triplets[i][1] == target[1])
                possible[1] = true;
            if(triplets[i][2] == target[2])
                possible[2] = true;
        }
        return possible[0] && possible[1] && possible[2];
    }
}
