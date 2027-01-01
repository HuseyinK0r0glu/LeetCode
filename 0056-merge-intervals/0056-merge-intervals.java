class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals,(a,b) -> {
            if(a[0] != b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });

        List<List<Integer>> res = new ArrayList<>();

        int index = 0;
        while(index < intervals.length) {

            int[] interval = intervals[index];
            int start = interval[0];
            int end = interval[1];

            while(index + 1 < intervals.length) {

                int[] interval2 = intervals[index+1];
                int start2 = interval2[0];
                int end2 = interval2[1];

                if(end >= start2) {
                    // merge possible so continue with other parts
                    index++;                    
                    end = Math.max(end,end2);
                }else {
                    break;
                }
            }

            List<Integer> list = new ArrayList<>();
            list.add(start);
            list.add(end);
            res.add(list);

            index++;
        }


        int[][] mergedIntervals = new int[res.size()][2];

        index = 0;
        for(List<Integer> list : res) {
            int[] interval = new int[2];
            interval[0] = list.get(0);
            interval[1] = list.get(1);
            mergedIntervals[index++] = interval; 
        }

        return mergedIntervals;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna