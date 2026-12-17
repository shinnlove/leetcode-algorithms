package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;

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
 * LeetCode 2977 · 转换字符串的最小成本 II / Minimum Cost to Convert String II · Hard
 * 配套笔记  ../LT_2977_Trie与字典检索_转换字符串的最小成本_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]] → 28
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1832
 * https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/
 * 字典树 + Floyd 算法 + 记忆化搜索、字典树 + Floyd 算法 + 动态规划、动态规划、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
 */
public class LT2977MinimumCostToConvertStringIi {
    public long minimumCost(String source, String target, String[] original, String[] changed, int[] cost) {
        return new Method1.Solution().minimumCost(source, target, original, changed, cost);
    }

    public long minimumCostV2(String source, String target, String[] original, String[] changed, int[] cost) {
        return new Method2.Solution().minimumCost(source, target, original, changed, cost);
    }

    public long minimumCostV3(String source, String target, String[] original, String[] changed,
                          int[] cost) {
        return new Method3.Solution().minimumCost(source, target, original, changed, cost);
    }

    /**
     * 解法 1 · 字典树 + Floyd 算法 + 记忆化搜索
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 改写对象变成整段子串，且 $source$、 $target$ 须同步替换。候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。 $dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。串长 $1000$，状态线性，转移与匹配长度同阶。
     * 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
     */
    public static class Method1 {
        public static class Node {
            Node[] children = new Node[26];
            int v = -1;
        }

        public static class Solution {
            private final long inf = 1L << 60;
            private Node root = new Node();
            private int idx;

            private long[][] g;
            private char[] s;
            private char[] t;
            private Long[] f;

            public long minimumCost(
                String source, String target, String[] original, String[] changed, int[] cost) {
                int m = cost.length;
                g = new long[m << 1][m << 1];
                s = source.toCharArray();
                t = target.toCharArray();
                for (int i = 0; i < g.length; ++i) {
                    Arrays.fill(g[i], inf);
                    g[i][i] = 0;
                }
                for (int i = 0; i < m; ++i) {
                    int x = insert(original[i]);
                    int y = insert(changed[i]);
                    g[x][y] = Math.min(g[x][y], cost[i]);
                }
                for (int k = 0; k < idx; ++k) {
                    for (int i = 0; i < idx; ++i) {
                        if (g[i][k] >= inf) {
                            continue;
                        }
                        for (int j = 0; j < idx; ++j) {
                            g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                        }
                    }
                }
                f = new Long[s.length];
                long ans = dfs(0);
                return ans >= inf ? -1 : ans;
            }

            private int insert(String w) {
                Node node = root;
                for (char c : w.toCharArray()) {
                    int i = c - 'a';
                    if (node.children[i] == null) {
                        node.children[i] = new Node();
                    }
                    node = node.children[i];
                }
                if (node.v < 0) {
                    node.v = idx++;
                }
                return node.v;
            }

            private long dfs(int i) {
                if (i >= s.length) {
                    return 0;
                }
                if (f[i] != null) {
                    return f[i];
                }
                long res = s[i] == t[i] ? dfs(i + 1) : inf;
                Node p = root, q = root;
                for (int j = i; j < s.length; ++j) {
                    p = p.children[s[j] - 'a'];
                    q = q.children[t[j] - 'a'];
                    if (p == null || q == null) {
                        break;
                    }
                    if (p.v < 0 || q.v < 0) {
                        continue;
                    }
                    long t = g[p.v][q.v];
                    if (t < inf) {
                        // res 是滚动维护的历史最小值。新候选 t + dfs(j + 1) 不能改进时保留原值。
                        res = Math.min(res, t + dfs(j + 1));
                    }
                }
                return f[i] = res;
            }
        }
    }

    /**
     * 解法 2 · 字典树 + Floyd 算法 + 动态规划
     * 把 $source$ 整段换成 $target$ 的每一种切法是指数级的。串长可以到 $1000$，而当前字符相等时第一次递归总是落到下一位置，调用深度就是 $n$。从下标 $i$ 起的最小代价只依赖更靠后的后缀。候选串不超过 $100$，先用字典树编号，Floyd 得到任意一对的替换代价。令 $f[n]=0$，按 $i$ 从 $n-1$ 降到 $0$：字符相等则可以免费用 $f[i+1]$，同时沿字典树同步走，每对已经编号的子串再用 $f[j+1]+g[x][y]$ 更新。 $f[0]$ 仍不小于哨兵时返回 $-1$。
     * 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
     */
    public static class Method2 {
        public static class Node {
            Node[] children = new Node[26];
            int v = -1;
        }

        public static class Solution {
            private final long inf = 1L << 60;
            private Node root = new Node();
            private int idx;

            private long[][] g;

