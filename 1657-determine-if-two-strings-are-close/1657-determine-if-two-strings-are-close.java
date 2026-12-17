class Solution {
    public boolean closeStrings(String word1, String word2) {

        if(word1.length() != word2.length()) return false;

        int[] chars1 = new int[26];
        int[] chars2 = new int[26];

        for(char c : word1.toCharArray()) {
            chars1[c - 'a']++;
        }

        for(char c : word2.toCharArray()) {
            chars2[c - 'a']++;
            if(chars1[c - 'a'] == 0) return false;
        }

        Arrays.sort(chars1);
        Arrays.sort(chars2);

        for(int i = 0; i < 26; i++) {
            if(chars1[i] != chars2[i]) return false;
        }

        return true;



        /*Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for (char c : word1.toCharArray()) {
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }

        for (char c : word2.toCharArray()) {
            map2.put(c, map2.getOrDefault(c, 0) + 1);
        }

        Map<Integer,Integer> occurencesMap  = new HashMap<>();
        for(char c : map1.keySet()){
            occurencesMap.put(map1.get(c), occurencesMap.getOrDefault(map1.get(c), 0) + 1);
            if(!map2.containsKey(c)){
                return false;
            }
        }

        for(char c : map2.keySet()){
            if(!occurencesMap.containsKey(map2.get(c))){
                return false;
            }
            occurencesMap.put(map2.get(c), occurencesMap.get(map2.get(c)) - 1);
            if(occurencesMap.get(map2.get(c)) == 0){
                occurencesMap.remove(map2.get(c));
            }else if (occurencesMap.get(map2.get(c)) < 0){
                return false;
            }
        }
        return occurencesMap.isEmpty();*/
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna