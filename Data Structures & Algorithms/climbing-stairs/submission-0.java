class Solution {
    public int climbStairs(int n) {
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
}
