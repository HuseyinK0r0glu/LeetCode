class Solution {
    public int strStr(String haystack, String needle) {
        
        for(int i = 0;i<=haystack.length() - needle.length();i++){

            int i1 = i;
            int i2 = 0;

            while(i2 < needle.length() && haystack.charAt(i1) == needle.charAt(i2)){
                i1++;
                i2++;
            }

            if(i2 == needle.length()) return i;

        }

        return -1;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna