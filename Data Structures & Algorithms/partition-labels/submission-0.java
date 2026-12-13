class Solution {
    public List<Integer> partitionLabels(String s) {
        // what is the range of s?
        // what are the letters it contains?
        // what is the return type?
        // x y x x y z b z b b i  s  l
        // 0 1 2 3 4 5 6 7 8 9 10 11 12
        // x=3, y=4, z=7, b=9, i=10, s=11, l=12
        // xyxxy, zbzbb, i, s, l
        // solution approach: two pointer approach. calculate last index for every character. use two pointers to cut the substring based on the last index of every character.
        List<Integer> res = new ArrayList<>();
        if(s == null || s.length() == 0) return res;
        int[] lastIndex = new int[26];
        for(int i=0; i<s.length(); ++i) {
            lastIndex[s.charAt(i)-'a'] = i;
        }
        int l = 0;
        int r = 0;
        int end = 0;
        while(r<s.length()) {
            char c = s.charAt(r);//s
            int curEnd = lastIndex[c-'a'];//11
            if(curEnd > end) {
                end = curEnd;//11
            }
            if(r == end) {// 11==11
                res.add(r-l+1);//5,5,1,1
                l = r+1;//12
            }
            ++r;//12
        }
        return res;
    }
}
