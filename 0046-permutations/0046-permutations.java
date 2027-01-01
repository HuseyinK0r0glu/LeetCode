class Solution {
    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        backtrack(nums,set,list,res);

        return res;

    }

    public void backtrack(int[] nums,Set<Integer> set ,List<Integer> list, List<List<Integer>> res){

        if(list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i = 0;i<nums.length;i++){
            if(!set.contains(i)){
                list.add(nums[i]);
                set.add(i);
                backtrack(nums,set,list,res);
                set.remove(i);
                list.remove(list.size()-1);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna