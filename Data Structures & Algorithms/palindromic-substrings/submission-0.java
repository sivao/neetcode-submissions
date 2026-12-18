class Solution {
    public int countSubstrings(String s) {
        if(s == null || s.length() == 0) return 0;
        int res = 0;
        for(int i=0; i<s.length(); ++i) {
            int l = i;
            int r = i;
            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)) {
                --l;
                ++r;
                ++res;
            }
        }

        for(int i=0; i<s.length(); ++i) {
            int l = i;
            int r = i+1;
            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)) {
                --l;
                ++r;
                ++res;
            }
        }
        return res;
    }
}
