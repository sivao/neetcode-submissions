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
        // sol1: generate an array of node values using inorder tree traversal and check if the array is in ascending order? - tc: O(N), sc-O(N+N) ~ O(N)
        // sol2: use inorder traversal and one global variable, check the correctness of BST while traversing. - tc: O(N), sc-O(N)
        // sol3: Iterate the tree using stack and check the correctness of BST while inorder traversal - tc: O(N), sc-O(H)
        return dfs(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean dfs(TreeNode node, int leftBound, int rightBound) {
        if(node == null) return true;
        if(node.val <= leftBound || node.val >= rightBound) return false;
        return dfs(node.left, leftBound, node.val)
            && dfs(node.right, node.val, rightBound);
    }

    private boolean inorder(TreeNode root) {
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
