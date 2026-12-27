class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        // num -> frequency 
        Map<Integer,Integer> map = new HashMap<>();

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.getOrDefault(b,0) - map.getOrDefault(a,0));

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }

        for(int key : map.keySet()){
            pq.add(key);
        }

        int[] res = new int[k];
        int index = 0;

        while(index < k){
            res[index++] = pq.poll();
        }

        return res;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna