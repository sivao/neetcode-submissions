class Solution {
    public boolean isHappy(int n) {
        if(n <= 0) return false;
        Set<Integer> set = new HashSet<>();
        while(n != 1) {
            int sum = 0;
            while(n != 0) {
                int digit = n % 10;
                sum += digit * digit;
                n = n / 10;
            }
            n = sum;
            if(set.contains(n)) return false;
            set.add(n);
        }
        return true;
    }
}
