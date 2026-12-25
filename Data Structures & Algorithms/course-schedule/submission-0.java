class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] prerequisite: prerequisites) {
            if(!graph.containsKey(prerequisite[1])) {
                graph.put(prerequisite[1], new ArrayList<>());
            }
            graph.get(prerequisite[1]).add(prerequisite[0]);
        }
        // System.out.println(graph);
        HashSet<Integer> visited = new HashSet<>();
        HashSet<Integer> visiting = new HashSet<>();
        for(int i =0; i<numCourses; i++) {
            if(visited.contains(i)) {
                continue;
            }
            if(!dfs(i, graph, visited, visiting)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int node, HashMap<Integer, List<Integer>> graph, 
    HashSet<Integer> visited, HashSet<Integer> visiting) {
        if(graph.get(node) == null) {
            return true;
        }
        if(visiting.contains(node)) {
            return false;
        }
        if(visited.contains(node)) {
            return true;
        }
        visiting.add(node);
        visited.add(node);
        for(int child: graph.get(node)) {
            if(!dfs(child, graph, visited, visiting)){
                return false;
            }
        }
        visiting.remove(node);
        return true;
    }
}
