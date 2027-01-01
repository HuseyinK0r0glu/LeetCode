class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        backtrack(res,list,candidates,target,0,0);    

        return res;
    }

    public void backtrack(List<List<Integer>> res, List<Integer> list, int[] candidates, int target,int sum,int start){

        if(sum > target) return;

        if(sum == target){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i = start;i<candidates.length;i++){
            int candidate = candidates[i];
            list.add(candidate);
            backtrack(res,list,candidates,target,sum + candidate,i);
            list.remove(list.size()-1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna