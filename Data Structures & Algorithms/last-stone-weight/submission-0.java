class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones == null || stones.length == 0) return 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b-a);
        for(int stone: stones) {
            pq.add(stone);
        }
        while(pq.size() > 1) {
            int stone1 = pq.remove();
            int stone2 = pq.remove();
            if(stone1 != stone2) {
                pq.add(Math.abs(stone1 - stone2));
            }
        }
        return pq.isEmpty() ? 0 : pq.peek();
    }
}
