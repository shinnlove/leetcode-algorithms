package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 1851 · 包含每个查询的最小区间 / Minimum Interval to Include Each Query · Hard
 * 配套笔记  ../LT_1851_高级查询数据结构_包含每个查询的最小区间.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,4],[3,6],[4,4]],[2,3,4,5]] → [3,3,1,4]
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1238
 * https://leetcode.cn/problems/minimum-interval-to-include-each-query/
 * 排序 + 离线查询 + 优先队列（小根堆）、Min 线段树 (Lazy Propagation)、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
 */
public class LT1851MinimumIntervalToIncludeEachQuery {
    public int[] minInterval(int[][] intervals, int[] queries) {
        return new Method1.Solution().minInterval(intervals, queries);
    }

    public int[] minIntervalV2(int[][] intervals, int[] queries) {
        return new Method2.Solution().minInterval(intervals, queries);
    }

    public int[] minIntervalV3(int[][] intervals, int[] queries) {
        return new Method3.Solution().minInterval(intervals, queries);
    }

    /**
     * 解法 1 · 排序 + 离线查询 + 优先队列（小根堆）
     * 每个询问求覆盖该点的最短区间长度。区间与询问均达 $10^5$，对每个点扫描全部区间不可行。 询问离线按坐标排序，区间按左端排序。用小根堆保存「已加入且可能覆盖当前询问」的 $(\text{长度},\text{右端})$：左端已越过询问的区间入堆，右端已不够的弹出。堆顶即为当前点的最短覆盖。
     * 时间复杂度 O(n log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 intervals 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] minInterval(int[][] intervals, int[] queries) {
                int n = intervals.length, m = queries.length;
                Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
                int[][] qs = new int[m][0];
                for (int i = 0; i < m; ++i) {
                    qs[i] = new int[] {queries[i], i};
                }
                Arrays.sort(qs, (a, b) -> a[0] - b[0]);
                int[] ans = new int[m];
                Arrays.fill(ans, -1);
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                int i = 0;
                for (int[] q : qs) {
                    while (i < n && intervals[i][0] <= q[0]) {
                        int a = intervals[i][0], b = intervals[i][1];
                        pq.offer(new int[] {b - a + 1, b});
                        ++i;
                    }
                    while (!pq.isEmpty() && pq.peek()[1] < q[0]) {
                        pq.poll();
                    }
                    if (!pq.isEmpty()) {
                        ans[q[1]] = pq.peek()[0];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Min 线段树 (Lazy Propagation)
     * For each query `q`, we need the length of the smallest interval `[l, r]` such that `l <= q <= r`. If no interval covers `q`, the answer is `-1`. This solution treats the number line as a set of discrete important points (all interval endpoints and all queries). Then it uses a segment tree that supports: - Range update: “For every point covered by this interval, the best (minimum) interval length might become smaller.” - Poi…
     * 时间: O((n + m)log k) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
     */
    public static class Method2 {
        public static class SegmentTree {
            int n;
            int[] tree;
            int[] lazy;

            SegmentTree(int N) {
                this.n = N;
                tree = new int[4 * N];
                lazy = new int[4 * N];
                Arrays.fill(tree, Integer.MAX_VALUE);
                Arrays.fill(lazy, Integer.MAX_VALUE);
            }

            void propagate(int treeidx, int lo, int hi) {
                if (lazy[treeidx] != Integer.MAX_VALUE) {
                    tree[treeidx] = Math.min(tree[treeidx], lazy[treeidx]);
                    if (lo != hi) {
                        lazy[2 * treeidx + 1] = Math.min(lazy[2 * treeidx + 1], lazy[treeidx]);
                        lazy[2 * treeidx + 2] = Math.min(lazy[2 * treeidx + 2], lazy[treeidx]);
                    }
                    lazy[treeidx] = Integer.MAX_VALUE;
                }
            }

            void update(int treeidx, int lo, int hi, int left, int right, int val) {
                propagate(treeidx, lo, hi);
                if (lo > right || hi < left) return;
                if (lo >= left && hi <= right) {
                    lazy[treeidx] = Math.min(lazy[treeidx], val);
                    propagate(treeidx, lo, hi);
                    return;
                }
                int mid = (lo + hi) / 2;
                update(2 * treeidx + 1, lo, mid, left, right, val);
                update(2 * treeidx + 2, mid + 1, hi, left, right, val);
                tree[treeidx] = Math.min(tree[2 * treeidx + 1], tree[2 * treeidx + 2]);
            }

            int query(int treeidx, int lo, int hi, int idx) {
                propagate(treeidx, lo, hi);
                if (lo == hi) return tree[treeidx];
                int mid = (lo + hi) / 2;
                if (idx <= mid) return query(2 * treeidx + 1, lo, mid, idx);
                else return query(2 * treeidx + 2, mid + 1, hi, idx);
            }

            void update(int left, int right, int val) {
                update(0, 0, n - 1, left, right, val);
            }

            int query(int idx) {
                return query(0, 0, n - 1, idx);
            }
        }

        public static class Solution {
            public int[] minInterval(int[][] intervals, int[] queries) {
                List<Integer> points = new ArrayList<>();
                for (int[] interval : intervals) {
                    // 样例 1 中，观察本行执行后 points 的变化（节选）  [1] → [1,4,2] → [1,4,2,4,3]。
                    points.add(interval[0]);
                    points.add(interval[1]);
                }
                for (int q : queries) {
                    points.add(q);
                }
                points = new ArrayList<>(new HashSet<>(points));
                Collections.sort(points);

                // Compress the points to indices
                Map<Integer, Integer> compress = new HashMap<>();
                for (int i = 0; i < points.size(); i++) {
                    compress.put(points.get(i), i);
                }

                // Create the segment tree
                SegmentTree segTree = new SegmentTree(points.size());

                // Update the segment tree with intervals
                for (int[] interval : intervals) {
                    int start = compress.get(interval[0]);
                    int end = compress.get(interval[1]);
                    int length = interval[1] - interval[0] + 1;
                    segTree.update(start, end, length);
                }

                // Query the segment tree for each query
                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; i++) {
                    int idx = compress.get(queries[i]);
                    int res = segTree.query(idx);
                    ans[i] = (res == Integer.MAX_VALUE) ? -1 : res;
                }

                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For each query value `q`, we want to find the smallest interval length among all intervals `[l, r]` that contain `q` (meaning `l <= q <= r`). If no interval contains `q`, we return `-1`. The brute force idea is very direct: - handle queries one by one - for a query, scan through every interval - whenever an interval covers the query, compute its length `r - l + 1` - keep the minimum length seen
     * 时间: O(m * n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] minInterval(int[][] intervals, int[] queries) {
                int[] res = new int[queries.length];
                int idx = 0;
                for (int q : queries) {
                    int cur = -1;
                    for (int[] interval : intervals) {
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                        int l = interval[0], r = interval[1];
                        if (l <= q && q <= r) {
                            if (cur == -1 || (r - l + 1) < cur) {
                                cur = r - l + 1;
                            }
                        }
                    }
                    res[idx++] = cur;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1851, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1851,\"name\":\"minInterval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4],[2,4],[3,6],[4,4]],[2,3,4,5]],\"expected\":[3,3,1,4]},{\"inputs\":[[[2,3],[2,5],[1,8],[20,25]],[2,19,5,22]],\"expected\":[2,-1,4,6]}]}";
}
