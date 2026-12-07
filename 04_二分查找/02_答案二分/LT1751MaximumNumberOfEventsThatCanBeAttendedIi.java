package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 1751 · 最多可以参加的会议数目 II / Maximum Number of Events That Can Be Attended II · Hard
 * 04_二分查找 / 02_答案二分 · 全局 #1245
 * https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended-ii/
 * 记忆化搜索 + 二分查找、动态规划 + 二分查找、记忆化、动态规划、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1751.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II
 */
public class LT1751MaximumNumberOfEventsThatCanBeAttendedIi {
    public int maxValue(int[][] events, int k) {
        return new Method1.Solution().maxValue(events, k);
    }

    public int maxValueV2(int[][] events, int k) {
        return new Method2.Solution().maxValue(events, k);
    }

    public int maxValueV3(int[][] events, int k) {
        return new Method3.Solution().maxValue(events, k);
    }

    /**
     * 解法 1 · 记忆化搜索 + 二分查找
     * 最多参加 $k$ 个不重叠会议，价值和最大。按开始时间排序后，选或不选当前会议，下一场可用二分定位。 $dfs(i,k)$ 表示从第 $i$ 场起还剩 $k$ 次机会。不选走 $i+1$；选则在结束日后二分第一个可参加的 $j$，并加上价值。记忆化避免重复状态。
     * 时间复杂度 O(n log n + nk)，空间复杂度 O(nk)。其中 n 为会议数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] events;
            private int[][] f;
            private int n;

            public int maxValue(int[][] events, int k) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(events, (a, b) -> a[0] - b[0]);
                this.events = events;
                n = events.length;
                f = new int[n][k + 1];
                return dfs(0, k);
            }

            private int dfs(int i, int k) {
                if (i >= n || k <= 0) {
                    return 0;
                }
                if (f[i][k] != 0) {
                    return f[i][k];
                }
                int j = search(events, events[i][1], i + 1);
                int ans = Math.max(dfs(i + 1, k), dfs(j, k - 1) + events[i][2]);
                return f[i][k] = ans;
            }

            private int search(int[][] events, int x, int lo) {
                int l = lo, r = n;
                while (l < r) {
                    int mid = (l + r) >> 1;
                    if (events[mid][0] > x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 + 二分查找
     * 方法一按开始时间排序，并从末尾填一张后缀表。这里改按结束时间排序， $f[i][j]$ 为前 $i$ 个会议选 $j$ 个的最大价值，转移时二分最后一个不冲突的会议。
     * 时间复杂度 O(n log n + nk)，空间复杂度 O(nk)。其中 n 为会议数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxValue(int[][] events, int k) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(events, (a, b) -> a[1] - b[1]);
                int n = events.length;
                int[][] f = new int[n + 1][k + 1];
                for (int i = 1; i <= n; ++i) {
                    int st = events[i - 1][0], val = events[i - 1][2];
                    int p = search(events, st, i - 1);
                    for (int j = 1; j <= k; ++j) {
                        f[i][j] = Math.max(f[i - 1][j], f[p][j - 1] + val);
                    }
                }
                return f[n][k];
            }

            private int search(int[][] events, int x, int hi) {
                int l = 0, r = hi;
                while (l < r) {
                    int mid = (l + r) >> 1;
                    if (events[mid][1] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 3 · 记忆化、动态规划、排序
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间 O(nklog n)，空间 O(nk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1751.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II
     */
    public static class Method3 {
        public static class Solution {
          public int maxValue(int[][] events, int k) {
            Integer[][] mem = new Integer[events.length][k + 1];
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(events, Comparator.comparingInt((int[] event) -> event[0])
                                    .thenComparing((int[] event) -> event[1]));
            return maxValue(events, 0, k, mem);
          }

          private int maxValue(int[][] events, int i, int k, Integer[][] mem) {
            if (k == 0 || i == events.length)
              return 0;
            if (mem[i][k] != null)
              return mem[i][k];

            // Binary search `events` to find the first index j
            // s.t. events[j][0] > events[i][1].
            final int j = firstGreaterEqual(events, i + 1, events[i][1] + 1);
            return mem[i][k] = Math.max(events[i][2] + maxValue(events, j, k - 1, mem),
                                        maxValue(events, i + 1, k, mem));
          }

          // Finds the first index l s.t events[l][0] >= target.
          private int firstGreaterEqual(int[][] events, int l, int target) {
            int r = events.length;
            while (l < r) {
              final int m = (l + r) / 2;
              if (events[m][0] >= target)
                r = m;
              else
                l = m + 1;
            }
            return l;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1751, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1751,\"name\":\"maxValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,4],[3,4,3],[2,3,1]],2],\"expected\":7},{\"inputs\":[[[1,2,4],[3,4,3],[2,3,10]],2],\"expected\":10},{\"inputs\":[[[1,1,1],[2,2,2],[3,3,3],[4,4,4]],3],\"expected\":9}]}";
}
