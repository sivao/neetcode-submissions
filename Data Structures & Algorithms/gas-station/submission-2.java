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
        if(gas == null || cost == null || gas.length == 0 || cost.length == 0) return -1;
        int totalGas = 0;
        for(int g: gas) totalGas += g;
        int totalCost = 0;
        for(int c: cost) totalCost += c;
        if(totalGas < totalCost) return -1;
        int remining = 0;
        int startIdx = 0;
        for(int i=0;i<gas.length; ++i) {
            remining += gas[i] - cost[i];
            if(remining < 0) {
                remining = 0;
                startIdx = i + 1;
            }
        }
        // [1,2,3,4,5]
        // [3,4,5,1,2]
        // 3
        return startIdx;
    }
}
