class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> stack = new ArrayDeque<>();

        for(String s : tokens) {
            if(isOperant(s)){
                int num2 = stack.pop();
                int num1 = stack.pop();
                if(s.equals("+")){
                    stack.push(num1 + num2);
                }else if(s.equals("/")){
                    stack.push(num1 / num2);
                }else if(s.equals("*")){
                    stack.push(num1 * num2);
                }else {
                    stack.push(num1 - num2);
                }
            }else {
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }

    public boolean isOperant(String s) {
        return s.equals("+") || s.equals("*") || s.equals("-") || s.equals("/");
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna