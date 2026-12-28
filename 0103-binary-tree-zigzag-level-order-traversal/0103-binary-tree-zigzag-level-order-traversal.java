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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> res = new ArrayList<>();

        if(root == null) return res;

        Deque<TreeNode> q = new ArrayDeque<>();
        q.add(root);

        boolean reverse = false;

        while(!q.isEmpty()){

            List<Integer> level = new ArrayList<>();
            int size = q.size();

            for(int i = 0;i<size;i++){
                TreeNode node = q.poll();
                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
                level.add(node.val);
            }

            if(reverse){
                int l = 0;
                int r = level.size()-1;
                while(l < r){
                    int swap = level.get(l);
                    level.set(l,level.get(r));
                    level.set(r,swap);
                    l++;
                    r--;
                }
            }

            reverse = !reverse;

            res.add(level);

        }


        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna