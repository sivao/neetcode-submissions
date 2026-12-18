class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount <= 0) return 0;
        int[] mem = new int[amount+1];
        return coinChange(coins, amount, mem);
    }

    private int coinChange(int[] coins, int remaining, int[] mem) {
        if(remaining == 0) {
            return 0;
        }
        if(mem[remaining] != 0) return mem[remaining];
        int res = Integer.MAX_VALUE;
        for(int i=0; i<coins.length; ++i) {
            if(remaining >= coins[i]) {
                int subRes = coinChange(coins, remaining - coins[i], mem);
                if(subRes >= 0) {
                    res = Math.min(res, subRes + 1); 
                }
            }
        }
        mem[remaining] = (res == Integer.MAX_VALUE) ? -1 : res;
        return mem[remaining];
    }
}
