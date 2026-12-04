class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for(int i=0; i<32; ++i) {
            // System.out.println(((n >>> i) & 1));
            res = res ^ (((n >>> i) & 1) << (31 - i));
        }
        return res;
    }
}
