class Tweet {
    int id;
    int time;

    public Tweet(int id, int time) {
        this.id = id;
        this.time = time;
    }
}

class User {
    int userId;
    List<Integer> following = new ArrayList<>();
    List<Tweet> tweets = new ArrayList<>();

    public User(int userId) {
        this.userId = userId;
    }

    public void follow(int followeeId) {
        if (!following.contains(followeeId))
            this.following.add(followeeId);
    }

    public void unfollow(int followeeId) {
        for (int i = 0; i < following.size(); ++i) {
            if (following.get(i) == followeeId) {
                following.remove(i);
            }
        }
    }
}

class Twitter {
    int time;
    Map<Integer, User> users;

    public Twitter() {
        time = 0;
        users = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId, ++time);

        if (!users.containsKey(userId)) {
            User newUser = new User(userId);
            users.put(userId, newUser);
        }

        User tweeter = users.get(userId);
        tweeter.tweets.add(newTweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        if (!users.containsKey(userId)) {
            User newUser = new User(userId);
            users.put(userId, newUser);
        }

        User user = users.get(userId);

        for (Tweet tweet : user.tweets) {
            pq.offer(new int[]{tweet.id, tweet.time});
        }

        for (int followeeId : user.following) {
            User followee = users.get(followeeId);

            for (Tweet tweet : followee.tweets) {
                pq.offer(new int[]{tweet.id, tweet.time});
            }
        }

        List<Integer> timeline = new ArrayList<>();
        int i = 0;
        while(i < 10 && !pq.isEmpty()) {
            timeline.add(pq.poll()[0]);
            ++i;
        }

        return timeline;
    }
    
    public void follow(int followerId, int followeeId) {
        if (!users.containsKey(followerId)) {
            User follower = new User(followerId);
            users.put(followerId, follower);
        }

        if (!users.containsKey(followeeId)) {
            User followee = new User(followeeId);
            users.put(followeeId, followee);
        }

        User follower = users.get(followerId);
        follower.follow(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (!users.containsKey(followerId)) {
            User follower = new User(followerId);
            users.put(followerId, follower);
        }

        if (!users.containsKey(followeeId)) {
            User followee = new User(followeeId);
            users.put(followeeId, followee);
        }

        User follower = users.get(followerId);
        follower.unfollow(followeeId);
    }
}
