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

    int[] preorder;
    Map<Integer, Integer> inorderIdxMap;
    int preorderIdx;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // what would be the length of the pre order and inorder?
        // what is the range of the value of the nodes?
        // test cases:
        // 1) preorder: [1,2,3], inorder: [2,1,3], output: 1,2,3
        // 2) preorder: [1,3], inorder: [1,3], output: 1,null,3
        // edge cases:
        // 3) preorder: [1,3,4], inorder: [1,3], output: null
        // 3) preorder: [1,3,4], inorder: [1,3,4,5], output: null
        // 3) preorder: null, inorder: [1,3,4,5], output: null
        // 3) preorder: [1,3,4,5], inorder: null, output: null
        // solution approaches:
        // 1) dfs: TC: O(N), SC:O(N)
        if(preorder == null || inorder == null || preorder.length == 0 || inorder.length == 0 || preorder.length != inorder.length) return null;
        this.preorder = preorder;
        preorderIdx = 0;
        inorderIdxMap = new HashMap<>();
        for(int i=0;i<inorder.length; ++i) {
            inorderIdxMap.put(inorder[i], i);
        }
        return dfs(0, preorder.length-1);
    }

    private TreeNode dfs(int l, int r) {
        if(l > r) return null;
        int root = preorder[preorderIdx++];
        int inorderIdx = inorderIdxMap.get(root);
        TreeNode node = new TreeNode(root);
        node.left = dfs(l, inorderIdx-1);
        node.right = dfs(inorderIdx+1, r);
        return node;
    }
}
