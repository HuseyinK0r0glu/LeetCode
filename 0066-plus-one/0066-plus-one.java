class Solution {
    public int[] plusOne(int[] digits) {
        
        int index = digits.length-1;

        while(index >= 0) {
            digits[index] = digits[index] + 1;

            if(digits[index] != 10){
                break;
            }else {
                digits[index] = 0;
            }
            index--;
        }

        if(digits[0] == 0) {
            int[] overflowArr = new int[digits.length + 1];

            overflowArr[0] = 1;

            for(int i = 0;i<digits.length;i++){
                overflowArr[i+1] = digits[i];
            }

            return overflowArr;
        }

        return digits;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna