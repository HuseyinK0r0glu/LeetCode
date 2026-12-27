class Solution {
    public String addBinary(String a, String b) {
        
        int index1 = a.length() - 1;
        int index2 = b.length() - 1;

        char carry = '0';

        Deque<Character> s = new ArrayDeque<>();

        while(index1 >= 0 && index2 >= 0) {
            
            char c1 = a.charAt(index1);
            char c2 = b.charAt(index2);

            if(c1 == '0' && c2 == '0'){
                s.push(carry);
                carry = '0';
            }else if ((c1 == '1' && c2 == '0') || c1 == '0' && c2 == '1') {
                if(carry == '1'){
                    s.push('0');
                }else {
                    s.push('1');
                }
            }else if (c1 == '1' && c2 == '1') {
                if(carry == '1'){
                    s.push('1');
                }else {
                    s.push('0');
                    carry = '1';
                }
            }

            index1--;
            index2--;
        }

        while(index1 >= 0) {
            
            char c1 = a.charAt(index1);

            if(c1 == '1'){
                if(carry == '1'){
                    s.push('0');
                }else {
                    s.push('1');
                }
            }else {
                if(carry == '1'){
                    s.push('1');
                    carry = '0';
                }else {
                    s.push('0');
                }
            }

            index1--;

        }

        while(index2 >= 0) {
            
            char c2 = b.charAt(index2);

            if(c2 == '1'){
                if(carry == '1'){
                    s.push('0');
                }else {
                    s.push('1');
                }
            }else {
                if(carry == '1'){
                    s.push('1');
                    carry = '0';
                }else {
                    s.push('0');
                }
            }

            index2--;

        }

        if(carry == '1'){
            s.push(carry);
        }

        StringBuilder sb = new StringBuilder();

        while(!s.isEmpty()){
            sb.append(s.pop());
        }

        return sb.toString();

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna