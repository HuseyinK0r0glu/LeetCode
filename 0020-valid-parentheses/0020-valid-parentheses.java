class Solution {
    public boolean isValid(String s) {
        
        if(s.length() % 2 == 1) return false;

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0;i<s.length();i++){

            char c = s.charAt(i);

            if(c == '(' || c == '{' || c == '['){
                stack.push(c);
            }else {
                if(stack.isEmpty()) return false;
                char last = stack.pop();
                if((last == '(' && c == ')') || (last == '{' && c == '}') || (last == '[' && c == ']')) continue;
                else return false;
            }
        }

        if (!stack.isEmpty()) return false;  

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna