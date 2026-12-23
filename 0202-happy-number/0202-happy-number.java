class Solution {
    public boolean isHappy(int n) {
        
        Set<Integer> set = new HashSet<>();

        while(n != 1){

            if(set.contains(n)) return false;

            set.add(n);
            int newN = 0;
            while(n > 0) {
                int digit = n % 10;
                newN += digit * digit;
                n /= 10;
            }

            n = newN;

        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna