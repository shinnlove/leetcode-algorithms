package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 2940 · 找到 Alice 和 Bob 可以相遇的建筑 / Find Building Where Alice and Bob Can Meet · Hard
 * 配套笔记  ../LT_2940_高级查询数据结构_找到_Alice_和_Bob_可以相遇的建筑.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,4,8,5,2,7],[[0,1],[0,3],[2,4],[3,4],[2,2]]] → [2,5,-1,5,2]
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1156
 * https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/
 * 树状数组、二分查找、排序、栈、离线+最小堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2940.Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2940.%20Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/372/d/README.md
 */
public class LT2940FindBuildingWhereAliceAndBobCanMeet {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        return new Method1.Solution().leftmostBuildingQueries(heights, queries);
    }

    public int[] leftmostBuildingQueriesV2(int[] heights, int[][] queries) {
        return new Method2.Solution().leftmostBuildingQueries(heights, queries);
    }

    public int[] leftmostBuildingQueriesV3(int[] heights, int[][] queries) {
        return new Method3.Solution().leftmostBuildingQueries(heights, queries);
    }

    /**
     * 解法 1 · 树状数组
     * 两人要走到某一栋 $j ≥ max(a,b)$ 且严格高于较矮者（若较矮者就在右侧且已更矮，则可直接在右侧会面）。在线对每个询问扫右侧不可行， $q$ 与 $n$ 均为 $5 × 10^4$。 将询问按右端点从大到小处理，指针 $j$ 把 $r$ 右侧的楼插入树状数组：下标为离散化后的「高度后缀」，值是最小下标。查询「高度大于 $heights[l]$ 的最小下标」即为会面楼。
     * 时间复杂度 O((n + m) log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别为 heights 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2940.Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private final int inf = 1 << 30;
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
                Arrays.fill(c, inf);
            }

            public void update(int x, int v) {
                while (x <= n) {
                    c[x] = Math.min(c[x], v);
                    // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                    x += x & -x;
                }
            }

            public int query(int x) {
                // 2. 给 mi 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int mi = inf;
                while (x > 0) {
                    // 3. mi 是滚动维护的历史最小值。新候选 c[x] 不能改进时保留原值。
                    mi = Math.min(mi, c[x]);
                    x -= x & -x;
                }
                return mi == inf ? -1 : mi;
            }
        }

        public static class Solution {
            public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
                int n = heights.length;
                int m = queries.length;
                for (int i = 0; i < m; ++i) {
                    if (queries[i][0] > queries[i][1]) {
                        queries[i] = new int[] {queries[i][1], queries[i][0]};
                    }
                }
                Integer[] idx = new Integer[m];
                for (int i = 0; i < m; ++i) {
                    idx[i] = i;
                }
                Arrays.sort(idx, (i, j) -> queries[j][1] - queries[i][1]);
                int[] s = heights.clone();
                Arrays.sort(s);
                int[] ans = new int[m];
                int j = n - 1;
                BinaryIndexedTree tree = new BinaryIndexedTree(n);
                for (int i : idx) {
                    // 4. 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 3 → 0 → 2。
                    int l = queries[i][0], r = queries[i][1];
                    while (j > r) {
                        int k = n - Arrays.binarySearch(s, heights[j]) + 1;
                        tree.update(k, j);
                        --j;
                    }
                    if (l == r || heights[l] < heights[r]) {
                        ans[i] = r;
                    } else {
                        int k = n - Arrays.binarySearch(s, heights[l]);
                        ans[i] = tree.query(k);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、排序、栈
     * 时间 O(sort(q) + (q + n)log n)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2940.%20Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet
     */
    public static class Method2 {
        public static class Solution {
          // Similar to 2736. Maximum Sum Queries
          public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
            IndexedQuery[] indexedQueries = getIndexedQueries(queries);
            int[] ans = new int[queries.length];
            Arrays.fill(ans, -1);
            // Store indices (heightsIndex) of heights with heights[heightsIndex] in
            // descending order.
            List<Integer> stack = new ArrayList<>();

            // Iterate through queries and heights simultaneously.
            int heightsIndex = heights.length - 1;
            for (IndexedQuery indexedQuery : indexedQueries) {
              final int queryIndex = indexedQuery.queryIndex;
              final int a = indexedQuery.a;
              final int b = indexedQuery.b;
              if (a == b || heights[a] < heights[b]) {
                // 1. Alice and Bob are already in the same index (a == b) or
                // 2. Alice can jump from a -> b (heights[a] < heights[b]).
                ans[queryIndex] = b;
              } else {
                // Now, a < b and heights[a] >= heights[b].
                // Gradually add heights with an index > b to the monotonic stack.
                while (heightsIndex > b) {
                  // heights[heightsIndex] is a better candidate, given that
                  // heightsIndex is smaller than the indices in the stack and
                  // heights[heightsIndex] is larger or equal to the heights mapped in
                  // the stack.
                  while (!stack.isEmpty() && heights[stack.get(stack.size() - 1)] <= heights[heightsIndex])
                    stack.remove(stack.size() - 1);
                  // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [5] → [5,4] → [5,3] → [2]。
                  stack.add(heightsIndex--);
                }
                // Binary search to find the smallest index j such that j > b and
                // heights[j] > heights[a], thereby ensuring heights[t] > heights[b].
                final int j = lastGreater(stack, a, heights);
                if (j != -1)
                  ans[queryIndex] = stack.get(j);
              }
            }

            return ans;
          }

          private record IndexedQuery(int queryIndex, int a, int b){};

          // Returns the last index i in A s.t. heights[A.get(i)] is > heights[target].
          private int lastGreater(List<Integer> A, int target, int[] heights) {
            int l = -1;
            // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = A.size() - 1;
            while (l < r) {
              final int m = (l + r + 1) / 2;
              if (heights[A.get(m)] > heights[target])
                l = m;
              else
                r = m - 1;
            }
            return l;
          }

          private IndexedQuery[] getIndexedQueries(int[][] queries) {
            IndexedQuery[] indexedQueries = new IndexedQuery[queries.length];
            for (int i = 0; i < queries.length; ++i) {
              // Make sure that a <= b.
              final int a = Math.min(queries[i][0], queries[i][1]);
              final int b = Math.max(queries[i][0], queries[i][1]);
              indexedQueries[i] = new IndexedQuery(i, a, b);
            }
            Arrays.sort(indexedQueries, Comparator.comparing(IndexedQuery::b, Comparator.reverseOrder()));
            return indexedQueries;
          }
        }
    }

    /**
     * 解法 3 · 离线+最小堆
     * 下文把 $a_i$ 和 $b_i$ 简称为 $a$ 和 $b$。 不妨设 $a ≤ b$。 首先遍历 $queries$。如果 $a = b$ 或者 $heights[a] <heights[b]$，那么 Alice 可以直接跳到 Bob 的位置，即 $ans[i] = b$。 否则 $heights[a] ≥ heights[b]$，我们可以在位置 $b$ 记录「左边有个 $heights[a]$，它属于第 $i$ 个询问」，把数对 $(heights[a],i)$ 加到列表 $qs[b]$ 中。 然后遍历 $heights$，同时用一个最小堆维护上面说的记录：遍历到 $heights[i]$ 时，把 $qs[i]$ 中的数对全部加入最小堆中。
     * 时间复杂度：O(n + qlog q)，其中 n 为 heights 的长度，q 为 queries 的长度。 空间复杂度：O(n + q)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/372/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
                int[] ans = new int[queries.length];
                Arrays.fill(ans, -1);
                List<int[]>[] qs = new ArrayList[heights.length];
                Arrays.setAll(qs, i -> new ArrayList<>());

                for (int i = 0; i < queries.length; i++) {
                    int a = queries[i][0];
                    int b = queries[i][1];
                    // 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > b) {
                        int tmp = a;
                        a = b;
                        b = tmp; // 保证 a <= b
                    }
                    if (a == b || heights[a] < heights[b]) {
                        ans[i] = b; // a 直接跳到 b
                    } else {
                        qs[b].add(new int[]{heights[a], i}); // 离线询问
                    }
                }

                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                for (int i = 0; i < heights.length; i++) {
                    while (!pq.isEmpty() && pq.peek()[0] < heights[i]) {
                        // 堆顶的 heights[a] 可以跳到 heights[i]
                        ans[pq.poll()[1]] = i;
                    }
                    for (int[] q : qs[i]) {
                        pq.offer(q); // 后面再回答
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2940, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2940,\"name\":\"leftmostBuildingQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,4,8,5,2,7],[[0,1],[0,3],[2,4],[3,4],[2,2]]],\"expected\":[2,5,-1,5,2]},{\"inputs\":[[5,3,8,2,6,1,4,6],[[0,7],[3,5],[5,2],[3,0],[1,6]]],\"expected\":[7,6,-1,4,6]}]}";
}
