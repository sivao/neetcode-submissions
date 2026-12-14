class Twitter {

    // what is the range of users?
    // what is the range of tweet ids?
    // test cases:
    // 1) input: post(1,1), get(1) : [1], follow(1, 2), post(2,2), get(1): [2,1], unfllow(1,2), get(1): [1], unfollow(1,3): do nothing.
    // solution approaches:
    // map for user actions. key is user id and value is node(followees, posts)
    // postTweet: O(1)
    // getNewsFeed: O(500 * T * KLogK) T = number of tweets posted, K tweets to be returned.
    // follow: O(1)
    // unfollow: O(1)
    Map<Integer, User> userMap;
    int timestamp = 0;
    private static final int POSTS_CAP = 10;
    public Twitter() {
        userMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        User user = userMap.get(userId);
        if(user == null) {
            user = new User();
            userMap.put(userId, user);
        }
        Tweet tweet = new Tweet(tweetId, timestamp++);
        user.tweets.add(tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        User user = userMap.get(userId);
        if(user == null) return res;
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.timestamp, b.timestamp));
        List<Tweet> tweets = user.tweets;
        for(int i=tweets.size()-1; i>=0; --i) {
            if(pq.size() == POSTS_CAP) break;
            pq.add(tweets.get(i));
        }
        for(Integer followee: user.followees) {
            User followeeUser = userMap.get(followee);
            tweets = followeeUser.tweets;
            for(int i=tweets.size()-1; i>=0; --i) {
                if (pq.size() == POSTS_CAP && pq.peek().timestamp >= tweets.get(i).timestamp) {
                    break;
                }
                pq.add(tweets.get(i));
                if(pq.size() > POSTS_CAP) {
                    pq.remove();
                }
            }
        }
        while(!pq.isEmpty()) {
            res.add(pq.remove().id);
        }
        Collections.reverse(res);
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId) return;
        User user = userMap.get(followerId);
        if(user == null) {
            user = new User();
            userMap.put(followerId, user);
        }
        User followeeUser = userMap.get(followeeId);
        if(followeeUser == null) {
            followeeUser = new User();
            userMap.put(followeeId, followeeUser);
        }
        user.followees.add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId == followeeId) return;
        User user = userMap.get(followerId);
        if(user == null) return;
        user.followees.remove(followeeId);
    }
}

class User {
    Set<Integer> followees = new HashSet<>();
    List<Tweet> tweets = new ArrayList<>();
}

class Tweet {
    int id;
    int timestamp;
    Tweet(int id, int timestamp) {
        this.id = id;
        this.timestamp = timestamp;
    }
}
