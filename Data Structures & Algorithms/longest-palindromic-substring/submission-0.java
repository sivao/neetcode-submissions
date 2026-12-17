class Solution {
    public String longestPalindrome(String s) {
        // what is the length of string?
        // what characters s contains?
        if(s == null || s.length() == 0) return "";
        //odd centric
        String res = "";
        for(int i=0; i<s.length(); ++i) {
            int l = i;
            int r = i;
            while(l >=0 && r < s.length()) {
                if(s.charAt(l) != s.charAt(r)) break;
                --l;
                ++r;
            }
            if(res.length() < (r-l+1-2)) {
                res = s.substring(l+1, r);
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
            if(res.length() < (r-l+1-2)) {
                res = s.substring(l+1, r);
            }
        }
        return res;
    }
}
