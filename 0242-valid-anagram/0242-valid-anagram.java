class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length()) return false;

        Map<Character,Integer> map = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0) + 1);
        }

        for(int i = 0;i<t.length();i++){
            char c = t.charAt(i);
            if(map.containsKey(c)){
                if(map.get(c) == 1){
                    map.remove(c);
                }else {
                    map.put(c,map.get(c)-1);
                }
            }else {
                return false;
            }
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna