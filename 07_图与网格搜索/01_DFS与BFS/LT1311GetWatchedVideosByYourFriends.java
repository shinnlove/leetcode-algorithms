package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.List;
import java.util.PriorityQueue;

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
 * LeetCode 1311 · 获取你好友已观看的视频 / Get Watched Videos by Your Friends · Medium
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1492
 * https://leetcode.cn/problems/get-watched-videos-by-your-friends/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
 */
public class LT1311GetWatchedVideosByYourFriends {
    public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        return new Method1.Solution().watchedVideosByFriends(watchedVideos, friends, id, level);
    }

    /**
     * 解法 1 · BFS
     * 需要恰好 $level$ 跳的好友所看视频，并按出现次数、名称排序。沿好友关系盲目深搜难以卡在精确层数，也容易重复访问。从 $id$ 做 $level$ 轮广度优先，第 $level$ 轮结束时队列里恰为该层好友。 再用计数表统计这些人所看视频，按 $(cnt[v], v)$ 排序后输出名称。访问集合避免同一人进入多层。
     * 时间复杂度 O(n + m + v log v)，空间复杂度 O(n + v)。其中 n 和 m 分别是数组 watchedVideos 和 friends 的长度，而 v 是所有好友观看的视频数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> watchedVideosByFriends(
                List<List<String>> watchedVideos, int[][] friends, int id, int level) {
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(id);
                int n = friends.length;
                boolean[] vis = new boolean[n];
                vis[id] = true;
                while (level-- > 0) {
                    for (int k = q.size(); k > 0; --k) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        int i = q.poll();
                        for (int j : friends[i]) {
                            if (!vis[j]) {
                                vis[j] = true;
                                q.offer(j);
                            }
                        }
                    }
                }
                Map<String, Integer> cnt = new HashMap<>();
                for (int i : q) {
                    for (var v : watchedVideos.get(i)) {
                        cnt.merge(v, 1, Integer::sum);
                    }
                }
                List<String> ans = new ArrayList<>(cnt.keySet());
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                ans.sort((a, b) -> {
                    int x = cnt.get(a), y = cnt.get(b);
                    return x == y ? a.compareTo(b) : Integer.compare(x, y);
                });
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1311_get_watched_videos_by_your_friends/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            static class VideoCount {
                String v;
                int count;

                VideoCount(String v, int count) {
                    this.v = v;
                    this.count = count;
                }

                @Override
                public String toString() {
                    return this.v + " " + this.count;
                }
            }

            public List<String> watchedVideosByFriends(
                    List<List<String>> watchedVideos, int[][] friends, int id, int level) {
                boolean[] visited = new boolean[watchedVideos.size()];
                Queue<Integer> queue = new LinkedList<>();
                queue.add(id);
                visited[id] = true;
                int currLevel = 0;
                while (!queue.isEmpty()) {
                    int size = queue.size();
                    while (size-- > 0) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        int node = queue.poll();
                        int[] nei = friends[node];
                        for (int i : nei) {
                            if (!visited[i]) {
                                queue.add(i);
                                visited[i] = true;
                            }
                        }
                    }
                    currLevel++;
                    if (currLevel == level) {
                        break;
                    }
                }
                Map<String, VideoCount> map = new HashMap<>();
                while (!queue.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    Integer f = queue.poll();
                    List<String> watchedVideo = watchedVideos.get(f);
                    for (String video : watchedVideo) {
                        map.putIfAbsent(video, new VideoCount(video, 0));
                        map.get(video).count++;
                    }
                }
                PriorityQueue<VideoCount> pq =
                        new PriorityQueue<>(
                                (v1, v2) ->
                                        (v1.count == v2.count)
                                                ? v1.v.compareTo(v2.v)
                                                : v1.count - v2.count);
                for (Map.Entry<String, VideoCount> key : map.entrySet()) {
                    pq.add(key.getValue());
                }
                List<String> res = new ArrayList<>();
                while (!pq.isEmpty()) {
                    res.add(pq.poll().v);
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索、排序、哈希计数
     * 代码使用显式栈。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1311.%20Get%20Watched%20Videos%20by%20Your%20Friends
     */
    public static class Method3 {
        public static class Solution {
          public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends,
                                                     int id, int level) {
            Queue<Integer> q = new ArrayDeque<>(List.of(id));
            boolean[] seen = new boolean[friends.length];
            seen[id] = true;
            Map<String, Integer> count = new HashMap<>();

            for (int i = 0; i < level; ++i)
              for (int sz = q.size(); sz > 0; --sz) {
                for (final int friend : friends[q.peek()])
                  if (!seen[friend]) {
                    seen[friend] = true;
                    q.offer(friend);
                  }
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                q.poll();
              }

            for (final int friend : q)
              for (final String video : watchedVideos.get(friend))
                count.merge(video, 1, Integer::sum);

            List<String> ans = new ArrayList<>(count.keySet());
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            ans.sort((a, b)
                         -> count.get(a).equals(count.get(b)) ? a.compareTo(b)
                                                              : count.get(a).compareTo(count.get(b)));
            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1311, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1311,\"name\":\"watchedVideosByFriends\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"A\",\"B\"],[\"C\"],[\"B\",\"C\"],[\"D\"]],[[1,2],[0,3],[0,3],[1,2]],0,1],\"expected\":[\"B\",\"C\"]},{\"inputs\":[[[\"A\",\"B\"],[\"C\"],[\"B\",\"C\"],[\"D\"]],[[1,2],[0,3],[0,3],[1,2]],0,2],\"expected\":[\"D\"]}]}";
}
