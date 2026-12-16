class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        // what is the range of text1, text2 lengths?
        // what are the characters the strings contains?
        // text cases:
        // 1) input: text1= cab, text2= carbt output: 3
        // 2) input: text1= ca, text2= carbt output: 2
        // 3) input: text1= ac, text2= carbt output: 1
        // 4) input: text1= c, text2= arbt output: 0
        // 5) input: text1= , text2=  output: 0
        // solution approaches:
        // 1) top down approach with dfs - TC:O(M.N), SC:O(M * N)
        // 2) bottom up approach - dynamic - TC:O(M.N), SC:O(M * N)
        //return dfs(text1, text2, 0, 0, 0);
        return dynamic(text1, text2);
    }

    private int dynamic(String text1, String text2) {
        if(text1 ==null || text2 == null || text1.length() == 0|| text2.length() == 0) return 0;
        int[][] mem = new int[text1.length()+1][text2.length()+1];
        for(int i=1; i<=text1.length(); ++i) {
            for(int j=1; j<=text2.length(); ++j) {
                if(text1.charAt(i-1) == text2.charAt(j-1)) {
                    mem[i][j] = mem[i-1][j-1] + 1;
                } else {
                    mem[i][j] = Math.max(mem[i-1][j], mem[i][j-1]);
                }
            }
        }
        System.out.println(Arrays.deepToString(mem));
        return mem[text1.length()][text2.length()];
    }

    private int dfs(String text1, String text2, int idx1, int idx2, int seqLength) {
        if(idx1 == text1.length() || idx2 == text2.length())
            return seqLength;
        if(text1.charAt(idx1) != text2.charAt(idx2)) {
            return Math.max(dfs(text1, text2, idx1+1, idx2, seqLength),
                dfs(text1, text2, idx1, idx2+1, seqLength));
        }
        return dfs(text1, text2, idx1+1, idx2+1, seqLength+1);
    }
}
