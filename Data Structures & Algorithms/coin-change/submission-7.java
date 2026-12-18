class Solution {
    public int coinChange(int[] coins, int amount) {
        if(coins == null || amount <= 0) return 0;
        if(coins.length == 0) return -1;
        // int[] mem = new int[amount+1];
        // return coinChange(coins, amount, mem, 0);
        return dynamic(coins, amount);
    }

    // TC: O(N.amount), SC:O(amount)
    private int dynamic(int[] coins, int amount) {
        int[][] mem = new int[coins.length+1][amount+1];
        for(int j=0; j<=amount; ++j) {
            mem[0][j] = amount+1;
        }
        mem[0][0] = 0;
        for(int i=1; i<=coins.length; ++i) {
            for(int j=0; j<=amount; ++j) {
                if(j < coins[i-1]) {
                    mem[i][j] = mem[i-1][j];
                } else {
                    mem[i][j] = Math.min(mem[i-1][j], mem[i][j - coins[i-1]]+1);
                }
            }
        }
        return mem[coins.length][amount] == amount +1 ? -1 : mem[coins.length][amount];
    }

    // TC: O(N.amount), SC:O(amount)
    private int coinChange(int[] coins, int remaining, int[] mem, int idx) {
        if(remaining == 0) {
            return 0;
        }
        if(mem[remaining] != 0) return mem[remaining];
        int res = Integer.MAX_VALUE;
        for(int i=0; i<coins.length; ++i) {
            if(remaining >= coins[i]) {
                System.out.println(remaining + " " + i);
                int subRes = coinChange(coins, remaining - coins[i], mem, i);
                if(subRes >= 0) {
                    res = Math.min(res, subRes + 1); 
                }
            }
        }
        mem[remaining] = (res == Integer.MAX_VALUE) ? -1 : res;
        System.out.println(Arrays.toString(mem));
        return mem[remaining];
    }
}
