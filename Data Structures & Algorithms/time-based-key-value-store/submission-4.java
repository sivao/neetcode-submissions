class TimeMap {

    // how many times set will be called?
    // how many times get will be called?
    // what are the key and value lengths be?
    // what is the range of time stamp?
    // are the set method timestamps increasing?
    // SC: O(N * K) K - no of set calls, N is total uniqueue keys
    private Map<String, List<Entry>> map = new HashMap<>();
    public TimeMap() {
    }
    
    // TC: o(1) amortized
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, e -> new ArrayList<>()).add(new Entry(value, timestamp));
    }
    // alice : [{"happy", "1"}, {"sad": "3"}]
    
    // TC: o(M) for linear search, o(logM) for binary search., M - max length of values of a key
    public String get(String key, int timestamp) {
        List<Entry> values = map.get(key);
        if(values == null) return "";
        int l = 0;
        int r = values.size()-1;
        while(l <= r) {
            int mid = (l + r) / 2;
            Entry temp = values.get(mid);
            if(temp.timestamp == timestamp) return temp.value;
            else if(timestamp < temp.timestamp) {
                r = mid -1;
            } else {
                l = mid + 1;
            }
        }
        l = - l - 1;
        if(l == -1) return "";
        l = -l - 2;
        return values.get(l).value;
    }
}

class Entry {
    String value;
    int timestamp;
    Entry(String value, int timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}