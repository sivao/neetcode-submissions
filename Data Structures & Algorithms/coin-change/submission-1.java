class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0) return 0;

        int res = coinChange(coins, amount, 0, 0);
        return res != 0 && res != Integer.MAX_VALUE ? res : -1;
    }

    private int coinChange(int[] coins, int remaining, int idx, int count) {
        if(remaining == 0) {
            return count;
        }
        int res = Integer.MAX_VALUE;
        for(int i=idx; i<coins.length; ++i) {
            if(remaining - coins[i] >= 0) {
                int tempRes = coinChange(coins, remaining - coins[i], i, count+1);
                res = Math.min(res,tempRes);
            }
        }
        return res;
    }
}