            public long minimumCost(
                String source, String target, String[] original, String[] changed, int[] cost) {
                int m = cost.length;
                g = new long[m << 1][m << 1];
                char[] s = source.toCharArray();
                char[] t = target.toCharArray();
                for (int i = 0; i < g.length; ++i) {
                    Arrays.fill(g[i], inf);
                    g[i][i] = 0;
                }
                for (int i = 0; i < m; ++i) {
                    int x = insert(original[i]);
                    int y = insert(changed[i]);
                    g[x][y] = Math.min(g[x][y], cost[i]);
                }
                for (int k = 0; k < idx; ++k) {
                    for (int i = 0; i < idx; ++i) {
                        if (g[i][k] >= inf) {
                            continue;
                        }
                        for (int j = 0; j < idx; ++j) {
                            g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                        }
                    }
                }
                int n = s.length;
                long[] f = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    f[i] = inf;
                }
                for (int i = n - 1; i >= 0; --i) {
                    long res = s[i] == t[i] ? f[i + 1] : inf;
                    Node p = root, q = root;
                    for (int j = i; j < n; ++j) {
                        int a = s[j] - 'a';
                        int b = t[j] - 'a';
                        if (p.children[a] == null || q.children[b] == null) {
                            break;
                        }
                        p = p.children[a];
                        q = q.children[b];
                        if (p.v < 0 || q.v < 0) {
                            continue;
                        }
                        long w = g[p.v][q.v];
                        if (w < inf) {
                            // res 是滚动维护的历史最小值。新候选 w + f[j + 1] 不能改进时保留原值。
                            res = Math.min(res, w + f[j + 1]);
                        }
                    }
                    f[i] = res;
                }
                return f[0] >= inf ? -1 : f[0];
            }

            private int insert(String w) {
                Node node = root;
                for (char c : w.toCharArray()) {
                    int i = c - 'a';
                    if (node.children[i] == null) {
                        node.children[i] = new Node();
                    }
                    node = node.children[i];
                }
                if (node.v < 0) {
                    node.v = idx++;
                }
                return node.v;
            }
        }
    }

    /**
     * 解法 3 · 动态规划、哈希集合
     * 时间 O(／original／^3 + ／source／／original／)，空间 O(／original／^2 + ／source／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
     */
    public static class Method3 {
        public static class Solution {
          public long minimumCost(String source, String target, String[] original, String[] changed,
                                  int[] cost) {
            Set<Integer> subLengths = getSubLengths(original);
            Map<String, Integer> subToId = getSubToId(original, changed);
            final int subCount = subToId.size();
            // dist[u][v] := the minimum distance to change the substring with id u to
            // the substring with id v
            long[][] dist = new long[subCount][subCount];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, Long.MAX_VALUE));
            // dp[i] := the minimum cost to change the first i letters of `source` into
            // `target`, leaving the suffix untouched
            long[] dp = new long[source.length() + 1];
            Arrays.fill(dp, Long.MAX_VALUE);

            for (int i = 0; i < cost.length; ++i) {
              final int u = subToId.get(original[i]);
              final int v = subToId.get(changed[i]);
              dist[u][v] = Math.min(dist[u][v], (long) cost[i]);
            }

            for (int k = 0; k < subCount; ++k)
              for (int i = 0; i < subCount; ++i)
                if (dist[i][k] < Long.MAX_VALUE)
                  for (int j = 0; j < subCount; ++j)
                    if (dist[k][j] < Long.MAX_VALUE)
                      dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

            dp[0] = 0;

            for (int i = 0; i < source.length(); ++i) {
              if (dp[i] == Long.MAX_VALUE)
                continue;
              if (target.charAt(i) == source.charAt(i))
                // 1. 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i + 1] = Math.min(dp[i + 1], dp[i]);
              for (int subLength : subLengths) {
                if (i + subLength > source.length())
                  continue;
                String subSource = source.substring(i, i + subLength);
                String subTarget = target.substring(i, i + subLength);
                if (!subToId.containsKey(subSource) || !subToId.containsKey(subTarget))
                  continue;
                final int u = subToId.get(subSource);
                final int v = subToId.get(subTarget);
                if (dist[u][v] < Long.MAX_VALUE)
                  // 2. 写入 dp[i + subLength] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                  dp[i + subLength] = Math.min(dp[i + subLength], dp[i] + dist[u][v]);
              }
            }

            return dp[source.length()] == Long.MAX_VALUE ? -1 : dp[source.length()];
          }

          private Map<String, Integer> getSubToId(String[] original, String[] changed) {
            Map<String, Integer> subToId = new HashMap<>();
            for (final String s : original)
              subToId.putIfAbsent(s, subToId.size());
            for (final String s : changed)
              subToId.putIfAbsent(s, subToId.size());
            return subToId;
          }

          private Set<Integer> getSubLengths(String[] original) {
            Set<Integer> subLengths = new HashSet<>();
            for (final String s : original)
              subLengths.add(s.length());
            return subLengths;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2977, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2977,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",\"acbe\",[\"a\",\"b\",\"c\",\"c\",\"e\",\"d\"],[\"b\",\"c\",\"b\",\"e\",\"b\",\"e\"],[2,5,5,1,2,20]],\"expected\":28},{\"inputs\":[\"abcdefgh\",\"acdeeghh\",[\"bcd\",\"fgh\",\"thh\"],[\"cde\",\"thh\",\"ghh\"],[1,3,5]],\"expected\":9},{\"inputs\":[\"abcdefgh\",\"addddddd\",[\"bcd\",\"defgh\"],[\"ddd\",\"ddddd\"],[100,1578]],\"expected\":-1}]}";
}
