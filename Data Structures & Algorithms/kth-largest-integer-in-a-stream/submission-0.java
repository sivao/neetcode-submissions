class KthLargest {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for(int num: nums)
            add(num);    
    }
    
    // TC: O(1), SC: O(K)
    public int add(int val) {
        pq.add(val);
        if(pq.size() > k)
            pq.remove();
        return pq.peek();
    }
}
