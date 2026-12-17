package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1244 · 力扣排行榜 / Design A Leaderboard · Medium
 * 配套笔记  ../LT_1244_数据结构设计_力扣排行榜.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1539
 * https://leetcode.cn/problems/design-a-leaderboard/
 * 哈希表 + 有序列表、堆 for top-K、Using a TreeMap / SortedMap
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
 */
public class LT1244DesignALeaderboard {
    /**
     * 解法 1 · 哈希表 + 有序列表
     * 需要按选手改分、重置，并求和最高的 $K$ 个分数。调用次数 $1000$，线性扫全部选手偏慢。哈希表按 $playerId$ 存当前分，有序表按分数维护多重集合。 加分时先删旧分再插入新分；重置对称删除； $top(K)$ 取有序表末尾 $K$ 项求和。哈希给出 $O(1)$ 定位，有序表给出对数更新与有序后缀。
     * 当调用 addScore 函数时，我们先判断参赛者是否在哈希表 d 中，如果不在，我们将其分数加入有序列表 rank 中，否则我们先将其分数从有序列表 rank 中删除，再将其分数加入有序列表 rank 中，最后更新哈希表 d 中的分数。时间复杂度 O(log n)。 当调用 top 函数时，我们直接返回有序列表 rank 中前 K 个元素的和。时间复杂度 O(K log n)。 当调用 reset 函数时，我们先移除哈希表 d 中的参赛者，再将其分数从有序列表 rank 中移除。时间复杂度 O(log n)。 空间复杂度 O(n)。其中 n 为参赛者的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
     */
    public static class Method1 {
        public static class Leaderboard {
            private Map<Integer, Integer> d = new HashMap<>();
            private TreeMap<Integer, Integer> rank = new TreeMap<>((a, b) -> b - a);

            public Leaderboard() {
            }

            public void addScore(int playerId, int score) {
                // 1. 样例 1 中，观察本行执行后 d 的变化（节选）  {1:73} → {1:73,2:56} → {1:73,2:56,3:39} → {1:73,2:56,3:39,4:51}。
                d.merge(playerId, score, Integer::sum);
                int newScore = d.get(playerId);
                if (newScore != score) {
                    rank.merge(newScore - score, -1, Integer::sum);
                }
                // 2. rank 用 newScore 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                rank.merge(newScore, 1, Integer::sum);
            }

            public int top(int K) {
                int ans = 0;
                for (var e : rank.entrySet()) {
                    int score = e.getKey(), cnt = e.getValue();
                    // 3. cnt 是滚动维护的历史最小值。新候选 K 不能改进时保留原值。
                    cnt = Math.min(cnt, K);
                    ans += score * cnt;
                    K -= cnt;
                    if (K == 0) {
                        break;
                    }
                }
                return ans;
            }

            public void reset(int playerId) {
                int score = d.remove(playerId);
                if (rank.merge(score, -1, Integer::sum) == 0) {
                    rank.remove(score);
                }
            }
        }

        /**
         * Your Leaderboard object will be instantiated and called as such:
         * Leaderboard obj = new Leaderboard();
         * obj.addScore(playerId,score);
         * int param_2 = obj.top(K);
         * obj.reset(playerId);
         */
    }

    /**
     * 解法 2 · 堆 for top-K
     * Instead of sorting all `N` scores, we can use a min-heap of size `K` to find the top `K` scores more efficiently. As we iterate through all scores, we maintain a heap containing the `K` largest scores seen so far. When the heap exceeds size `K`, we remove the smallest element. After processing all scores, the heap contains exactly the top `K` scores, and we sum them up.
     * 时间: 空间: O(N + K)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
     */
    public static class Method2 {
        public static class Leaderboard {

            private HashMap<Integer, Integer> scores;

            public Leaderboard() {
                this.scores = new HashMap<Integer, Integer>();
            }

            public void addScore(int playerId, int score) {

                if (!this.scores.containsKey(playerId)) {
                    this.scores.put(playerId, 0);
                }

                this.scores.put(playerId, this.scores.get(playerId) + score);
            }

            public int top(int K) {

                // A min-heap in java containing entries of a hash map. Note that we have to provide
                // a comparator of our own to make sure we get the ordering right of these objects.
                PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

                for (Map.Entry<Integer, Integer> entry : this.scores.entrySet()) {
                    heap.offer(entry);
                    // 1. 边界自测  令 heap.size() 恰好等于 K，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (heap.size() > K) {
                        heap.poll();
                    }
                }

                int total = 0;
                Iterator value = heap.iterator();
                while (value.hasNext()) {
                    // 2. 样例 1 中，观察本行执行后 total 的变化（节选）  73 → 39 → 90 → 141。
                    total += ((Map.Entry<Integer, Integer>)value.next()).getValue();
                }

                return total;
            }

            public void reset(int playerId) {
                this.scores.put(playerId, 0);
            }
        }
    }

    /**
     * 解法 3 · Using a TreeMap / SortedMap
     * A `TreeMap` (or sorted dictionary) keeps scores in sorted order, allowing us to iterate from highest to lowest efficiently. The key insight is to track how many players share each score rather than storing individual player entries. When a score changes, we decrement the count for the old score and increment for the new one. For `top(K)`, we iterate through scores in descending order, accumulating until we reach `K` players.
     * 时间: 空间: O(N) used by the `scores` dictionary. Also, if you obtain all the key-value pairs in a new list in the `top` function, then an additional O(N) would be used.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
     */
    public static class Method3 {
        public static class Leaderboard {

            Map<Integer, Integer> scores;
            TreeMap<Integer, Integer> sortedScores;

            public Leaderboard() {
                this.scores = new HashMap<Integer, Integer>();
                this.sortedScores = new TreeMap<>(Collections.reverseOrder());
            }

            public void addScore(int playerId, int score) {

                // The scores dictionary simply contains the mapping from the
                // playerId to their score. The sortedScores contain a BST with
                // key as the score and value as the number of players that have
                // that score.
                if (!this.scores.containsKey(playerId)) {
                    this.scores.put(playerId, score);
                    // 1. 查 sortedScores 时，键 score 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    this.sortedScores.put(score, this.sortedScores.getOrDefault(score, 0) + 1);
                } else {

                    // Since the current player's score is changing, we need to
                    // update the sortedScores map to reduce count for the old
                    // score.
                    int preScore = this.scores.get(playerId);
                    int playerCount = this.sortedScores.get(preScore);


                    // If no player has this score, remov it from the tree.
                    if (playerCount == 1) {
                        this.sortedScores.remove(preScore);
                    } else {
                        this.sortedScores.put(preScore, playerCount - 1);
                    }

                    // Updated score
                    int newScore = preScore + score;
                    this.scores.put(playerId, newScore);
                    // 2. 查 sortedScores 时，键 newScore 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    this.sortedScores.put(newScore, this.sortedScores.getOrDefault(newScore, 0) + 1);
                }
            }

            public int top(int K) {

                int count = 0;
                int sum = 0;

                // In-order traversal over the scores in the TreeMap
                for (Map.Entry<Integer, Integer> entry: this.sortedScores.entrySet()) {

                    // Number of players that have this score.
                    int times = entry.getValue();
                    // 3. 样例 1 中，观察本行执行后 key 的变化（节选）  73 → 51 → 39。
                    int key = entry.getKey();

                    for (int i = 0; i < times; i++) {
                        sum += key;
                        count++;

                        // Found top-K scores, break.
                        if (count == K) {
                            break;
                        }
                    }

                    // Found top-K scores, break.
                    if (count == K) {
                        break;
                    }
                }

                return sum;
            }

            public void reset(int playerId) {
                int preScore = this.scores.get(playerId);
                this.sortedScores.put(preScore, this.sortedScores.get(preScore) - 1);
                if (this.sortedScores.get(preScore) == 0) {
                    this.sortedScores.remove(preScore);
                }

                this.scores.remove(playerId);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1244, new Class<?>[]{Method1.Leaderboard.class, Method2.Leaderboard.class, Method3.Leaderboard.class}, CASES);
    }

    private static final String CASES = "{\"id\":1244,\"name\":\"Leaderboard\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Leaderboard\",\"addScore\",\"addScore\",\"addScore\",\"addScore\",\"addScore\",\"top\",\"reset\",\"reset\",\"addScore\",\"top\"],[[],[1,73],[2,56],[3,39],[4,51],[5,4],[1],[1],[2],[2,51],[3]]],\"expected\":[null,null,null,null,null,null,73,null,null,null,141]}]}";
}
