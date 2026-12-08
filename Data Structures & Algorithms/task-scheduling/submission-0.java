class Solution {
    public int leastInterval(char[] tasks, int n) {
        // what is the length of tasks? 1 < length < 10^5
        // test cases:
        // XXYY, n=2
        // X=2, y=2
        // XY XY

        // A A A B C, n=3
        // ABC A   A
        // edge cases:
        // if no tasks, return 0.
        // solution:
        // priority queue: TC: O(NlogN), SC: O(N)
        if(tasks == null || tasks.length == 0) return 0;
        Map<Character, Integer> count = new HashMap<>();
        for(char task: tasks) {
            count.put(task, count.getOrDefault(task, 0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        pq.addAll(count.values());
        int res = 0;
        while(!pq.isEmpty()) {
            int cooldownPeriod = Math.min(n+1, pq.size());
            // min(3,2) => 2
            List<Integer> list = new ArrayList<>();
            for(int i=0; i<cooldownPeriod; ++i) {
                list.add(pq.remove());
            }
            for(Integer taskCount: list) {
                if(taskCount > 1)
                    pq.add(taskCount-1);
            }
            res = res + (pq.isEmpty() ? list.size() : n + 1);
        }
        return res;
    }
}
