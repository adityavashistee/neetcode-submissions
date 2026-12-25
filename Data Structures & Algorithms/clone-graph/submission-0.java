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
    private HashMap<Node, Node> visited = new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node == null ) {
            return null;
        }

        if(visited.containsKey(node)) {
            return visited.get(node);
        }

        Node curr = new Node(node.val);
        visited.put(node, curr);
        for(Node temp: node.neighbors) {
            Node copyOfNeighbour = cloneGraph(temp);
            if(copyOfNeighbour != null) {
                curr.neighbors.add(copyOfNeighbour);
            } 
        }
        return curr;
    }
}