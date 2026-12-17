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
 * LeetCode 1722 · 执行交换操作后的最小汉明距离 / Minimize Hamming Distance After Swap Operations · Medium
 * 配套笔记  ../LT_1722_图与网格搜索_执行交换操作后的最小汉明距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,1,4,5],[[0,1],[2,3]]] → 1
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1568
 * https://leetcode.cn/problems/minimize-hamming-distance-after-swap-operations/
 * 并查集 + 哈希表、DFS、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
 */
public class LT1722MinimizeHammingDistanceAfterSwapOperations {
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        return new Method1.Solution().minimumHammingDistance(source, target, allowedSwaps);
    }

    public int minimumHammingDistanceV2(int[] source, int[] target, int[][] allowedSwaps) {
        return new Method2.Solution().minimumHammingDistance(source, target, allowedSwaps);
    }

    /**
     * 解法 1 · 并查集 + 哈希表
     * 允许交换的下标对可以复合，同一连通分量内的值任意重排。 $n≤ 10^5$，需按分量处理而不能枚举排列。 并查集把可交换下标连成分量。每个分量内， $source$ 的多重集应尽量覆盖 $target$ 对应位置。 用分量哈希表统计源值频次；扫 $target$ 时若分量中该值已用尽则汉明距离加一。
     * 时间复杂度 O(n log n) 或 O(n α(n))，空间复杂度 O(n)。其中 n 是数组的长度，而 α 是阿克曼函数的反函数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
                int n = source.length;
                p = new int[n];
                for (int i = 0; i < n; i++) {
                    p[i] = i;
                }
                for (int[] a : allowedSwaps) {
                    p[find(a[0])] = find(a[1]);
                }
                Map<Integer, Map<Integer, Integer>> cnt = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    int j = find(i);
                    // 1. 只有第一次遇到键 j 才创建并写入 cnt，后续操作都复用同一份值。
                    cnt.computeIfAbsent(j, k -> new HashMap<>()).merge(source[i], 1, Integer::sum);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int j = find(i);
                    Map<Integer, Integer> t = cnt.get(j);
                    if (t.merge(target[i], -1, Integer::sum) < 0) {
                        ++ans;
                    }
                }
                return ans;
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
     * 解法 2 · DFS、哈希计数
     * 在 $a_i$ 和 $b_i$ 之间连边，得到一个无向图 $G$。 $G$ 的同一个连通块中的节点（下标）可以随意交换。 证明（具体交换方案） 例如 $source$ 在某个连通块中的元素为 $1,1,2,3$，$target$ 在这个连通块中的元素为 $2,2,4,1$，二者有一个共同的 $1$ 和一个共同的 $2$。但 $source$ 多了一个 $1$ 和一个 $3$，$target$ 多了一个 $2$ 和一个 $4$，每对多出来的元素，无法匹配，会贡献 $1$ 个汉明距离。所以这个连通块贡献了 $2$ 个汉明距离。 用哈希表（或者数组）统计 $source$ 和 $target$ 各自多出来的元素个数。总个数除以 $2$，即为无法配对的元素对的个数，即汉明距离。
     * 时间复杂度：O(n + m)，其中 n 是 source 的长度，m 是 allowedSwaps 的长度。 空间复杂度：O(n + m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
                int n = source.length;
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, unusedKey -> new ArrayList<>());
                for (int[] e : allowedSwaps) {
                    int i = e[0];
                    int j = e[1];
                    g[i].add(j); // 建图
                    g[j].add(i);
                }

                boolean[] vis = new boolean[n];
                int ans = 0;
                for (int x = 0; x < n; x++) {
                    if (!vis[x]) {
                        Map<Integer, Integer> diff = new HashMap<>();
                        dfs(x, source, target, g, vis, diff);
                        for (int c : diff.values()) {
                            // 本轮对 ans 的贡献是 Math.abs(c)。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += Math.abs(c);
                        }
                    }
                }
                return ans / 2; // 有 ans / 2 对多出来的元素
            }

            private void dfs(int x, int[] source, int[] target, List<Integer>[] g, boolean[] vis, Map<Integer, Integer> diff) {
                vis[x] = true; // 避免重复访问
                // 抵消相同的元素，最终剩下 source 和 target 各自多出来的元素（对称差）
                diff.merge(source[x], 1, Integer::sum);  // diff[source[x]]++;
                diff.merge(target[x], -1, Integer::sum); // diff[target[x]]--;
                for (int y : g[x]) {
                    if (!vis[y]) {
                        dfs(y, source, target, g, vis, diff);
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 并查集、哈希计数
     * 时间 O(nlog^* n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1722.%20Minimize%20Hamming%20Distance%20After%20Swap%20Operations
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
          public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
            final int n = source.length;
            int ans = 0;
            UnionFind uf = new UnionFind(n);
            Map<Integer, Integer>[] groupIdToCount = new Map[n];

            for (int i = 0; i < n; ++i)
              groupIdToCount[i] = new HashMap<>();

            for (int[] allowedSwap : allowedSwaps) {
              final int a = allowedSwap[0];
              final int b = allowedSwap[1];
              uf.unionByRank(a, b);
            }

            for (int i = 0; i < n; ++i)
              groupIdToCount[uf.find(i)].merge(source[i], 1, Integer::sum);

            for (int i = 0; i < n; ++i) {
              final int groupId = uf.find(i);
              Map<Integer, Integer> count = groupIdToCount[groupId];
              if (!count.containsKey(target[i]))
                ++ans;
              else if (count.merge(target[i], -1, Integer::sum) == 0)
                count.remove(target[i]);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1722, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1722,\"name\":\"minimumHammingDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],[2,1,4,5],[[0,1],[2,3]]],\"expected\":1},{\"inputs\":[[1,2,3,4],[1,3,2,4],[]],\"expected\":2},{\"inputs\":[[5,1,2,4,3],[1,5,4,2,3],[[0,4],[4,2],[1,3],[1,4]]],\"expected\":0}]}";
}
