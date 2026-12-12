class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        // what is the range of gas and cost values?
        // what is the range of length of gas and cost?
        // [1,2,3], [2,2,2], output = 2
        // edge cases;
        // gas length != cost length return -1;
        // gas is null or cost is null return -1
        // [1,2,3], [3,2,2] return -1
        // TC:O(2N), SC:O(2N)
        // TC:O(N),SC=O(1)
        if(gas == null || cost == null) return -1;
        if(gas.length == 0 || cost.length == 0) return 0;
        int total = 0;
        int minTotal = Integer.MAX_VALUE;
        int minIndex = 0;
        for(int i=0;i<gas.length; ++i) {
            total += gas[i] - cost[i];
            if(total < minTotal) {
                minTotal = total;
                minIndex = i;
            }
        }
        // [1,2,3,4,5]
        // [3,4,5,1,2]
        // 3
        return total < 0 ? -1 : (minIndex + 1) % gas.length;
    }
}
