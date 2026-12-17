package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 355 · 设计推特 / Design Twitter · Medium
 * 配套笔记  ../LT_0355_堆与TopK_设计推特.md
 * 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10。
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #668
 * https://leetcode.cn/problems/design-twitter/
 * 堆、哈希计数
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/355.%20Design%20Twitter
 */
public class LT0355DesignTwitter {
    /**
     * 解法 1 · 堆、哈希计数
     * 时间 O(n + klog k), 其中 n = ／tweets／ and k = min(10, ／tweets／))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/355.%20Design%20Twitter
     */
    public static class Method1 {
        public static class Tweet {
          public int id;
          public int time;
          public Tweet next = null;
          public Tweet(int id, int time) {
            this.id = id;
            this.time = time;
          }
        }

        public static class User {
          private int id;
          public Set<Integer> followeeIds = new HashSet<>();
          public Tweet tweetHead = null;

          public User(int id) {
            this.id = id;
            follow(id);
          }

          public void follow(int followeeId) {
            // 样例 1 中，观察本行执行后 followeeIds 的变化（节选）  [1] → [1] → [2] → [1,2]。
            followeeIds.add(followeeId);
          }

          public void unfollow(int followeeId) {
            followeeIds.remove(followeeId);
          }

          public void post(int tweetId, int time) {
            final Tweet oldTweetHead = tweetHead;
            tweetHead = new Tweet(tweetId, time);
            tweetHead.next = oldTweetHead;
          }
        }

        public static class Twitter {
          /** Compose a new tweet. */
          public void postTweet(int userId, int tweetId) {
            users.putIfAbsent(userId, new User(userId));
            users.get(userId).post(tweetId, time++);
          }

          /**
           * Retrieve the 10 most recent tweet ids in the user's news feed. Each item in
           * the news feed must be posted by users who the user followed or by the user
           * herself. Tweets must be ordered from most recent to least recent.
           */
          public List<Integer> getNewsFeed(int userId) {
            if (!users.containsKey(userId))
              return new ArrayList<>();

            List<Integer> newsFeed = new ArrayList<>();
            Queue<Tweet> maxHeap =
                new PriorityQueue<>(Comparator.comparingInt((Tweet tweet) -> - tweet.time));

            for (final int followeeId : users.get(userId).followeeIds) {
              Tweet tweetHead = users.get(followeeId).tweetHead;
              if (tweetHead != null)
                maxHeap.offer(tweetHead);
            }

            int count = 0;
            while (!maxHeap.isEmpty() && count++ < 10) {
              Tweet tweet = maxHeap.poll();
              newsFeed.add(tweet.id);
              if (tweet.next != null)
                maxHeap.offer(tweet.next);
            }

            return newsFeed;
          }

          /**
           * Follower follows a followee.
           * If the operation is invalid, it should be a no-op.
           */
          public void follow(int followerId, int followeeId) {
            if (followerId == followeeId)
              return;
            users.putIfAbsent(followerId, new User(followerId));
            users.putIfAbsent(followeeId, new User(followeeId));
            users.get(followerId).follow(followeeId);
          }

          /**
           * Follower unfollows a followee.
           * If the operation is invalid, it should be a no-op.
           */
          public void unfollow(int followerId, int followeeId) {
            if (followerId == followeeId)
              return;
            if (users.containsKey(followerId) && users.containsKey(followeeId))
              users.get(followerId).unfollow(followeeId);
          }

          private int time = 0;
          private Map<Integer, User> users = new HashMap<>(); // {userId: User}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(355, new Class<?>[]{Method1.Twitter.class}, CASES);
    }

    private static final String CASES = "{\"id\":355,\"name\":\"Twitter\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Twitter\",\"postTweet\",\"getNewsFeed\",\"follow\",\"postTweet\",\"getNewsFeed\",\"unfollow\",\"getNewsFeed\"],[[],[1,5],[1],[1,2],[2,6],[1],[1,2],[1]]],\"expected\":[null,null,[5],null,null,[6,5],null,[5]]}]}";
}
