class Solution {
    public int pivotIndex(int[] nums) {

        int sumAll = 0;

        for(int i : nums) {
            sumAll += i;
        }
        
        int currentSum = 0;
        
        for(int i=0; i<nums.length; i++){
            if(sumAll - nums[i] - currentSum == currentSum) return i;
            currentSum += nums[i];
        }
        
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna