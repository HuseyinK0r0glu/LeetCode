class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;

        int[] forwardProduct = new int[n];
        int[] backwardProduct = new int[n];

        int product = 1;
        for(int i = 0;i<n;i++){
            product *= nums[i];
            forwardProduct[i] = product;
        } 

        product = 1;
        for(int i = n-1;i>=0;i--){
            product *= nums[i];
            backwardProduct[i] = product; 
        }

        int[] res = new int[n];

        for(int i = 0;i<n;i++){
            product = 1;
            if(i!=0) product *= forwardProduct[i-1];
            if(i!=n-1) product *= backwardProduct[i+1];
            res[i] = product;
        }

        return res;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna