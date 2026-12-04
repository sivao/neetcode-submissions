class Solution {
    public int[] plusOne(int[] digits) {
        // what is the length of digits?
        // the value of the digit entries should be 0 to 9
        // is input array modifibale?
        // test cases:
        // 1) input: [1,2,3,4] output: [1,2,3,5]
        // 2) input: [9,9,9,9] output: [1,0,0,0,0]
        // 3) input: null output: []
        // 4) input: [] output: []
        // solution approaches:
        // 1) if the input array is modifiable, TC:O(N), SC:O(1) if no overflow on first digit otherwise O(N)
        // 2) if the input array is not modifiable, TC:O(N), SC:O(N)

        if(digits == null || digits.length == 0) return new int[0];
        // 1,2,3,4
        int carry = 1;
        for(int i=digits.length-1; i>=0; --i) {
            int temp = digits[i] + carry;
            digits[i] = temp % 10;
            carry = temp / 10;
        }
        if(carry == 0) {
            return digits;
        }
            int[] res = new int[digits.length+1];
            res[0] = 1;
            for(int i=0; i<digits.length; ++i) {
                res[i+1] = digits[i];
            }
            return res;
    }
}
