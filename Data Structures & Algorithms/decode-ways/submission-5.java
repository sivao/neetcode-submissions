class Solution {
    public int numDecodings(String s) {
        // what is the range of length of s?
        // what digits it can contain?
        // test cases:
        // 1) input= "12", output: 2
        // 2) input= "02", output: 0
        // 3) input= "10", output: 1
        // solution approaches:
        // dfs: O(2^N), SC: O(N)
        // dfs with memory: O(N), SC: O(N)
        // dynamic : O(N), SC: O(N)

        // return decode(s, 0);
        return dynamic(s);
    }

    private int dynamic(String s) {
        if(s == null || s.isEmpty() || s.startsWith("0")) return 0;
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        dp[1] = 1;
        // [0, 1, 0]
        for(int i=2; i<=s.length(); ++i) {
            if(s.charAt(i-1) != '0') {
                dp[i] = dp[i-1];
            }
            int twoDigits = (s.charAt(i-2) - '0') * 10 + (s.charAt(i-1) - '0');
            if(twoDigits >= 10 && twoDigits <= 26)
                dp[i] += dp[i-2];
        }
        return dp[s.length()];
    }

    // TC: O(2^N), SC: O(N)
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
