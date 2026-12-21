class Solution {
    public void rotate(int[] nums, int k) {

        k %= nums.length;

        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);

        /*        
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
        */

    }

    public void reverse(int[] arr, int l, int r){

        while(l < r){
            int val = arr[r];
            arr[r] = arr[l];
            arr[l] = val;
            l++;
            r--;
        }

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna