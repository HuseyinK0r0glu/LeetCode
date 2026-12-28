class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i : nums) {
            if(pq.size() < k){
                pq.add(i);
            }else {
                int top = pq.peek();
                if(top <= i){
                    pq.remove();
                    pq.add(i);
                }
            }
        }

        return pq.remove();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna