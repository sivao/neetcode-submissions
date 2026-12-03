class Solution {
    public int climbStairs(int n) {
        // what is the size of n? if n>45 it does not work due to overflow.
        return memory(n);
    }

    private int optimal(int n) {
        if(n <= 1) return n;
        int x = 0;
        int y = 1;
        int res = 0;
        while(n-- > 0) {
            res = x+y;
            x = y;
            y = res;
        }
        return res;
    }

    private int memory(int n) {
        if(n <= 1) return n;
        int[] mem = new int[n+1];
        mem[0] = 1;
        mem[1] = 1;
        for(int i=2; i<=n; ++i) {
            mem[i] = mem[i-1] + mem[i-2];
        }
        return mem[n];
    }
}
