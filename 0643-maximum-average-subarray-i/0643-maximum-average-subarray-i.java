class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double current = 0;

        for(int i=0;i<k;i++){
            current += nums[i];
        }

        double result = current;

        for(int i=k;i<nums.length;i++){
            current  += nums[i];
            current -= nums[i-k];
            result = Math.max(result, current);
        }

        return result/k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna