class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int[] res = new int[2];

        int l = 0;
        int r = numbers.length-1;

        while(l < r) {

            int sum = numbers[r] + numbers[l];

            if(sum == target) {
                res[0] = l + 1;
                res[1] = r + 1;
                break;
            }else if(sum < target){
                l++;
            }else {
                r--;
            }

        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna