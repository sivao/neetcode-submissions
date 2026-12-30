class Solution {
    public int numDecodings(String s) {
        // return decode(s, 0);
        if(s == null || s.startsWith("0")) return 0;
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        dp[1] = 1;
        // [0, 1, 0]
        for(int i=2; i<=s.length(); ++i) {
            if(!s.startsWith("0", i-1)) {
                dp[i] = dp[i-1];
            }
            int twoDigits = Integer.parseInt(s.substring(i-2, i));
            if(twoDigits >= 10 && twoDigits <= 26)
                dp[i] += dp[i-2];
        }
        return dp[s.length()];
    }

    private int decode(String s, int idx) {
        if(idx == s.length()) return 1;
        if(!s.startsWith("0", idx)) {
            int single = decode(s, idx+1);
            if(idx < s.length()-1) {
                int twoDigitValue = Integer.parseInt(s.substring(idx, idx+2));
                if(twoDigitValue <= 26) {
                    int two = decode(s, idx+2);
                    return single + two;
                }
            }
            return single;
        }
        return 0;
    }
}
