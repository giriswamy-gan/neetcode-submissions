class Twitter {
    Map<Integer, List<int[]>> tweetMap;
    Map<Integer, Set<Integer>> followeeMap;
    int timeStamp;

    public Twitter() {
        tweetMap = new HashMap<>();
        followeeMap = new HashMap<>();
        timeStamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new int[]{timeStamp++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        followeeMap.putIfAbsent(userId, new HashSet<>());
        followeeMap.get(userId).add(userId);
        for(int follower : followeeMap.get(userId)) {
            if(!tweetMap.containsKey(follower)) continue;

            List<int[]> tweetList = tweetMap.get(follower);
            int idx = tweetList.size() - 1;
            pq.add(new int[]{tweetList.get(idx)[0], idx, tweetList.get(idx)[1], follower});
        }

        List<Integer> feed = new ArrayList<>();
        for(int i = 0; i < 10 && !pq.isEmpty(); ++i) {
            int[] tweet = pq.poll();
            feed.add(tweet[2]);
            int idx = tweet[1];

            if(--idx >= 0) {
                List<int[]> tweetList = tweetMap.get(tweet[3]);
                pq.add(new int[]{tweetList.get(idx)[0], idx, tweetList.get(idx)[1], tweet[3]});
            }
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
