package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.HashMap;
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
 * LeetCode 1782 · 统计点对的数目 / Count Pairs Of Nodes · Hard
 * 配套笔记  ../LT_1782_二分查找_统计点对的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[1,2],[2,4],[1,3],[2,3],[2,1]],[2,3]] → [6,5]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1959
 * https://leetcode.cn/problems/count-pairs-of-nodes/
 * 哈希表 + 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
 */
public class LT1782CountPairsOfNodes {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        return new Method1.Solution().countPairs(n, edges, queries);
    }

    /**
     * 解法 1 · 哈希表 + 排序 + 二分查找
     * 点对 $(a,b)$ 的「关联边数」为 $\deg(a)+\deg(b)$ 减去 $a,b$ 之间的重边。询问多， $n$ 中等，不能对每个询问枚举全部点对。 度数排序后，对每个 $a$ 二分有多少 $b$ 满足 $\deg(a)+\deg(b)>q$。再减去那些「度数和够大但去掉重边后不够」的点对。
     * 时间复杂度 O(q(n log n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是点数和边数，而 q 是查询数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] countPairs(int n, int[][] edges, int[] queries) {
                int[] cnt = new int[n];
                Map<Integer, Integer> g = new HashMap<>();
                for (var e : edges) {
                    int a = e[0] - 1, b = e[1] - 1;
                    ++cnt[a];
                    ++cnt[b];
                    int k = Math.min(a, b) * n + Math.max(a, b);
                    // 1. g 用 k 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    g.merge(k, 1, Integer::sum);
                }
                int[] s = cnt.clone();
                // 2. 先使 s 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(s);
                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; ++i) {
                    int t = queries[i];
                    for (int j = 0; j < n; ++j) {
                        int x = s[j];
                        int k = search(s, t - x, j + 1);
                        ans[i] += n - k;
                    }
                    for (var e : g.entrySet()) {
                        int a = e.getKey() / n, b = e.getKey() % n;
                        int v = e.getValue();
                        if (cnt[a] + cnt[b] > t && cnt[a] + cnt[b] - v <= t) {
                            --ans[i];
                        }
                    }
                }
                return ans;
            }

            private int search(int[] arr, int x, int i) {
                // 3. 样例 1 中，观察本行执行后 left 的变化（节选）  1 → 2 → 3 → 4。
                int left = i, right = arr.length;
                while (left < right) {
                    // 4. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (arr[mid] > x) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 时间 O(q(n + ／edges／))，空间 O(n + ／edges／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1782.%20Count%20Pairs%20Of%20Nodes
     */
    public static class Method2 {
        public static class Solution {
          public int[] countPairs(int n, int[][] edges, int[] queries) {
            int[] ans = new int[queries.length];

            // count[i] := the number of edges of node i
            int[] count = new int[n + 1];

            // shared[i][j] := the number of edges incident to i or j, where i < j
            Map<Integer, Integer>[] shared = new Map[n + 1];

            for (int i = 1; i <= n; ++i)
              shared[i] = new HashMap<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              ++count[u];
              ++count[v];
              shared[Math.min(u, v)].merge(Math.max(u, v), 1, Integer::sum);
            }

            int[] sortedCount = count.clone();
            // 先使 sortedCount 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(sortedCount);

            int k = 0;
            for (final int query : queries) {
              for (int i = 1, j = n; i < j;)
                if (sortedCount[i] + sortedCount[j] > query)
                  // sortedCount[i] + sortedCount[j] > query
                  // sortedCount[i + 1] + sortedCount[j] > query
                  // ...
                  // sortedCount[j - 1] + sortedCount[j] > query
                  // So, there are (j - 1) - i + 1 = j - i pairs > query
                  ans[k] += (j--) - i;
                else
                  ++i;
              for (int i = 1; i <= n; ++i)
                for (Map.Entry<Integer, Integer> p : shared[i].entrySet()) {
                  final int j = p.getKey();
                  final int sh = p.getValue();
                  if (count[i] + count[j] > query && count[i] + count[j] - sh <= query)
                    --ans[k];
                }
              ++k;
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表、计数表
     * 与首解相比，省去二分定位、排序、递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1782_count_pairs_of_nodes/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] countPairs(int n, int[][] edges, int[] queries) {
                Map<Integer, Integer> edgeCount = new HashMap<>();
                int[] degree = new int[n];
                for (int[] e : edges) {
                    int u = e[0] - 1;
                    int v = e[1] - 1;
                    degree[u]++;
                    degree[v]++;
                    int eId = Math.min(u, v) * n + Math.max(u, v);
                    // 1. 查 edgeCount 时，键 eId 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    edgeCount.put(eId, edgeCount.getOrDefault(eId, 0) + 1);
                }
                Map<Integer, Integer> degreeCount = new HashMap<>();
                int maxDegree = 0;
                for (int d : degree) {
                    // 2. 查 degreeCount 时，键 d 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    degreeCount.put(d, degreeCount.getOrDefault(d, 0) + 1);
                    maxDegree = Math.max(maxDegree, d);
                }
                int[] count = new int[2 * maxDegree + 1];
                for (Map.Entry<Integer, Integer> d1 : degreeCount.entrySet()) {
                    for (Map.Entry<Integer, Integer> d2 : degreeCount.entrySet()) {
                        count[d1.getKey() + d2.getKey()] +=
                                (d1 == d2)
                                        ? d1.getValue() * (d1.getValue() - 1)
                                        : d1.getValue() * d2.getValue();
                    }
                }
                for (int i = 0; i < count.length; i++) {
                    count[i] /= 2;
                }
                for (Map.Entry<Integer, Integer> e : edgeCount.entrySet()) {
                    int u = e.getKey() / n;
                    int v = e.getKey() % n;
                    count[degree[u] + degree[v]]--;
                    count[degree[u] + degree[v] - e.getValue()]++;
                }
                for (int i = count.length - 2; i >= 0; i--) {
                    count[i] += count[i + 1];
                }
                int[] res = new int[queries.length];
                for (int q = 0; q < queries.length; q++) {
                    res[q] = ((queries[q] + 1) >= count.length) ? 0 : count[queries[q] + 1];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1782, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1782,\"name\":\"countPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[1,2],[2,4],[1,3],[2,3],[2,1]],[2,3]],\"expected\":[6,5]},{\"inputs\":[5,[[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]],[1,2,3,4,5]],\"expected\":[10,10,9,8,6]}]}";
}
