class Solution {
    public boolean isPalindrome(int x) {

        if(x < 0) return false;

        int dummyX = x;
        int total = 0;

        while(x != 0) {
            total = total * 10 + x % 10;
            x /= 10;
        }

        return dummyX == total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna