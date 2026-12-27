/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    private List<Integer> list;

    public int getMinimumDifference(TreeNode root) {

        list = new ArrayList<>();

        dfs(root);

        int min = Integer.MAX_VALUE;

        for(int i = 0;i<list.size()-1;i++){
            min = Math.min(min,Math.abs(list.get(i+1) - list.get(i)));
        }

        return min;
    }

    public void dfs(TreeNode root) {

        if(root == null) return;

        dfs(root.left);
        list.add(root.val);
        dfs(root.right);

    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna