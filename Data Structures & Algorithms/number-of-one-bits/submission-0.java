class Solution {
    public int hammingWeight(int n) {
        // wha is the range for n?
        // is negative numbers allowed?
        // is it 2^31-1

        // TC:O(N), SC:O(1)
        int bit1Count = 0;
        for(int i=0; i<32; ++i) {
            if((n >> i & 1) == 1) {
                ++bit1Count;
            }
        }
        return bit1Count;
    }
}
