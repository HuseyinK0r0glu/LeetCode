class Solution {
    public int minPathSum(int[][] grid) {
        
        int[][] dp = new int[grid.length][grid[0].length];

        for(int i = 0;i < grid.length;i++){
            for(int j = 0;j < grid[0].length;j++){

                if(i == 0 & j == 0){
                    dp[0][0] = grid[0][0];
                    continue;
                }

                int min = Integer.MAX_VALUE;

                // look left
                if(j != 0){
                    min = Math.min(min,dp[i][j-1]);
                }

                // look up
                if(i != 0){
                    min = Math.min(min,dp[i-1][j]);
                }

                dp[i][j] = grid[i][j] + min;

            }
        }

        return dp[grid.length-1][grid[0].length-1];

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna