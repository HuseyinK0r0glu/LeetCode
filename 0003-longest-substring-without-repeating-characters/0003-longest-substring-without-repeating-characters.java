class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int max = 0;
        Set<Character> set = new HashSet<>();
        int current = 0;

        for(int i = 0;i<s.length();i++){

            char c = s.charAt(i);

            if(!set.contains(c)){
                current++;
                max = Math.max(current,max);
                set.add(c);
            }else {
                while(s.charAt(i-current) != c){
                    set.remove(s.charAt(i-current));
                    current--;
                }
            }

        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna