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
 * LeetCode 854 · 相似度为 K 的字符串 / K-Similar Strings · Hard
 * 配套笔记  ../LT_0854_图与网格搜索_相似度为_K_的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["ab","ba"] → 1
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1403
 * https://leetcode.cn/problems/k-similar-strings/
 * BFS、A\* 算法（进阶）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
 */
public class LT0854KSimilarStrings {
    public int kSimilarity(String s1, String s2) {
        return new Method1.Solution().kSimilarity(s1, s2);
    }

    public int kSimilarityV2(String s1, String s2) {
        return new Method2.Solution().kSimilarity(s1, s2);
    }

    /**
     * 解法 1 · BFS
     * 每次交换 $s1$ 中两个字符，使之变成 $s2$，求最少次数。二者为异位词且长度 $≤ 20$，字母种类很少，应把整串当状态做 BFS。 扩展时只交换「当前第一处不匹配」与后面某个能补上该位的字符，避免无用交换。层数即最少交换次数。
     * 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kSimilarity(String s1, String s2) {
                Deque<String> q = new ArrayDeque<>();
                Set<String> vis = new HashSet<>();
                q.offer(s1);
                vis.add(s1);
                int ans = 0;
                while (true) {
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int i = q.size(); i > 0; --i) {
                        String s = q.pollFirst();
                        if (s.equals(s2)) {
                            return ans;
                        }
                        for (String nxt : next(s, s2)) {
                            if (!vis.contains(nxt)) {
                                vis.add(nxt);
                                q.offer(nxt);
                            }
                        }
                    }
                    ++ans;
                }
            }

            private List<String> next(String s, String s2) {
                int i = 0, n = s.length();
                char[] cs = s.toCharArray();
                for (; cs[i] == s2.charAt(i); ++i) {
                }

                List<String> res = new ArrayList<>();
                // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; ++j) {
                    if (cs[j] == s2.charAt(i) && cs[j] != s2.charAt(j)) {
                        swap(cs, i, j);
                        res.add(new String(cs));
                        swap(cs, i, j);
                    }
                }
                return res;
            }

            private void swap(char[] cs, int i, int j) {
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
            }
        }
    }

    /**
     * 解法 2 · A\* 算法（进阶）
     * 普通 BFS 按层扩展，未匹配位数的一半是可采纳启发：一次交换最多修正两位。用 $dist+h$ 优先出队。 邻居生成与方法一相同，松弛条件仍是边权 $1$。启发不会高估，最优性保持，错位较少的串会更早出队。
     * 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int kSimilarity(String s1, String s2) {
                PriorityQueue<Pair<Integer, String>> q
                    = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));
                q.offer(new Pair<>(f(s1, s2), s1));
                Map<String, Integer> dist = new HashMap<>();
                dist.put(s1, 0);
                while (true) {
                    String s = q.poll().getValue();
                    if (s.equals(s2)) {
                        return dist.get(s);
                    }
                    for (String nxt : next(s, s2)) {
                        if (!dist.containsKey(nxt) || dist.get(nxt) > dist.get(s) + 1) {
                            dist.put(nxt, dist.get(s) + 1);
                            q.offer(new Pair<>(dist.get(nxt) + f(nxt, s2), nxt));
                        }
                    }
                }
            }

            private int f(String s, String s2) {
                int cnt = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) != s2.charAt(i)) {
                        ++cnt;
                    }
                }
                return (cnt + 1) >> 1;
            }

            private List<String> next(String s, String s2) {
                int i = 0, n = s.length();
                char[] cs = s.toCharArray();
                for (; cs[i] == s2.charAt(i); ++i) {
                }

                List<String> res = new ArrayList<>();
                // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; ++j) {
                    if (cs[j] == s2.charAt(i) && cs[j] != s2.charAt(j)) {
                        swap(cs, i, j);
                        res.add(new String(cs));
                        swap(cs, i, j);
                    }
                }
                return res;
            }

            private void swap(char[] cs, int i, int j) {
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0854_k_similar_strings/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int kSimilarity(String a, String b) {
                int ans = 0;
                char[] achars = a.toCharArray();
                char[] bchars = b.toCharArray();
                ans += getAllPerfectMatches(achars, bchars);
                for (int i = 0; i < achars.length; i++) {
                    if (achars[i] == bchars[i]) {
                        continue;
                    }
                    return ans + checkAllOptions(achars, bchars, i, b);
                }
                return ans;
            }

            private int checkAllOptions(char[] achars, char[] bchars, int i, String b) {
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                for (int j = i + 1; j < achars.length; j++) {
                    if (achars[j] == bchars[i] && achars[j] != bchars[j]) {
                        swap(achars, i, j);
                        ans = Math.min(ans, 1 + kSimilarity(new String(achars), b));
                        swap(achars, i, j);
                    }
                }
                return ans;
            }

            private int getAllPerfectMatches(char[] achars, char[] bchars) {
                int ans = 0;
                for (int i = 0; i < achars.length; i++) {
                    if (achars[i] == bchars[i]) {
                        continue;
                    }
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < achars.length; j++) {
                        if (achars[j] == bchars[i] && bchars[j] == achars[i]) {
                            swap(achars, i, j);
                            ans++;
                            break;
                        }
                    }
                }
                return ans;
            }

            private void swap(char[] a, int i, int j) {
                char temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(854, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":854,\"name\":\"kSimilarity\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab\",\"ba\"],\"expected\":1},{\"inputs\":[\"abc\",\"bca\"],\"expected\":2}]}";
}
