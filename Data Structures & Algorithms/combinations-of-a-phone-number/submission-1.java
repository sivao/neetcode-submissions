class Solution {
    Map<Character, char[]> digitsMap = Map.of(
        '2', new char[]{'a','b','c'},
        '3', new char[]{'d','e','f'},
        '4', new char[]{'g','h','i'},
        '5', new char[]{'j','k','l'},
        '6', new char[]{'m','n','o'},
        '7', new char[]{'p','q','r','s'},
        '8', new char[]{'t','u','v'},
        '9', new char[]{'w','x','y','z'}
    );
    public List<String> letterCombinations(String digits) {
        // TC:O(N.4^N), SC:O(N)
        List<String> res = new ArrayList<>();
        if(digits == null || digits.length() == 0) return res;
        combinations(digits, 0, new StringBuilder(), res);
        return res;
    }

    private void combinations(String digits, int idx, StringBuilder set, List<String> res) {
        if(idx == digits.length()) {
            res.add(set.toString());
            return;
        }
        char digit = digits.charAt(idx);
        for(char c: digitsMap.get(digit)) {
            set.append(c);
            combinations(digits, idx+1, set, res);
            set.deleteCharAt(set.length()-1);
        }
    }
}
