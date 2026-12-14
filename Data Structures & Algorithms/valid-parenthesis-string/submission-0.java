class Solution {
    public boolean checkValidString(String s) {
        // what is the lengthn of s?
        if(s == null) return false;
        if(s.length() == 0) return true;
        int firstOpen = 0;
        int secondOpen = 0;
        for(int i=0; i<s.length(); ++i) {
            char c = s.charAt(i);
            if(c == '(') {
                ++firstOpen;//3
                ++secondOpen;
            } else if(c == ')') {
                if(firstOpen>0) --firstOpen;//1
                --secondOpen;
                if(secondOpen < 0) return false;
            } else {
                //either (
                // either )
                // or ""
                ++secondOpen; //(1
                if(firstOpen>0) --firstOpen;//2
                // if(secondOpen < firstOpen) return false;


            }

        }
        return firstOpen == 0;
    }
}
