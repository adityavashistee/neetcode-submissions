class Solution {
    public boolean validTree(int n, int[][] edges) {

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for(int[] edge: edges) {
            if(!map.containsKey(edge[0])) {
                map.put(edge[0], new ArrayList<>());
            }
            if(!map.containsKey(edge[1])) {
                map.put(edge[1], new ArrayList<>());
            }
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
            // System.out.println(map);
        }

        Set<Integer> visited = new HashSet<>();
        // Set<Integer> visiting = new HashSet<>();
        boolean isCyclic = detectCycle(0, visited, -1, map);
        // System.out.println(visited);
        return !isCyclic && visited.size() == n;
    }

    private boolean detectCycle(int node, Set<Integer> visited, int parent, 
    HashMap<Integer, List<Integer>> map) {

        // if(visiting.contains(node)) {
        //     return true;
        // }

        if(visited.contains(node)) {
            return true;
        }

        // visiting.add(node);
        visited.add(node);
        List<Integer> children=map.get(node);
        if(children == null || children.size() == 0) {
            return false;
        }
        for(int child: children) {
            if(child == parent) {
                continue;
            }
            if(detectCycle(child, visited, node, map)) {
                return true;
            }
        }
        // visiting.remove(node);
        visited.add(node);
        return false;
    }

}
