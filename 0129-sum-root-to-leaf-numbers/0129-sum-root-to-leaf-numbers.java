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

    private int total;

    public int sumNumbers(TreeNode root) {
            
        total = 0;

        if(root == null) return total;

        int current = 0;

        dfs(root,current);

        return total;
    }

    public void dfs(TreeNode node, int current) {

        if(node == null) return;

        current *= 10;

        current += node.val;

        if(node.left == null && node.right == null){
            total += current;
            return;
        }  

        dfs(node.left,current);
        dfs(node.right,current);

    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna