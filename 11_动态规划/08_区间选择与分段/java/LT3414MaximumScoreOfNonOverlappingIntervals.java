package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 3414 · 不重叠区间的最大得分 / Maximum Score of Non-overlapping Intervals · Hard
 * 配套笔记  ../LT_3414_动态规划_不重叠区间的最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]] → [2,3]
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #780
 * https://leetcode.cn/problems/maximum-score-of-non-overlapping-intervals/
 * 排序 + 二分查找 + 动态规划、记忆化、动态规划、二分查找、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
 */
public class LT3414MaximumScoreOfNonOverlappingIntervals {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        return new Method1.Solution().maximumWeight(intervals);
    }

    public int[] maximumWeightV2(List<List<Integer>> intervals) {
        return new Method2.Solution().maximumWeight(intervals);
    }

    public int[] maximumWeightV3(List<List<Integer>> intervals) {
        return new Method3.Solution().maximumWeight(intervals);
    }

    /**
     * 解法 1 · 排序 + 二分查找 + 动态规划
     * 在加权区间中选出至多四个互不重叠的区间，使权重和最大，并在同分时取字典序最小的下标序列。 $n≤ 5× 10^4$，子集枚举不可行。 这是带「最多选 $4$ 个」限制的加权区间调度。按左端点排序后，下一个不冲突区间可用二分找到。 状态 $(i,k)$ 表示从第 $i$ 个区间起还能再选 $k$ 个。转移为「跳过」或「选中并跳到 $nxt[i]$」。同时比较权重与下标序列，保证字典序最小。 我们先把区间复制出来并记下原始下标，再按左端点从小到大排序。对每个区间 $i$，用二分找到第一个左端点严格大于 $i$ 右端点的位置 $nxt[i]$（端点重合视为重叠）。 令 $f[i][k]$ 表示从第 $i$ 个区间起最多再选 $k$ 个区间能得到的最大权重，并用 $g[i][k]$ 保存对应的字典序最小下标序列。从后往前转移：不选第 $i$ 个区间则继承 $f[i+1][k]$；选中则把原始下标插入 $g[nxt[i]][k-1]$，并加上当前权重。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。最多选择 4 个区间，插入与比较下标序列的代价可视为常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maximumWeight(List<List<Integer>> intervals) {
                // 在加权区间中选出至多四个互不重叠的区间，使权重和最大，并在同分时取字典序最小的下标序列。 n\le 5\times 10^4，子集枚举不可行。 这是带「最多选 4 个」限制的加权区间调度。按左端点排序后，下一个不冲突区间可用二分找到。 状态 (i,k) 表示从第 i 个区间起还能再选 k 个。转移为「跳过」或「选中并跳到 nxt[i]」。同时比较权重与下标序列，保证字典序最小。
                int n = intervals.size();
                int[][] arr = new int[n][4];
                for (int i = 0; i < n; ++i) {
                    List<Integer> e = intervals.get(i);
                    arr[i] = new int[] {e.get(0), e.get(1), e.get(2), i};
                }
                Arrays.sort(arr,
                    (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
                int[] nxt = new int[n];
                for (int i = 0; i < n; ++i) {
                    nxt[i] = search(arr, arr[i][1], i + 1);
                }
                long[][] f = new long[n + 1][5];
                int[][][] g = new int[n + 1][5][];
                for (int k = 0; k < 5; ++k) {
                    g[n][k] = new int[0];
                }
                for (int i = n - 1; i >= 0; --i) {
                    g[i][0] = new int[0];
                    for (int k = 1; k < 5; ++k) {
                        long s1 = f[i + 1][k];
                        int[] a1 = g[i + 1][k];
                        long s2 = f[nxt[i]][k - 1] + arr[i][2];
                        int[] a2 = insert(g[nxt[i]][k - 1], arr[i][3]);
                        if (s2 > s1 || (s2 == s1 && less(a2, a1))) {
                            f[i][k] = s2;
                            g[i][k] = a2;
                        } else {
                            f[i][k] = s1;
                            g[i][k] = a1;
                        }
                    }
                }
                // 1. 需要交出的状态是 g[0][4]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return g[0][4];
            }

            private int search(int[][] arr, int x, int l) {
                int r = arr.length;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 2 → 1 → 4。
                    int mid = (l + r) >> 1;
                    if (arr[mid][0] > x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }

            private int[] insert(int[] a, int x) {
                int n = a.length;
                int[] b = new int[n + 1];
                int i = 0;
                while (i < n && a[i] < x) {
                    b[i] = a[i];
                    ++i;
                }
                b[i] = x;
                while (i < n) {
                    b[i + 1] = a[i];
                    ++i;
                }
                return b;
            }

            private boolean less(int[] a, int[] b) {
                int m = Math.min(a.length, b.length);
                for (int i = 0; i < m; ++i) {
                    if (a[i] != b[i]) {
                        // 3. 需要交出的状态是 a[i] < b[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                        return a[i] < b[i];
                    }
                }
                return a.length < b.length;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、二分查找
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
     */
    public static class Method2 {
        public static class Solution {
          public int[] maximumWeight(List<List<Integer>> intervals) {
            // Convert input to Interval objects
            List<Interval> indexedIntervals = new ArrayList<>();
            for (int i = 0; i < intervals.size(); ++i) {
              List<Integer> interval = intervals.get(i);
              indexedIntervals.add(new Interval(interval.get(0), interval.get(1), interval.get(2), i));
            }
            indexedIntervals.sort(Comparator.comparingInt(Interval::left));
            T[][] memo = new T[indexedIntervals.size()][5];
            return dp(indexedIntervals, memo, 0, 4).selected.stream().mapToInt(Integer::intValue).toArray();
          }

          private record T(long weight, List<Integer> selected) {}
          private record Interval(int left, int right, int weight, int originalIndex) {}

          private T dp(List<Interval> intervals, T[][] memo, int i, int quota) {
            if (i == intervals.size() || quota == 0)
              return new T(0, List.of());
            if (memo[i][quota] != null)
              // 1. 需要交出的状态是 memo[i][quota]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return memo[i][quota];

            T skip = dp(intervals, memo, i + 1, quota);

            Interval interval = intervals.get(i);
            final int j = findFirstGreater(intervals, i + 1, interval.right);
            T nextRes = dp(intervals, memo, j, quota - 1);

            List<Integer> newSelected = new ArrayList<>(nextRes.selected);
            newSelected.add(interval.originalIndex);
            Collections.sort(newSelected);
            T pick = new T(interval.weight + nextRes.weight, newSelected);
            return memo[i][quota] =
                       (pick.weight > skip.weight ||
                        (pick.weight == skip.weight && compareLists(pick.selected, skip.selected) < 0))
                           ? pick
                           : skip;
          }

          // Binary searches the first interval that starts after `rightBoundary`.
          private int findFirstGreater(List<Interval> intervals, int startFrom, int rightBoundary) {
            // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  6 → 5 → 6 → 4。
            int l = startFrom;
            int r = intervals.size();
            while (l < r) {
              final int m = (l + r) / 2;
              if (intervals.get(m).left > rightBoundary)
                r = m;
              else
                l = m + 1;
            }
            return l;
          }

          // Compares two lists of integers lexicographically.
          private int compareLists(List<Integer> list1, List<Integer> list2) {
            final int minSize = Math.min(list1.size(), list2.size());
            for (int i = 0; i < minSize; ++i) {
              final int comparison = Integer.compare(list1.get(i), list2.get(i));
              if (comparison != 0)
                return comparison;
            }
            return Integer.compare(list1.size(), list2.size());
          }
        }
    }

    /**
     * 解法 3 · 二分查找、排序
     * 本题是 1235. 规划兼职工作 的带约束版本，请先完成那题，并阅读 我的题解。 本题约束至多选 $4$ 个区间，那么在 1235 题的基础上，额外加个参数（维度）$j$，即定义 $f[i+1][j]$ 表示在下标 $[0,i]$ 中选至多 $j$ 个不重叠区间的最大总和。（这些区间已按照右端点排序） 和 1235 题一样，状态转移方程为 $$ f[i+1][j] = max(f[i][j], f[k+1][j-1]+weight_i) $$ 其中 $k$ 是最大的满足右端点严格小于第 $i$ 个区间左端点的区间下标，不存在时为 $-1$。 初始值 $f[0][j]=0$，答案为 $f[n][4]$。 本题需要额外维护所选区间的字典序最小下标序列。我们可以在 $f$ 中额外维护下标数组，并修改计算 $max$ 的逻辑，具体见代码。
     * 时间复杂度：O(n(log n + k^2))，其中 n 是 nums 的长度，k=4。注意下标排序是 O(k) 的，因为最后一个数前面的数都是有序的，而标准库在处理小数组时，用到的排序是插入排序，在这种情况下插入排序是 O(k) 的。 空间复杂度：O(nk^2)。有 O(nk) 个状态，每个状态需要 O(k) 的空间保存下标列表。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            private record Tuple(int l, int r, int weight, int i) {}

            private record Pair(long sum, List<Integer> id) {}

            public int[] maximumWeight(List<List<Integer>> intervals) {
                int n = intervals.size();
                Tuple[] a = new Tuple[n];
                for (int i = 0; i < n; i++) {
                    List<Integer> interval = intervals.get(i);
                    a[i] = new Tuple(interval.get(0), interval.get(1), interval.get(2), i);
                }
                Arrays.sort(a, (p, q) -> p.r - q.r);

                Pair[][] f = new Pair[n + 1][5];
                Arrays.setAll(f[0], i -> new Pair(0, new ArrayList<>()));
                for (int i = 0; i < n; i++) {
                    Tuple t = a[i];
                    int k = search(a, i, t.l);
                    f[i + 1][0] = new Pair(0, new ArrayList<>());
                    for (int j = 1; j < 5; j++) {
                        // 1. 样例 1 中，观察本行执行后 s1 的变化（节选）  0 → 0 → 0 → 0。
                        long s1 = f[i][j].sum;
                        long s2 = f[k + 1][j - 1].sum + t.weight;
                        // 2. 边界自测  令 s1 恰好等于 s2，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (s1 > s2) {
                            f[i + 1][j] = f[i][j];
                            continue;
                        }
                        List<Integer> newId = new ArrayList<>(f[k + 1][j - 1].id);
                        newId.add(t.i);
                        Collections.sort(newId);
                        if (s1 == s2 && compareLists(f[i][j].id, newId) < 0) {
                            newId = f[i][j].id;
                        }
                        f[i + 1][j] = new Pair(s2, newId);
                    }
                }
                return f[n][4].id.stream().mapToInt(v -> v).toArray();
            }

            // 返回 r < upper 的最大下标
            private int search(Tuple[] a, int right, int upper) {
                int left = -1;
                while (left + 1 < right) {
                    int mid = (left + right) >>> 1;
                    if (a[mid].r < upper) {
                        left = mid;
                    } else {
                        right = mid;
                    }
                }
                return left;
            }

            // 比较两个 List 的字典序
            private int compareLists(List<Integer> a, List<Integer> b) {
                for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                    if (!a.get(i).equals(b.get(i))) {
                        return a.get(i) - b.get(i);
                    }
                }
                return a.size() - b.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3414, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3414,\"name\":\"maximumWeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]],\"expected\":[2,3]},{\"inputs\":[[[5,8,1],[6,7,7],[4,7,3],[9,10,6],[7,8,2],[11,14,3],[3,5,5]]],\"expected\":[1,3,5,6]}]}";
}
