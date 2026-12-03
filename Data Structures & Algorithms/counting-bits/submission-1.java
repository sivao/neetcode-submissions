class Solution {
    public int[] countBits(int n) {
        if(n == 0) return new int[]{0};
        if(n == 1) return new int[]{0, 1};
        int[] mem = new int[n+1];
        mem[0] = 0;
        mem[1] = 1;
        int pow = 1;
        int idx = 0;
        for(int i=2; i<=n; ++i) {
            if(i == Math.pow(2, pow)) {
                pow++;
                mem[i] = 1;
                idx = 1;
            } else {
                // 0000 0   0
                // 0001 1   1
                // 0010 2   1   pow = 1
                // 0011 3   2 (1+1)
                // 0100 4   1   pow = 2 - 0
                // 0101 5   2 (1+1)
                // 0110 6   2 (2+1
                // 0111 7   3 (3+1) 
                // 1000 8   1 ()
                // 1001 9   2
                // 1010 10  2
                // 1011 11  3
                // 1100 12  2
                // 1101 13  3
                // 1110 14  3
                // 1111 15  4
                mem[i] = mem[idx++]+1;
            }
        }
        return mem;
    }
}
