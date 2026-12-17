class Solution {
    public boolean closeStrings(String word1, String word2) {

        Map<Character, Integer> map1 = new HashMap<>();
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
        return occurencesMap.isEmpty();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna