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
    public boolean isValidBST(TreeNode root) {
        // what is the size of the tree?
        // what is the value the tree node holds? is it 32-bit signed int range?
        // what is the structure of the treenode?
        // TreeNode {
        // int value;
        // TreeNode left;
        // TreeNode right;
        // }
        // Is it still BST if root node and left node values are same?
        // test cases:
        // 1) input: [1, 2, 3], output: false
        // 2) input: [2, 1, 3], output: true;
        // 3) input: [2, 2, 3], output: false;
        // 4) input: [], output: true;
        // 5) input: null, output: true;
        if(root == null) return true;
        TreeNode prev = null;
        TreeNode cur = root;
        Stack<TreeNode> stack = new Stack<>();
        while(cur != null || !stack.isEmpty()) {
            while(cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            TreeNode node = stack.pop();
            if(prev != null) {
                if(prev.val >= node.val) return false;
            }
            prev = node;
            if(node.right != null) {
                cur = node.right;
            }
        }
        return true;
    }
}
