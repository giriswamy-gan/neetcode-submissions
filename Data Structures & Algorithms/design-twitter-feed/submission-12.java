class Twitter {
    Map<Integer, Map<Integer, Integer>> tweetMap;
    Map<Integer, Set<Integer>> followeeMap;
    int timeStamp;

    public Twitter() {
        tweetMap = new HashMap<>();
        followeeMap = new HashMap<>();
        timeStamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new HashMap<>());
        tweetMap.get(userId).put(timeStamp++, tweetId);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        followeeMap.putIfAbsent(userId, new HashSet<>());
        followeeMap.get(userId).add(userId);
        for(int follower : followeeMap.get(userId)) {
            if(!tweetMap.containsKey(follower)) continue;
            for(Map.Entry<Integer, Integer> tweet : tweetMap.get(follower).entrySet()) {
                pq.add(new int[]{tweet.getKey(), tweet.getValue()});
            }
        }

        List<Integer> feed = new ArrayList<>();
        for(int i = 0; i < 10 && !pq.isEmpty(); ++i) {
            feed.add(pq.poll()[1]);
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        followeeMap.putIfAbsent(followerId, new HashSet<>());
        followeeMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!followeeMap.containsKey(followerId)) return;
        followeeMap.get(followerId).remove(followeeId);
    }
}
