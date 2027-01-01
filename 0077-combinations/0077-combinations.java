class Solution {
    public List<List<Integer>> combine(int n, int k) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        backtrack(res,list,n,k,1);    

        return res;

    }

    public void backtrack(List<List<Integer>> res, List<Integer> list, int n , int k , int start){

        if(list.size() == k){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i = start;i<=n;i++){
            list.add(i);
            backtrack(res,list,n,k,i+1);
            list.remove(list.size()-1);
        }

    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna