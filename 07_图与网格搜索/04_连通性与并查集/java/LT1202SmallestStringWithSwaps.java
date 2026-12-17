package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1202 · 交换字符串中的元素 / Smallest String With Swaps · Medium
 * 配套笔记  ../LT_1202_图与网格搜索_交换字符串中的元素.md
 * 手算样例 1（参数列表 → 参考结果）  ["dcab",[[0,3],[1,2]]] → "bacd"
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1328
 * https://leetcode.cn/problems/smallest-string-with-swaps/
 * 并查集、DFS、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
 */
public class LT1202SmallestStringWithSwaps {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        return new Method1.Solution().smallestStringWithSwaps(s, pairs);
    }

    public String smallestStringWithSwapsV2(String S, List<List<Integer>> pairs) {
        return new Method2.Solution().smallestStringWithSwaps(S, pairs);
    }

    /**
     * 解法 1 · 并查集
     * 若对每次交换都尝试所有排列， $n$ 与 $pairs$ 均可达 $10^5$，搜索空间过大。 交换关系具有传递性：可交换的下标构成若干连通分量，分量内字符可任意重排。字典序最小串即在每个分量内把字符按升序填回原下标。 并查集维护下标连通性后，按根收集字符并逆序排序，再按位置依次弹出最小字符写回。并查集给出分量，排序给出该分量的最优填充顺序。
     * 时间复杂度 O(n log n + m α(m))，空间复杂度 O(n)。其中 n 和 m 分别为字符串的长度和索引对的数量，而 α 为阿克曼函数的反函数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
                int n = s.length();
                p = new int[n];
                List<Character>[] d = new List[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    d[i] = new ArrayList<>();
                }
                for (var pair : pairs) {
                    int a = pair.get(0), b = pair.get(1);
                    p[find(a)] = find(b);
                }
                char[] cs = s.toCharArray();
                for (int i = 0; i < n; ++i) {
                    d[find(i)].add(cs[i]);
                }
                for (var e : d) {
                    e.sort((a, b) -> b - a);
                }
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 e 的变化（节选）  [d,b] → [c,a] → [c] → [d]。
                    var e = d[find(i)];
                    cs[i] = e.remove(e.size() - 1);
                }
                return String.valueOf(cs);
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · DFS、排序
     * 把下标 $0$ 到 $|s|-1$ 当作节点，$pairs$ 当作边，创建一个无向图 $G$。节点 $v$ 的点权为 $s_v$。 定理：$G$ 的同一个连通块中的点权可以随意交换。 证明。
     * 时间复杂度：O(m + nlog n)，其中 n 是 s 的长度，m 是 pairs 的长度。 空间复杂度：O(n + m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
     */
    public static class Method2 {
        public static class Solution {
            public String smallestStringWithSwaps(String S, List<List<Integer>> pairs) {
                char[] s = S.toCharArray();
                int n = s.length;
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, unusedKey -> new ArrayList<>());
                for (List<Integer> p : pairs) {
                    int x = p.get(0);
                    int y = p.get(1);
                    g[x].add(y);
                    g[y].add(x);
                }

                boolean[] vis = new boolean[n];
                List<Integer> idx = new ArrayList<>();

                for (int start = 0; start < n; start++) {
                    if (vis[start]) {
                        continue;
                    }

                    idx.clear();
                    dfs(start, g, vis, idx);
                    Collections.sort(idx); // 下标从小到大排序

                    int m = idx.size();
                    char[] t = new char[m];
                    for (int i = 0; i < m; i++) {
                        t[i] = s[idx.get(i)];
                    }
                    // 1. 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(t); // 字母从小到大排序

                    // 小的字母填入小的下标，大的字母填入大的下标
                    for (int i = 0; i < m; i++) {
                        s[idx.get(i)] = t[i];
                    }
                }

                return new String(s);
            }

            private void dfs(int x, List<Integer>[] g, boolean[] vis, List<Integer> idx) {
                // 2. 记录已访问的位置 x。若其他路径也能到达这里，需要判断标记的有效期。
                vis[x] = true;
                idx.add(x); // 收集这个连通块的下标
                for (int y : g[x]) {
                    if (!vis[y]) {
                        dfs(y, g, vis, idx);
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 并查集、排序、哈希计数
     * 时间 O(nlog^* n + sort(s))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1202.%20Smallest%20String%20With%20Swaps
     */
    public static class Method3 {
        public static class UnionFind {
          public UnionFind(int n) {
            id = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; ++i)
              id[i] = i;
          }

          public void unionByRank(int u, int v) {
            final int i = find(u);
            final int j = find(v);
            if (i == j)
              return;
            if (rank[i] < rank[j]) {
              id[i] = j;
            } else if (rank[i] > rank[j]) {
              id[j] = i;
            } else {
              id[i] = j;
              ++rank[j];
            }
          }

          public int find(int u) {
            return id[u] == u ? u : (id[u] = find(id[u]));
          }

          private int[] id;
          private int[] rank;
        }

        public static class Solution {
          public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            StringBuilder sb = new StringBuilder();
            UnionFind uf = new UnionFind(s.length());
            Map<Integer, Queue<Character>> indexToLetters = new HashMap<>();

            for (List<Integer> pair : pairs) {
              final int a = pair.get(0);
              final int b = pair.get(1);
              uf.unionByRank(a, b);
            }

            for (int i = 0; i < s.length(); ++i)
              indexToLetters.computeIfAbsent(uf.find(i), k -> new PriorityQueue<>()).offer(s.charAt(i));

            for (int i = 0; i < s.length(); ++i)
              sb.append(indexToLetters.get(uf.find(i)).poll());

            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1202, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1202,\"name\":\"smallestStringWithSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"dcab\",[[0,3],[1,2]]],\"expected\":\"bacd\"},{\"inputs\":[\"dcab\",[[0,3],[1,2],[0,2]]],\"expected\":\"abcd\"},{\"inputs\":[\"cba\",[[0,1],[1,2]]],\"expected\":\"abc\"}]}";
}
