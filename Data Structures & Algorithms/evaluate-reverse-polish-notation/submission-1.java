class Solution {
    public int evalRPN(String[] tokens) {
        // what is the length of the tokens array?
        // does calculation of the operations fit integer range?
        // what is the range of operands?
        // Assuming the input is valid reverse polish notation?

        // test cases:
        // Input: "1", "2", "+"" output: 3
        // empty tokens return 0;
        // input: "12" return 12;

        // solution approaches:
        // stack, TC:O(N), SC:O(N)
        if(tokens == null || tokens.length == 0) return 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for(String token: tokens) {
            switch(token) {
                case "/":
                    if(stack.size() < 2) return -1;
                    int op2 = stack.pop();
                    int op1 = stack.pop();
                    stack.push(op1 / op2);
                    break;
                case "*":
                    if(stack.size() < 2) return -1;
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 * op2);
                    break;
                case "+":
                    if(stack.size() < 2) return -1;
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 + op2);
                    break;
                case "-":
                    if(stack.size() < 2) return -1;
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 - op2);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
