class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand == null) return false;
        if(hand.length == 0) return groupSize == 0;
        if(hand.length % groupSize != 0) return false;

        Map<Integer, Integer> counts = new HashMap<>();
        for(int h: hand) {
            counts.put(h, counts.getOrDefault(h, 0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.addAll(counts.keySet());
        while(!pq.isEmpty()) {
            int groupStart = pq.remove();//1,2,3,4,5
            List<Integer> group = new ArrayList<>();
            group.add(groupStart);//[1]
            for(int i=1; i<groupSize; ++i) {//i=1
                if(pq.isEmpty()) return false;
                int card = pq.remove();//2
                if(card != groupStart + i) return false;//
                group.add(card);
            }
            for(int card: group) {
                int cardCount = counts.get(card);
                if(cardCount > 1) {
                    counts.put(card, cardCount -1);
                    pq.add(card);
                } else {
                    counts.remove(card);
                }
            }
        }
        return true;
    }
}
