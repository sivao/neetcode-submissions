class Solution {
    public String longestPalindrome(String s) {
        // what is the length of string?
        // what characters s contains?
        // test cases:
        // 1) input: abacd, output: 3
        // 2) input: abbacd, output: 4
        // 3) input: null, output: 0
        // 4) input: "", output: 0
        // TC:O(N), SC:O(1)
        if(s == null || s.length() == 0) return "";
        //odd centric
        String res = "";
        int length = 0;
        int bestStart = 0;
        for(int i=0; i<s.length(); ++i) {
            int l = i;
            int r = i;
            while(l >=0 && r < s.length()) {
                if(s.charAt(l) != s.charAt(r)) break;
                --l;
                ++r;
            }
            if(length < (r-l-1)) {
                length = r-l-1;
                bestStart = l+1;
            }
        }
        for(int i=1; i<s.length(); ++i) {
            int l = i-1;
            int r = i;
            while(l >=0 && r < s.length()) {
                if(s.charAt(l) != s.charAt(r)) break;
                --l;
                ++r;
            }
            if(length < (r-l-1)) {
                length = r-l-1;
                bestStart = l+1;
            }
        }
        return s.substring(bestStart, bestStart + length);
    }
}
