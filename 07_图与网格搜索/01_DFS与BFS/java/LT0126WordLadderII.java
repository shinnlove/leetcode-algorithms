package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 126 · 单词接龙 II / Word Ladder II · Hard
 * 配套笔记  ../LT_0126_图与网格搜索_单词接龙_II.md
 * 还要输出全部最短路径，保留同层的多个前驱。
 * 手算样例 2（参数列表 → 参考结果）  ["hit","cog",["hot","dot","dog","lot","log"]] → []
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #494
 * https://leetcode.cn/problems/word-ladder-ii/
 * 题解实现、哈希计数、哈希集合、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0126.Word%20Ladder%20II/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-ladder-ii.cpp
 */
public class LT0126WordLadderII {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        return new Method1.Solution().findLadders(beginWord, endWord, wordList);
    }

    public List<List<String>> findLaddersV2(String beginWord, String endWord, List<String> wordList) {
        return new Method2.Solution().findLadders(beginWord, endWord, wordList);
    }

    /**
     * 解法 1 · 最短层次与前驱路径还原
     * 不但要最短变换序列，还要列出全部最短路径。单词最长 $5$，词表不超过 $500$，最短路层数有限，但路径条数可能很多。 单向 BFS 按层扩展，同时记下每个词的前驱集合：只有与当前层距离相等的边才收入，以保证路径最短。到达终点后，从终点沿前驱回溯即可还原所有最短序列。
     * N 个长度 L 的单词，字母表 A，P 条最短路径。生成并哈希相邻串最多 O(ANL²)，另加输出路径总长度；前驱图 O(ANL)，另计输出。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0126.Word%20Ladder%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<String>> ans;
            private Map<String, Set<String>> prev;

            public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
                ans = new ArrayList<>();
                Set<String> words = new HashSet<>(wordList);
                if (!words.contains(endWord)) {
                    return ans;
                }
                words.remove(beginWord);
                Map<String, Integer> dist = new HashMap<>();
                dist.put(beginWord, 0);
                prev = new HashMap<>();
                Queue<String> q = new ArrayDeque<>();
                q.offer(beginWord);
                boolean found = false;
                int step = 0;
                while (!q.isEmpty() && !found) {
                    ++step;
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int i = q.size(); i > 0; --i) {
                        String p = q.poll();
                        char[] chars = p.toCharArray();
                        for (int j = 0; j < chars.length; ++j) {
                            // 2. 样例 1 中，观察本行执行后 ch 的变化（节选）  h → i → t → h。
                            char ch = chars[j];
                            for (char k = 'a'; k <= 'z'; ++k) {
                                chars[j] = k;
                                String t = new String(chars);
                                // 3. 查 dist 时，键 t 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                                if (dist.getOrDefault(t, 0) == step) {
                                    prev.get(t).add(p);
                                }
                                if (!words.contains(t)) {
                                    continue;
                                }
                                // 4. 只有第一次遇到键 t 才创建并写入 prev，后续操作都复用同一份值。
                                prev.computeIfAbsent(t, key -> new HashSet<>()).add(p);
                                words.remove(t);
                                q.offer(t);
                                dist.put(t, step);
                                if (endWord.equals(t)) {
                                    found = true;
                                }
                            }
                            chars[j] = ch;
                        }
                    }
                }
                if (found) {
                    Deque<String> path = new ArrayDeque<>();
                    path.add(endWord);
                    dfs(path, beginWord, endWord);
                }
                return ans;
            }

            private void dfs(Deque<String> path, String beginWord, String cur) {
                if (cur.equals(beginWord)) {
                    ans.add(new ArrayList<>(path));
                    return;
                }
                for (String precursor : prev.get(cur)) {
                    path.addFirst(precursor);
                    dfs(path, beginWord, precursor);
                    path.removeFirst();
                }
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、哈希集合、回溯
     * 时间 O(b^(d/2)), b is the branch factor of bfs, d is the result depth，空间 O(w * l), w is the number of words, l is the max length of words
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0126_word_ladder_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
                List<List<String>> ans = new ArrayList<>();
                // reverse graph start from endWord
                Map<String, Set<String>> reverse = new HashMap<>();
                // remove the duplicate words
                Set<String> wordSet = new HashSet<>(wordList);
                // remove the first word to avoid cycle path
                wordSet.remove(beginWord);
                // store current layer nodes
                Queue<String> queue = new LinkedList<>();
                // first layer has only beginWord
                queue.add(beginWord);
                // store nextLayer nodes
                Set<String> nextLevel = new HashSet<>();
                // find endWord flag
                boolean findEnd = false;
                // traverse current layer nodes
                while (!queue.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 word 的变化（节选）  "hit" → "hot" → "lot" → "dot"。
                    String word = queue.remove();
                    for (String next : wordSet) {
                        // is ladder words
                        if (isLadder(word, next)) {
                            // construct the reverse graph from endWord
                            Set<String> reverseLadders =
                                    // 2. 只有第一次遇到键 next 才创建并写入 reverse，后续操作都复用同一份值。
                                    reverse.computeIfAbsent(next, k -> new HashSet<>());
                            reverseLadders.add(word);
                            if (endWord.equals(next)) {
                                findEnd = true;
                            }
                            // store next layer nodes
                            nextLevel.add(next);
                        }
                    }
                    // when current layer is all visited
                    if (queue.isEmpty()) {
                        // if find the endWord, then break the while loop
                        if (findEnd) {
                            break;
                        }
                        // add next layer nodes to queue
                        queue.addAll(nextLevel);
                        // remove all next layer nodes in wordSet
                        wordSet.removeAll(nextLevel);
                        nextLevel.clear();
                    }
                }
                // if can't reach endWord from startWord, then return ans.
                if (!findEnd) {
                    return ans;
                }
                Set<String> path = new LinkedHashSet<>();
                path.add(endWord);
                // traverse reverse graph from endWord to beginWord
                findPath(endWord, beginWord, reverse, ans, path);
                return ans;
            }

            private void findPath(
                    String endWord,
                    String beginWord,
                    Map<String, Set<String>> graph,
                    List<List<String>> ans,
                    Set<String> path) {
                Set<String> next = graph.get(endWord);
                if (next == null) {
                    return;
                }
                for (String word : next) {
                    path.add(word);
                    if (beginWord.equals(word)) {
                        List<String> shortestPath = new ArrayList<>(path);
                        // reverse words in shortest path
                        Collections.reverse(shortestPath);
                        // add the shortest path to ans.
                        ans.add(shortestPath);
                    } else {
                        findPath(word, beginWord, graph, ans, path);
                    }
                    path.remove(word);
                }
            }

            private boolean isLadder(String s, String t) {
                if (s.length() != t.length()) {
                    return false;
                }
                int diffCount = 0;
                int n = s.length();
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) != t.charAt(i)) {
                        diffCount++;
                    }
                    if (diffCount > 1) {
                        return false;
                    }
                }
                return diffCount == 1;
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索 + 深度优先搜索 (TLE)
     * 时间 O(／wordList／ · 26^{／wordlist[i]／})，空间 O(\Sigma ／wordlist[i]／ + \Sigma ／path[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/126.%20Word%20Ladder%20II
     */
    public static class Method3 {
        public static class Solution {
          public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
            Set<String> wordSet = new HashSet<>(wordList);
            if (!wordSet.contains(endWord))
              return new ArrayList<>();

            // {"hit": ["hot"], "hot": ["dot", "lot"], ...}
            Map<String, List<String>> graph = new HashMap<>();

            // Build the graph from the beginWord to the endWord.
            if (!bfs(beginWord, endWord, wordSet, graph))
              return new ArrayList<>();

            List<List<String>> ans = new ArrayList<>();
            List<String> path = new ArrayList<>(List.of(beginWord));
            dfs(graph, beginWord, endWord, path, ans);
            return ans;
          }

          private boolean bfs(final String beginWord, final String endWord, Set<String> wordSet,
                              Map<String, List<String>> graph) {
            Set<String> currentLevelWords = new HashSet<>();
            currentLevelWords.add(beginWord);
            boolean reachEndWord = false;

            while (!currentLevelWords.isEmpty()) {
              for (final String word : currentLevelWords)
                wordSet.remove(word);
              Set<String> nextLevelWords = new HashSet<>();
              for (final String parent : currentLevelWords) {
                graph.putIfAbsent(parent, new ArrayList<>());
                for (final String child : getChildren(parent, wordSet)) {
                  if (wordSet.contains(child)) {
                    // 样例 1 中，观察本行执行后 nextLevelWords 的变化（节选）  ["hot"] → ["dot"] → ["lot","dot"] → ["log"]。
                    nextLevelWords.add(child);
                    graph.get(parent).add(child);
                  }
                  if (child.equals(endWord))
                    reachEndWord = true;
                }
              }
              if (reachEndWord)
                return true;
              currentLevelWords = nextLevelWords;
            }

            return false;
          }

          private List<String> getChildren(final String parent, Set<String> wordSet) {
            List<String> children = new ArrayList<>();
            StringBuilder sb = new StringBuilder(parent);

            for (int i = 0; i < sb.length(); ++i) {
              final char cache = sb.charAt(i);
              for (char c = 'a'; c <= 'z'; ++c) {
                if (c == cache)
                  continue;
                sb.setCharAt(i, c);
                final String child = sb.toString();
                if (wordSet.contains(child))
                  children.add(child);
              }
              sb.setCharAt(i, cache);
            }

            return children;
          }

          private void dfs(Map<String, List<String>> graph, final String word, final String endWord,
                           List<String> path, List<List<String>> ans) {
            if (word.equals(endWord)) {
              ans.add(new ArrayList<>(path));
              return;
            }
            if (!graph.containsKey(word))
              return;

            for (final String child : graph.get(word)) {
              path.add(child);
              dfs(graph, child, endWord, path, ans);
              path.remove(path.size() - 1);
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(126, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":126,\"name\":\"findLadders\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"hit\",\"cog\",[\"hot\",\"dot\",\"dog\",\"lot\",\"log\",\"cog\"]],\"expected\":[[\"hit\",\"hot\",\"dot\",\"dog\",\"cog\"],[\"hit\",\"hot\",\"lot\",\"log\",\"cog\"]]},{\"inputs\":[\"hit\",\"cog\",[\"hot\",\"dot\",\"dog\",\"lot\",\"log\"]],\"expected\":[]}]}";
}
