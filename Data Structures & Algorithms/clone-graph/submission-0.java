/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        // what is the size of graph?
        // what is the node structure?
        // what is the value range?
        // TC: O(V+E), SC:O(V)
        if(node == null) {
            return null;
        }
        Map<Node, Node> clone = new HashMap<>();
        LinkedList<Node> queue = new LinkedList<>();
        clone.put(node, new Node(node.val));//{{1,1'}}
        queue.add(node);
        while(!queue.isEmpty()) {
            Node cur = queue.remove();//2
            for(Node neighbor: cur.neighbors) {//[1,3] -> 3
                if(clone.containsKey(neighbor)) {
                    clone.get(cur).neighbors.add(clone.get(neighbor));//2' -> 3'
                    continue;//
                }
                Node copyNeighbor = new Node(neighbor.val);//3'
                Node curCopyNode = clone.get(cur);//2'
                curCopyNode.neighbors.add(copyNeighbor);//2' -> 3'
                queue.add(neighbor);//3
                clone.put(neighbor, copyNeighbor);//{{1,1'},{2,2'}, {3,3'}}
            }
        }
        return clone.get(node);
    }
}