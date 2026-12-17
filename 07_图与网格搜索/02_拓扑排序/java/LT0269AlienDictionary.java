package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.HashMap;
import java.util.Queue;
import java.util.Map;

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
 * LeetCode 269 · 火星词典 / Alien Dictionary · Hard
 * 配套笔记  ../LT_0269_图与网格搜索_火星词典.md
 * 从相邻单词首个不同字符建边，还要检查非法前缀。
 * 手算样例 1（参数列表 → 参考结果）  [["wrt","wrf","er","ett","rftt"]] → "wertf"
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #228
 * https://leetcode.cn/problems/alien-dictionary/
 * 拓扑排序 + BFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0269.Alien%20Dictionary/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/alien-dictionary.cpp
 */
public class LT0269AlienDictionary {
    public String alienOrder(String[] words) {
        return new Method1.Solution().alienOrder(words);
    }

    public String alienOrderV2(String[] words) {
        return new Method2.Solution().alienOrder(words);
    }

    /**
     * 解法 1 · 拓扑排序 + BFS
     * 字典序由相邻单词的第一处不同字母给出有向边。后一词是前一词前缀、或出现反向边，则无合法序。 对出现过的字母做拓扑排序：入度为 $0$ 的入队，排出顺序即为字母序；排出个数不足则有环。 用数组 $g$ 记录在火星字典中的字母先后关系， $g[i][j] = true$ 表示字母 $i + 'a'$ 在字母 $j + 'a'$ 的前面；用数组 $s$ 记录当前字典出现过的字母， $cnt$ 表示出现过的字母数。 出现矛盾的情况： - $g[i][j]$ = $g[j][i]$ = $true$； - 后一个单词是前一个单词的前缀； - 在拓扑排序后 $ans$ 的长度小于统计到的字母个数。 拓扑排序： - 统计所有出现的字母入度； - 将所有入度为 $0$ 的字母加入队列； - 当队列不空，出队并更新其他字母的入度，入度为 $0$ 则入队，同时出队时将当前字母加入 $ans$ 的结尾； - 得到的便是字母的拓扑序，也就是火星字典的字母顺序。
     * 一个很简单的想法是遍历每一个单词，比较该单词和其后的所有单词，把所有的先后关系更新进数组 g，这样遍历时间复杂度为 O(n^3)；但是我们发现其实比较相邻的两个单词就可以了，比如 a < b < c 则比较 a < b 和 b < c， a 和 c 的关系便确定了。因此算法可以优化成比较相邻两个单词，时间复杂度为 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0269.Alien%20Dictionary/README.md
     */
    public static class Method1 {
        public static class Solution {

