class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // what is the length of temperatures? is it 1< length < 5000 ?
        // what is the range of temperatures? is it -100 < temperature < 100 ?
        // what if two temperatures are equal? 
        // test cases:
        // 1) input: [50, 70, 60, 80, 72, 60, 55, 90, 40], 
        //    output:[1, 2, 1, 4, 3, 2, 1, 0]
        // 2) input: [30, 35, 40, 45, 50, 55, 60, 65, 70], output:[1, 1, 1, 1, 1, 1, 1, 0]
        // 3) input: [70, 65, 60, 55, 50, 45, 40, 35, 30], output:[0, 0, 0, 0, 0, 0, 0, 0]
        // 4) input: [40, 40] return [0, 0]
        // 5) input: null return []
        // 6) input: [] return []
        // solution approaches:
        // 1) with nested loops. TC: O(N^2), SC: O(1)
        // 2) using stack. TC: O(N), SC: O(N)

        if(temperatures == null || temperatures.length == 0) return new int[0];
        int[] res = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<temperatures.length; ++i) {
            while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                res[stack.peek()] = i - stack.pop();
            }
            stack.push(i);
        }
        return res;
    }
}
