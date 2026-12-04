class Solution {
    public int reverse(int x) {
        // TC: O(D) ~ number of digits in number, sc: O(1)
        int rev = 0;
        while(x!=0) {
            int digit = x % 10;
            if(rev > Integer.MAX_VALUE/10 || rev < Integer.MIN_VALUE/10) return 0;
            if((rev == Integer.MAX_VALUE/10 && digit > Integer.MAX_VALUE % 10) 
                || (rev == Integer.MIN_VALUE/10 && digit < Integer.MIN_VALUE % 10)) return 0;
            rev = rev * 10 + digit;
            x = x / 10;
        }
        return rev;
    }
}
