class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int col = matrix[0].length;
        int row = matrix.length;

        int l = 0;
        int r = row * col - 1;

        while(l <= r) {

            int mid = l + (r-l) / 2;

            int targetsRow = mid / col;
            int targetsCol = mid - ((targetsRow) * col);

            if(matrix[targetsRow][targetsCol] == target){
                return true;
            }else if(matrix[targetsRow][targetsCol] < target){
                l = mid + 1;
            }else {
                r = mid - 1;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna