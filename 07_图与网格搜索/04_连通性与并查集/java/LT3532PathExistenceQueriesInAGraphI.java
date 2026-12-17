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
 * LeetCode 3532 · 针对图的路径存在性查询 I / Path Existence Queries in a Graph I · Medium
 * 配套笔记  ../LT_3532_图与网格搜索_针对图的路径存在性查询_I.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[1,3],1,[[0,0],[0,1]]] → [true,false]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #632
 * https://leetcode.cn/problems/path-existence-queries-in-a-graph-i/
 * 分组、并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3532.Path%20Existence%20Queries%20in%20a%20Graph%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3532.%20Path%20Existence%20Queries%20in%20a%20Graph%20I
 */
public class LT3532PathExistenceQueriesInAGraphI {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        return new Method1.Solution().pathExistenceQueries(n, nums, maxDiff, queries);
    }

    public boolean[] pathExistenceQueriesV2(int n, int[] nums, int maxDiff, int[][] queries) {
        return new Method2.Solution().pathExistenceQueries(n, nums, maxDiff, queries);
    }

    /**
     * 解法 1 · 分组
     * $nums$ 已非降，边只连接差值不超过 $maxDiff$ 的点，故连通块是下标连续的若干段。 从左扫描，相邻差超过阈值则新开一组编号。查询 $(u,v)$ 只需比较两组号是否相同。 根据题目描述，同一个连通分量的节点编号，一定是连续的。因此，我们可以用一个数组 $g$ 来记录每个节点所在的连通分量编号，用一个变量 $cnt$ 来记录当前连通分量的编号。遍历 $nums$ 数组，如果当前节点和前一个节点的差值大于 $maxDiff$，则说明当前节点和前一个节点不在同一个连通分量中，我们就将 $cnt$ 加 1。然后，我们将当前节点的连通分量编号赋值为 $cnt$。 最后，对于每个查询 $(u, v)$，我们只需要判断 $g[u]$ 和 $g[v]$ 是否相等即可，如果相等，则说明 $u$ 和 $v$ 在同一个连通分量中，那么第 $i$ 个查询的答案就是 $true$，否则就是 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 nums 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3532.Path%20Existence%20Queries%20in%20a%20Graph%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
                // nums 已非降，边只连接差值不超过 maxDiff 的点，故连通块是下标连续的若干段。 从左扫描，相邻差超过阈值则新开一组编号。查询 (u,v) 只需比较两组号是否相同。
                int[] g = new int[n];
                int cnt = 0;
                for (int i = 1; i < n; ++i) {
                    if (nums[i] - nums[i - 1] > maxDiff) {
                        cnt++;
                    }
                    g[i] = cnt;
                }

                int m = queries.length;
                boolean[] ans = new boolean[m];
                for (int i = 0; i < m; ++i) {
                    int u = queries[i][0];
                    int v = queries[i][1];
                    ans[i] = g[u] == g[v];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 时间 O(nlog^* n + q)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3532.%20Path%20Existence%20Queries%20in%20a%20Graph%20I
     */
    public static class Method2 {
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
          public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
            boolean[] ans = new boolean[queries.length];
            UnionFind uf = new UnionFind(n);

            for (int i = 1; i < n; ++i)
              if (Math.abs(nums[i] - nums[i - 1]) <= maxDiff)
                uf.unionByRank(i, i - 1);

            for (int i = 0; i < queries.length; ++i) {
              final int u = queries[i][0];
              final int v = queries[i][1];
              ans[i] = uf.find(u) == uf.find(v);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3532, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3532,\"name\":\"pathExistenceQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[1,3],1,[[0,0],[0,1]]],\"expected\":[true,false]},{\"inputs\":[4,[2,5,6,8],2,[[0,1],[0,2],[1,3],[2,3]]],\"expected\":[false,false,true,true]}]}";
}
