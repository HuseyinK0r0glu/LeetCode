class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int index1 = m-1;
        int index2 = n-1;
        int putIndex = m + n -1;

        while(index1 >= 0 && index2 >= 0){
            int num1 = nums1[index1];
            int num2 = nums2[index2];
            if(num2 >= num1) {
                nums1[putIndex--] = num2;
                index2--;
            }else {
                nums1[putIndex--] = num1;
                index1--;
            }
        }

        while(index2 >= 0) {
            nums1[putIndex--] = nums2[index2--];
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna