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
    public List<List<Integer>> levelOrder(TreeNode root) {
        // what is the tree node structure?
        // can i assume the node structure as below
        // treenode {
        // int val;
        // treenode left;
        // treenode right;
        // }
        // size of the binary tree?
        // value range? can i assume like -10^5 < val < 10^5
        // shall i return the list of list as output?
        // test cases:
        // 1) [1,2,3,4,5,6,7], output = [[1], [2,3], [4,5,6,7]]
        // 2) [1,2,null,4,5], output = [[1], [2], [4,5]]
        // edge cases: 3) null root return empty arraylist.
        // 4) [1], output = [[1]]

        // solution approaches:
        // 1) DFS: O(N), O(H), H = logN in complete tree, H = N in skewed trees
        // 2) as it is a level order traversal, i will go with queue. I will take root element into the queue at first. remove the elements equal to size of the queue and insert non null left and right tree nodes in each level. TC: O(N), SC:O(W), W ~ N/2 in case of perfect binary tree
        // return bfs(root);
        List<List<Integer>> res = new ArrayList<>();
        dfs(res, root, 0);
        return res;
    }

    private void dfs(List<List<Integer>> res, TreeNode root, int level) {
        if(root == null) return;
        if(res.size() == level) {
            res.add(new ArrayList<>());
        }
        res.get(level).add(root.val);
        dfs(res, root.left, level+1);
        dfs(res, root.right, level+1);
    }

    private List<List<Integer>> bfs(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while(!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            while(size != 0) {
                TreeNode node = queue.remove();
                level.add(node.val);
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
                --size;
            }
            res.add(level);
        }
        return res;
    }
}
