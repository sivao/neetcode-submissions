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
    public List<Integer> rightSideView(TreeNode root) {
        // return bfs(root);
        List<Integer> res = new ArrayList<>();
        dfs(res, root, 0);
        return res;
    }

    private void dfs(List<Integer> res, TreeNode root, int level) {
        if(root == null) return;
        if(res.size() == level) {
            res.add(root.val);
        }
        dfs(res, root.right, level+1);
        dfs(res, root.left, level+1);
    }

    private List<Integer> bfs(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while(!queue.isEmpty()) {
            int size = queue.size();
            boolean isElementAdded = false;
            while(size != 0) {
                TreeNode node = queue.remove();
                if(!isElementAdded) {
                    res.add(node.val);
                    isElementAdded = true;
                }
                if(node.right != null) queue.add(node.right);
                if(node.left != null) queue.add(node.left);
                --size;
            }
        }
        return res;
    }
}
