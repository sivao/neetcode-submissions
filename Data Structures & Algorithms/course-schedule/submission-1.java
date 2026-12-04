class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // does all the courses covered in pre requisites?
        // is there a possibility of loop?
        // what is the range of number of courses?
        // range of pre requisites entries?
        // assuming pre requisites contain a course between o and numCourses-1.
        // what is the output value?
        // what is the size of prerequisite entry? only one pre requisite for one course?
        // does all pre requisites unique?

        // test cases:
        // 1) input: [[1,0]], n=2; output: true
        // 2) input: [[1,0]], n=3; output: true
        // 3) input: [[]], n=0; output: true
        // 4) input: [[1,0], [0,2], [2,1]], n=0; output: false (0->1 2->0 1->2)

        // dfs: TC: O(V+E), SC:O(V+E)
        // 
        if(numCourses <= 0 || prerequisites == null || prerequisites.length == 0) return true;
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int[] edge: prerequisites) {
            adjList.computeIfAbsent(edge[1], e -> new ArrayList<>()).add(edge[0]);
        }
        int[] taken = new int[numCourses];
        for(int i=0; i<numCourses; ++i) {
            if(!dfs(adjList, i, taken)) return false;
            // Arrays.fill(taken, 0);
        }
        return true;
    }

    private boolean dfs(Map<Integer, List<Integer>> adjList, int nextCourse, int[] taken) {
        if(!adjList.containsKey(nextCourse) || taken[nextCourse] == 2) return true;
        if(taken[nextCourse] == 1) return false;
        taken[nextCourse] = 1;
        for(int course: adjList.get(nextCourse)) {
            if(!dfs(adjList, course, taken)) return false;
        }
        taken[nextCourse] = 2;
        return true;
    }
}
