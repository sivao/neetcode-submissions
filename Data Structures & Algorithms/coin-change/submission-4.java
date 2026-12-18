class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount <= 0) return 0;
        return coinChange(coins, amount, 0, 0);
    }

    private int coinChange(int[] coins, int remaining, int idx, int count) {
        if(remaining == 0) {
            return 0;
        }
        int res = Integer.MAX_VALUE;
        for(int i=idx; i<coins.length; ++i) {
            if(remaining >= coins[i]) {
                int subRes = coinChange(coins, remaining - coins[i], i, count+1);
                if(subRes >= 0) {
                    res = Math.min(res, subRes + 1); 
                }
            }
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}
