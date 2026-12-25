class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> dag = new HashMap<>();
        int[] indegree = new int[numCourses];

        for(int i = 0; i< numCourses; i++) {
            dag.put(i, new ArrayList<Integer>());
        }

        for(int[] prereq: prerequisites) {
            dag.get(prereq[1]).add(prereq[0]);
            indegree[prereq[0]]++;
        }

        HashSet<Integer> visited = new HashSet<>();

        Queue<Integer> queue = new LinkedList<>();

        for(int i =0; i<numCourses ; i++) {
            if(indegree[i] == 0) {
                queue.add(i);
            }
        }

        while(!queue.isEmpty()) { 
            int node = queue.poll();
            visited.add(node);
            for(int child: dag.get(node)) {
                indegree[child]--;
                if(indegree[child] == 0) {
                    queue.add(child);
                }
            }
        }
        return visited.size() == numCourses;
    }
}