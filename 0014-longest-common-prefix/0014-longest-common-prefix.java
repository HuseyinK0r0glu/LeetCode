class Solution {
    public String longestCommonPrefix(String[] strs) {

        StringBuilder sb = new StringBuilder();

        String first = strs[0];
        int index = 0;

        while(index < first.length()){
            char c = first.charAt(index);
            for(int i = 1;i<strs.length;i++){
                String check = strs[i];
                if(index >= check.length()){
                    return sb.toString();
                }
                if(check.charAt(index) != c){
                    return sb.toString();
                }
            }
            sb.append(c);
            index++;
        }
        
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna