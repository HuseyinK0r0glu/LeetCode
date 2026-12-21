class Solution {
    public int removeDuplicates(int[] nums) {

        int putIndex = 0;
        int index = 0;
        int current = Integer.MIN_VALUE;
        int currentCount = 1;

        while(index < nums.length){
            if(nums[index] == current) {
                currentCount++;
                if(currentCount <= 2){
                    nums[putIndex++] = current;
                }
                index++;
            }else {
                current = nums[index++];
                currentCount = 1;
                nums[putIndex++] = current;
            }
        }

        return putIndex;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna