class Solution {
    public int findMinArrowShots(int[][] points) {
        
        Arrays.sort(points,(a,b) -> {
            if(a[0] != b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });

        int index = 0;
        int shot = 0;

        while(index < points.length){
            int[] point = points[index];
            int xStart = point[0];
            int xEnd = point[1];
            while(index + 1 < points.length){
                int[] point2 = points[index+1];
                int xStart2 = point2[0];
                int xEnd2 = point2[1];
                if(xEnd < xStart2){
                    break;
                }else {
                    xEnd = Math.min(xEnd,xEnd2);
                    index++;
                }
            } 
            index++;
            shot++;
        }

        return shot;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna