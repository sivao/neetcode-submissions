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
    public int goodNodes(TreeNode root) {
        // what is the treenode structure? can i assume it as 
        // treeNode {
        // int val;
        // treenode left;
        // treenode right;
        // }
        // what is size of the tree? is it be 1 to 10^4
        // I am assuming tree values be -ve, 0 and +ve?
        // 
        // test cases:
        // 1) 2,1,1,3,null,1,5 then output is 3
        // 2) one node then return 1;
        // 3) null then return 0;
        // 4) [3, 3, 3] → 3

        // solution approaches:
        // 1) pre order dfs - TC: O(N), SC:O(H)
        // 2) pre order iterative dfs - TC: O(N), SC:O(H), H ~ N if tree is skewed
        // 2) pre order bfs - TC: O(N), SC:O(W), W ~ N/2 if tree is perfect tree
        // return dfs(root);
        // return iterativePreOrderDfs(root);
        return bfs(root);
    }

    private int dfs(TreeNode root) {
        return auxDfs(root, Integer.MIN_VALUE);
    }

    private int auxDfs(TreeNode node, int maxSoFar) {
        if(node == null) return 0;
        maxSoFar = Math.max(maxSoFar, node.val);
        return (node.val >= maxSoFar ? 1 : 0) 
            + auxDfs(node.left, maxSoFar)
            + auxDfs(node.right, maxSoFar); 
    }

    private int iterativePreOrderDfs(TreeNode root) {
        int res = 0;
        Deque<Pair<TreeNode, Integer>> stack = new ArrayDeque<>();
        stack.push(new Pair<>(root, Integer.MIN_VALUE));
        while(!stack.isEmpty()) {
            Pair<TreeNode, Integer> pair = stack.pop();
            TreeNode node = pair.getKey();
            int maxSoFar = pair.getValue();
            res += (node.val >= maxSoFar ? 1 : 0);
            maxSoFar = Math.max(node.val, maxSoFar);
            if(node.left != null) stack.push(new Pair<>(node.left, maxSoFar));
            if(node.right != null) stack.push(new Pair<>(node.right, maxSoFar));
        }
        return res;
    }

    private int bfs(TreeNode root) {
        if(root == null) return 0;
        int res = 0;
        Deque<Pair<TreeNode, Integer>> queue = new ArrayDeque<>();
        queue.add(new Pair<>(root, Integer.MIN_VALUE));
        while(!queue.isEmpty()) {
            int size = queue.size();
            while(size > 0) {
                Pair<TreeNode, Integer> pair = queue.remove();
                TreeNode node = pair.getKey();
                int maxSoFar = pair.getValue();
                res += (node.val >= maxSoFar ? 1 : 0);
                maxSoFar = Math.max(node.val, maxSoFar);
                if(node.left != null) queue.add(new Pair<>(node.left, maxSoFar));
                if(node.right != null) queue.add(new Pair<>(node.right, maxSoFar));
                --size;
            }
        }
        return res;
    }
}
