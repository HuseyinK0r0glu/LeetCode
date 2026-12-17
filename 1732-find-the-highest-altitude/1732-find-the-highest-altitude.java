class Solution {
    public int largestAltitude(int[] gain) {

        int max = 0;
        int total = 0;
        
        for(int i : gain){
            total += i;
            max =  Math.max(max,total);
        }
        
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna