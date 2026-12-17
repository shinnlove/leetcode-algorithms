package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 127 · 单词接龙 / Word Ladder · Hard
 * 配套笔记  ../LT_0127_图与网格搜索_单词接龙.md
 * 单词每次改一个字符，BFS 求最少变换。
 * 手算样例 1（参数列表 → 参考结果）  ["hit","cog",["hot","dot","dog","lot","log","cog"]] → 5
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #52
 * https://leetcode.cn/problems/word-ladder/
 * BFS、双向 BFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0127.Word%20Ladder/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-ladder.cpp
 */
public class LT0127WordLadder {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        return new Method1.Solution().ladderLength(beginWord, endWord, wordList);
    }

    public int ladderLengthV2(String beginWord, String endWord, List<String> wordList) {
        return new Method2.Solution().ladderLength(beginWord, endWord, wordList);
    }

    public int ladderLengthV3(String beginWord, String endWord, List<String> wordList) {
        return new Method3.Solution().ladderLength(beginWord, endWord, wordList);
    }

    /**
     * 解法 1 · BFS
     * 求最短变换长度，每次只改一个字母且必须在词表中。词表可达 $5000$、词长 $10$，枚举全部路径不可行。无权图的最短路用 BFS：对当前词的每个位置试 $26$ 个字母，命中词表则入队并删除，避免重复入队。 BFS 最小步数模型。本题可以用朴素 BFS，也可以用双向 BFS 优化搜索空间，从而提升效率。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
     * 时间 O(N×Σ×L²)，空间 O(NL)，N 为词数、L 为词长、Σ=26；Java 每次构造/哈希候选字符串包含 O(L) 成本。双向 BFS 降低实际搜索量，不改变最坏上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0127.Word%20Ladder/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int ladderLength(String beginWord, String endWord, List<String> wordList) {
                // 求最短变换长度，每次只改一个字母且必须在词表中。词表可达 5000、词长 10，枚举全部路径不可行。无权图的最短路用 BFS：对当前词的每个位置试 26 个字母，命中词表则入队并删除，避免重复入队。
                Set<String> words = new HashSet<>(wordList);
                Queue<String> q = new ArrayDeque<>();
                q.offer(beginWord);
                int ans = 1;
                while (!q.isEmpty()) {
                    ++ans;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        String s = q.poll();
                        char[] chars = s.toCharArray();
                        for (int j = 0; j < chars.length; ++j) {
                            // 样例 1 中，观察本行执行后 ch 的变化（节选）  h → i → t → h。
                            char ch = chars[j];
                            for (char k = 'a'; k <= 'z'; ++k) {
                                chars[j] = k;
                                String t = new String(chars);
                                if (!words.contains(t)) {
                                    continue;
                                }
                                if (endWord.equals(t)) {
                                    return ans;
                                }
                                q.offer(t);
                                words.remove(t);
                            }
                            chars[j] = ch;
                        }
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 双向 BFS
     * 方法一词表较大时，单向搜索的前沿可能很宽。从起终点同时扩张，每次选更小的一侧扩展，两侧访问集合相交即为最短长度，搜索空间通常更小。 从起点和终点同时广搜，两侧相遇即得到最短转换序列长度。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间 O(N×Σ×L²)，空间 O(NL)，N 为词数、L 为词长、Σ=26；Java 每次构造/哈希候选字符串包含 O(L) 成本。双向 BFS 降低实际搜索量，不改变最坏上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0127.Word%20Ladder/README.md
     */
    public static class Method2 {
        public static class Solution {
            private Set<String> words;

            public int ladderLength(String beginWord, String endWord, List<String> wordList) {
                // 方法一词表较大时，单向搜索的前沿可能很宽。从起终点同时扩张，每次选更小的一侧扩展，两侧访问集合相交即为最短长度，搜索空间通常更小。
                words = new HashSet<>(wordList);
                if (!words.contains(endWord)) {
                    return 0;
                }
                Queue<String> q1 = new ArrayDeque<>();
                Queue<String> q2 = new ArrayDeque<>();
                Map<String, Integer> m1 = new HashMap<>();
                Map<String, Integer> m2 = new HashMap<>();
                q1.offer(beginWord);
                q2.offer(endWord);
                m1.put(beginWord, 0);
                m2.put(endWord, 0);
                while (!q1.isEmpty() && !q2.isEmpty()) {
                    int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
                    if (t != -1) {
                        return t + 1;
                    }
                }
                return 0;
            }

            private int extend(Map<String, Integer> m1, Map<String, Integer> m2, Queue<String> q) {
                // 固定本层节点数量，新入队的节点留到下一层处理。
                for (int i = q.size(); i > 0; --i) {
                    String s = q.poll();
                    // 样例 1 中，观察本行执行后 step 的变化（节选）  0 → 1 → 0 → 2。
                    int step = m1.get(s);
                    char[] chars = s.toCharArray();
                    for (int j = 0; j < chars.length; ++j) {
                        char ch = chars[j];
                        for (char k = 'a'; k <= 'z'; ++k) {
                            chars[j] = k;
                            String t = new String(chars);
                            if (!words.contains(t) || m1.containsKey(t)) {
                                continue;
                            }
                            if (m2.containsKey(t)) {
                                return step + 1 + m2.get(t);
                            }
                            q.offer(t);
                            m1.put(t, step + 1);
                        }
                        chars[j] = ch;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 时间 O(b^d), b is the branch factor of bfs, d is the result depth，空间 O(w * l), w is the number of words, l is the max length of words
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0127.Word%20Ladder/README.md
     */
    public static class Method3 {
        public static class Solution {
            private Set<String> words;

            public int ladderLength(String beginWord, String endWord, List<String> wordList) {
                words = new HashSet<>(wordList);
                if (!words.contains(endWord)) {
                    return 0;
                }
                Queue<String> q1 = new ArrayDeque<>();
                Queue<String> q2 = new ArrayDeque<>();
                Map<String, Integer> m1 = new HashMap<>();
                Map<String, Integer> m2 = new HashMap<>();
                q1.offer(beginWord);
                q2.offer(endWord);
                m1.put(beginWord, 0);
                m2.put(endWord, 0);
                while (!q1.isEmpty() && !q2.isEmpty()) {
                    int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
                    if (t != -1) {
                        return t + 1;
                    }
                }
                return 0;
            }

            private int extend(Map<String, Integer> m1, Map<String, Integer> m2, Queue<String> q) {
                for (int i = q.size(); i > 0; --i) {
                    String s = q.poll();
                    // 样例 1 中，观察本行执行后 step 的变化（节选）  0 → 1 → 0 → 2。
                    int step = m1.get(s);
                    char[] chars = s.toCharArray();
                    for (int j = 0; j < chars.length; ++j) {
                        char ch = chars[j];
                        for (char k = 'a'; k <= 'z'; ++k) {
                            chars[j] = k;
                            String t = new String(chars);
                            if (!words.contains(t) || m1.containsKey(t)) {
                                continue;
                            }
                            if (m2.containsKey(t)) {
                                return step + 1 + m2.get(t);
                            }
                            q.offer(t);
                            m1.put(t, step + 1);
                        }
                        chars[j] = ch;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(127, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":127,\"name\":\"ladderLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"hit\",\"cog\",[\"hot\",\"dot\",\"dog\",\"lot\",\"log\",\"cog\"]],\"expected\":5},{\"inputs\":[\"hit\",\"cog\",[\"hot\",\"dot\",\"dog\",\"lot\",\"log\"]],\"expected\":0}]}";
}
