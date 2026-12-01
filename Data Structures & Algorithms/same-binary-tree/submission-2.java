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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return iterate(p, q);
    }

    private boolean dfs(TreeNode p, TreeNode q) {
        if(p == null) return q == null;
        if(q == null) return p == null;
        return p.val == q.val && dfs(p.left, q.left) && dfs(p.right, q.right);
    }

    private boolean iterate(TreeNode p, TreeNode q) {
        if(p == null) return q == null;
        if(q == null) return p == null;
        Stack<TreeNode> pStack = new Stack<>();
        pStack.push(p);
        Stack<TreeNode> qStack = new Stack<>();
        qStack.push(q);
        while(!pStack.isEmpty() && !qStack.isEmpty()) {
            TreeNode pNode = pStack.pop();
            TreeNode qNode = qStack.pop();
            if(pNode == null) 
                if (qNode != null) return false;
            if(qNode == null) 
                if (pNode != null) return false;
            if(qNode == null && pNode == null) continue;
            if(pNode.val != qNode.val) return false;
                pStack.push(pNode.left);
                pStack.push(pNode.right);
                qStack.push(qNode.left);
                qStack.push(qNode.right);
        }
        return pStack.isEmpty() && qStack.isEmpty();
    }

}