            public String alienOrder(String[] words) {
                // 字典序由相邻单词的第一处不同字母给出有向边。后一词是前一词前缀、或出现反向边，则无合法序。 对出现过的字母做拓扑排序：入度为 0 的入队，排出顺序即为字母序；排出个数不足则有环。
                boolean[][] g = new boolean[26][26];
                boolean[] s = new boolean[26];
                int cnt = 0;
                int n = words.length;
                for (int i = 0; i < n - 1; ++i) {
                    for (char c : words[i].toCharArray()) {
                        if (cnt == 26) {
                            break;
                        }
                        c -= 'a';
                        if (!s[c]) {
                            ++cnt;
                            s[c] = true;
                        }
                    }
                    int m = words[i].length();
                    for (int j = 0; j < m; ++j) {
                        if (j >= words[i + 1].length()) {
                            return "";
                        }
                        // 1. 样例 1 中，观察本行执行后 c1 的变化（节选）  w → r → t → w。
                        char c1 = words[i].charAt(j), c2 = words[i + 1].charAt(j);
                        if (c1 == c2) {
                            continue;
                        }
                        if (g[c2 - 'a'][c1 - 'a']) {
                            return "";
                        }
                        g[c1 - 'a'][c2 - 'a'] = true;
                        break;
                    }
                }
                for (char c : words[n - 1].toCharArray()) {
                    if (cnt == 26) {
                        break;
                    }
                    c -= 'a';
                    if (!s[c]) {
                        ++cnt;
                        s[c] = true;
                    }
                }

                int[] indegree = new int[26];
                for (int i = 0; i < 26; ++i) {
                    for (int j = 0; j < 26; ++j) {
                        if (i != j && s[i] && s[j] && g[i][j]) {
                            ++indegree[j];
                        }
                    }
                }
                Deque<Integer> q = new LinkedList<>();
                for (int i = 0; i < 26; ++i) {
                    if (s[i] && indegree[i] == 0) {
                        q.offerLast(i);
                    }
                }
                StringBuilder ans = new StringBuilder();
                while (!q.isEmpty()) {
                    int t = q.pollFirst();
                    ans.append((char) (t + 'a'));
                    for (int i = 0; i < 26; ++i) {
                        if (i != t && s[i] && g[t][i]) {
                            // 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                            if (--indegree[i] == 0) {
                                q.offerLast(i);
                            }
                        }
                    }
                }
                return ans.length() < cnt ? "" : ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * ；时间 O(26 + n)，空间 O(26 + n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/269.%20Alien%20Dictionary
     */
    public static class Method2 {
        public static class Solution {
          public String alienOrder(String[] words) {
            Map<Character, Set<Character>> graph = new HashMap<>();
            int[] inDegrees = new int[26];
            buildGraph(graph, words, inDegrees);
            return topology(graph, inDegrees);
          }

          private void buildGraph(Map<Character, Set<Character>> graph, String[] words, int[] inDegrees) {
            // Create a node for each character in each word.
            for (final String word : words)
              for (final char c : word.toCharArray())
                graph.putIfAbsent(c, new HashSet<>());

            for (int i = 1; i < words.length; ++i) {
              final String first = words[i - 1];
              final String second = words[i];
              final int length = Math.min(first.length(), second.length());
              for (int j = 0; j < length; ++j) {
                final char u = first.charAt(j);
                final char v = second.charAt(j);
                if (u != v) {
                  if (!graph.get(u).contains(v)) {
                    graph.get(u).add(v);
                    ++inDegrees[v - 'a'];
                  }
                  break; // The order of characters after this are meaningless.
                }
                // e.g. first = "ab", second = "a" -> invalid
                if (j == length - 1 && first.length() > second.length()) {
                  graph.clear();
                  return;
                }
              }
            }
          }

          private String topology(Map<Character, Set<Character>> graph, int[] inDegrees) {
            StringBuilder sb = new StringBuilder();
            Queue<Character> q = graph.keySet()
                                     .stream()
                                     .filter(c -> inDegrees[c - 'a'] == 0)
                                     .collect(Collectors.toCollection(ArrayDeque::new));

            while (!q.isEmpty()) {
              final char u = q.poll();
              sb.append(u);
              for (final char v : graph.get(u))
                if (--inDegrees[v - 'a'] == 0)
                  q.offer(v);
            }

            // e.g. words = ["z", "x", "y", "x"]
            return sb.length() == graph.size() ? sb.toString() : "";
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合、队列
     * 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_269.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * reference: https://discuss.leetcode.com/topic/28308/java-ac-solution-using-bfs
         */
        public String alienOrder(String[] words) {
            Map<Character, Set<Character>> charToSmallerCharsMap =
                    new HashMap<>(); // this map means all chars in the value set are after the char
            // in the key
            Map<Character, Integer> indegreeMap =
                    new HashMap<>(); // this map means how many chars are before this given char
            StringBuilder result = new StringBuilder();
            if (words == null || words.length == 0) {
                return result.toString();
            }
            for (String s : words) {
                for (char c : s.toCharArray()) {
                    // we go through each word, nothing to compare, so each char's degree should be
                    // zero
                    // only when we compare words[i] with words[i+1], we know the order of different
                    // chars
                    indegreeMap.put(c, 0);
                }
            }
            for (int i = 0; i < words.length - 1; i++) {
                // 样例 1 中，观察本行执行后 curr 的变化（节选）  "wrt" → "wrf" → "er" → "ett"。
                String curr = words[i];
                String next = words[i + 1];
                if (curr.length() > next.length() && curr.startsWith(next)) {
                    return "";
                }
                for (int j = 0; j < curr.length(); j++) {
                    char c1 = curr.charAt(j);
                    char c2 = next.charAt(j);
                    if (c1 != c2) {
                        Set<Character> set =
                                charToSmallerCharsMap.getOrDefault(c1, new HashSet<>());
                        if (!set.contains(c2)) {
                            set.add(c2);
                            charToSmallerCharsMap.put(c1, set);
                            indegreeMap.put(c2, indegreeMap.get(c2) + 1);
                        }
                        // no longer need to continue iterating through either one of these two
                        // words and should not to,
                        // because the first two chars at the same position of these two words that
                        // differ decides the order
                        break;
                    }
                }
            }
            Queue<Character> queue = new LinkedList<>();
            for (char c : indegreeMap.keySet()) {
                if (indegreeMap.get(c) == 0) {
                    // this means no chars come before this char, so they should be at the head of
                    // this alien dictionary
                    queue.offer(c);
                }
            }
            while (!queue.isEmpty()) {
                char curr = queue.poll();
                result.append(curr);
                if (charToSmallerCharsMap.containsKey(curr)) {
                    for (char c : charToSmallerCharsMap.get(curr)) {
                        indegreeMap.put(c, indegreeMap.get(c) - 1);
                        if (indegreeMap.get(c) == 0) {
                            queue.offer(c);
                        }
                    }
                }
            }
            if (result.length() != indegreeMap.size()) {
                return "";
            }
            return result.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(269, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":269,\"name\":\"alienOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"wrt\",\"wrf\",\"er\",\"ett\",\"rftt\"]],\"expected\":\"wertf\"},{\"inputs\":[[\"z\",\"x\"]],\"expected\":\"zx\"},{\"inputs\":[[\"z\",\"x\",\"z\"]],\"expected\":\"\"}]}";
}
