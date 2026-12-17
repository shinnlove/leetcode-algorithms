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
 * LeetCode 2008 · 出租车的最大盈利 / Maximum Earnings From Taxi · Medium
 * 配套笔记  ../LT_2008_二分查找_出租车的最大盈利.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[2,5,4],[1,5,1]]] → 7
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1839
 * https://leetcode.cn/problems/maximum-earnings-from-taxi/
 * 记忆化搜索 + 二分查找、动态规划 + 二分查找、Iterate start
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
 */
public class LT2008MaximumEarningsFromTaxi {
    public long maxTaxiEarnings(int n, int[][] rides) {
        return new Method1.Solution().maxTaxiEarnings(n, rides);
    }

    public long maxTaxiEarningsV2(int n, int[][] rides) {
        return new Method2.Solution().maxTaxiEarnings(n, rides);
    }

    public long maxTaxiEarningsV3(int n, int[][] rides) {
        return new Method3.Solution().maxTaxiEarnings(n, rides);
    }

    /**
     * 解法 1 · 记忆化搜索 + 二分查找
     * 乘客按起点排序后，第 $i$ 单只与「起点 $≥ end_i$」的后续乘客相容。 $m ≤ 3 × 10^4$，枚举子集不可行；状态只需「从第 $i$ 单开始的最大收益」。 不接则转移到 $i+1$，接则二分找到第一个 $start ≥ end_i$ 的下标 $j$，收益为路程加小费再加 $dfs(j)$。 记忆化后每个 $i$ 计算一次，总时间 $O(m log m)$。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int[][] rides;
            private Long[] f;

            public long maxTaxiEarnings(int n, int[][] rides) {
                Arrays.sort(rides, (a, b) -> a[0] - b[0]);
                m = rides.length;
                f = new Long[m];
                this.rides = rides;
                return dfs(0);
            }

            private long dfs(int i) {
                if (i >= m) {
                    return 0;
                }
                if (f[i] != null) {
                    return f[i];
                }
                int[] r = rides[i];
                // 1. 样例 1 中，观察本行执行后 st 的变化（节选）  1 → 2。
                int st = r[0], ed = r[1], tip = r[2];
                int j = search(ed, i + 1);
                // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return f[i] = Math.max(dfs(i + 1), dfs(j) + ed - st + tip);
            }

            private int search(int x, int l) {
                int r = m;
                while (l < r) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (rides[mid][0] >= x) {
                        // 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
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
     * 方法一按起点排序，并从末尾填一张后缀表。这里改按终点排序， $f[i]$ 表示考虑前 $i$ 单的最大收益，转移无后效。 不接为 $f[i-1]$；接则二分最后一个终点 $≤ start_i$ 的位置 $j$。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maxTaxiEarnings(int n, int[][] rides) {
                Arrays.sort(rides, (a, b) -> a[1] - b[1]);
                int m = rides.length;
                long[] f = new long[m + 1];
                for (int i = 1; i <= m; ++i) {
                    int[] r = rides[i - 1];
                    // 1. 样例 1 中，观察本行执行后 st 的变化（节选）  2 → 1。
                    int st = r[0], ed = r[1], tip = r[2];
                    int j = search(rides, st + 1, i);
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i - 1], f[j] + ed - st + tip);
                }
                return f[m];
            }

            private int search(int[][] nums, int x, int r) {
                int l = 0;
                while (l < r) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid][1] >= x) {
                        // 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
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
     * 解法 3 · Iterate start
     * 时间 O(n + ／rides／)，空间 O(n + ／rides／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
     */
    public static class Method3 {
        public static class Solution {
          public long maxTaxiEarnings(int n, int[][] rides) {
            List<Pair<Integer, Integer>>[] endToStartAndEarns = new List[n + 1];
            // dp[i] := the maximum dollars you can earn ending in i
            long[] dp = new long[n + 1];

            for (int i = 1; i <= n; ++i)
              endToStartAndEarns[i] = new ArrayList<>();

            for (int[] ride : rides) {
              final int start = ride[0];
              final int end = ride[1];
              final int tip = ride[2];
              final int earn = end - start + tip;
              endToStartAndEarns[end].add(new Pair<>(start, earn));
            }

            for (int i = 1; i <= n; ++i) {
              dp[i] = dp[i - 1];
              for (Pair<Integer, Integer> pair : endToStartAndEarns[i]) {
                final int start = pair.getKey();
                final int earn = pair.getValue();
                // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i] = Math.max(dp[i], dp[start] + earn);
              }
            }

            return dp[n];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2008, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2008,\"name\":\"maxTaxiEarnings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[2,5,4],[1,5,1]]],\"expected\":7},{\"inputs\":[20,[[1,6,1],[3,10,2],[10,12,3],[11,12,2],[12,15,2],[13,18,1]]],\"expected\":20}]}";
}
