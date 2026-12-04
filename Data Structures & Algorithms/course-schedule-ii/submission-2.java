class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // what is the range of numCourses?
        // can i assume courses in prerequisites bounded between 0 and numCourses-1?
        // is there a possibility of prerequisites contain duplicates?
        // prerequisite array contains only array of two courses? ex: [1,0]. [0,1,2] is not possible and in that case it will be given like [2,0], [2,1]

        // test cases:
        // 1) input: [[0,1]], n=2 output: [1,0]
        // 2) input: [[0,1], [1,2]], n=3 output: [2,1,0]
        // 3) input: [[0,1], [2,1], [1,0]], n=3 output: []
        // 4) input: [], n=0 output: []
        // 5) input: null, n=0 output: []

        // bfs with indegree TC: O(V+E), SC:O(V+E)
        if(numCourses <= 0 || prerequisites == null) return new int[0];
        int[] indegree = new int[numCourses];
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int[] edge: prerequisites) {
            adjList.computeIfAbsent(edge[1], e -> new ArrayList<>()).add(edge[0]);
            indegree[edge[0]]++;
        }

        LinkedList<Integer> queue = new LinkedList<>();
        for(int i=0; i<indegree.length; ++i) {
            if(indegree[i] == 0) {
                queue.add(i);
            }
        }

        Set<Integer> visited = new HashSet<>();
        int[] order = new int[numCourses];
        int idx = 0;
        while(!queue.isEmpty()) {
            int course = queue.remove();
            visited.add(course);
            order[idx++] = course;
            List<Integer> adjNodes = adjList.get(course);
            if(adjNodes != null) {
                for(int nextCourse: adjNodes) {
                    if(--indegree[nextCourse] == 0) {
                        queue.add(nextCourse);
                    }
                }
            }
        }
        for(int degree: indegree) {
            if(degree != 0) return new int[0];
        }
        // return numCourses == visited.size() ? order : new int[0];
        return order;
    }
}
