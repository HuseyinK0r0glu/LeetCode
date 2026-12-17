import java.util.*;

class Solution {
    public String reverseVowels(String s) {

        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));

        StringBuilder sb = new StringBuilder(s);

        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (vowels.contains(s.charAt(left))) {
                while(right > left && !vowels.contains(s.charAt(right))) {
                    right--;
                }
                if(left > right) {
                    break;
                }
                char c =  s.charAt(left);
                sb.setCharAt(left, s.charAt(right));
                sb.setCharAt(right, c);
                right--;
                left++;
                continue;
            }
            left++;
        }

        return sb.toString();

        /*List<Character> vowelList = new ArrayList<>();

        for(int i = 0; i < s.length(); i++){
            if(vowels.contains(s.charAt(i))){
                vowelList.add(s.charAt(i));
            }
        }

        int index = vowelList.size() - 1;
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(vowels.contains(s.charAt(i))){
                sb.append(vowelList.get(index--));
            }else {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();*/
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna