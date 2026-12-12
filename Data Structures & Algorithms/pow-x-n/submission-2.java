class Solution {
    public double myPow(double x, int n) {
        // what is the range of x & n?
        if(x == 0) return 0;
        if(n == 0) return 1;
        // x x x x x
        x = n < 0 ? 1/x : x;
        return dfs(x, n);
    }


    private double dfs(double x, int n) {
        if(n == 0) {
            return 1;
        }
        double temp = dfs(x, n/2);
        if(n % 2 == 0) { // even
            return temp * temp;
        } else { //odd
            return x * temp * temp;
        }
    }
    
    // TC:O(N) N~n, SC = O(1)
    private double iterative(double x, int n) {
        double res = 1;
        boolean isNegPower = n < 0;
        if(isNegPower) n = -n;
        for(int i=1; i<=n; ++i) {
            res *= x;
        }
        return isNegPower ? 1/res : res;
    }
}
