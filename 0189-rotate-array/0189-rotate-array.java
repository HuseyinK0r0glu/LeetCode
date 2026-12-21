class Solution {
    public void rotate(int[] nums, int k) {
        
        k %= nums.length;

        if(k == 0) return;

        int index = 0;
        int num = nums[index];
        int count = 0;
        int start = 0;

        while(count < nums.length){
            int nextIndex = (index + k) % nums.length;
            int nextNum = nums[nextIndex];
            nums[nextIndex] = num;
            num = nextNum;
            index = nextIndex;
            count++;

            if(index == start) {
                start++;
                index = start;
                if (start < nums.length) num = nums[start];
            }

        }

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna