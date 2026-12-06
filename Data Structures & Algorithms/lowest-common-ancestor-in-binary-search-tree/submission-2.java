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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // what is the size of the tree?
        // what is the structure of the treeNode. is it be?
        // TreeNode {
        // int val;
        // TreeNode left;
        // TreeNode right;
        // }
        // what are the input parameters for the problem?
        // test cases;
        // 1) input: [5,3,8,1,4,7,9,null,2], p=4, q=9, output:5
        // 2) input: [5,3,8,1,4,7,9,null,2], p=3, q=8, output:5
        // 3) input: [5,3,8,1,4,7,9,null,2], p=3, q=4, output:3
        // 4) input: null, p=3, q=4, output:null
        // solution approaches;
        // depth fist approach: TC:O(H), SC:O(H)
        // if(root == null || p == null || q == null) return null;
        // dfs(root, p, q);
        return iterative(root, p, q);
    }

    private TreeNode iterative(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null) return null;
        TreeNode cur = root;
        while(cur != null) {
            if(cur.val < p.val && cur.val < q.val) {
                cur = cur.right;
            } else if(cur.val > p.val && cur.val > q.val) {
                cur = cur.left;
            } else {
                return cur;
            }
        }
        return null;
    }

    // TC:O(H), SC: O(H)
    private TreeNode dfs(TreeNode root, TreeNode p, TreeNode q) {
        if(p.val < root.val && q.val < root.val) {
            return dfs(root.left, p, q);
        } else if(root.val < p.val && root.val < q.val) {
            return dfs(root.right, p, q);
        } else {
            return root;
        }
    }
}