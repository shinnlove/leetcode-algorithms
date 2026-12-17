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
 * LeetCode 2830 · 销售利润最大化 / Maximize the Profit as the Salesman · Medium
 * 配套笔记  ../LT_2830_二分查找_销售利润最大化.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[0,0,1],[0,2,2],[1,3,2]]] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1630
 * https://leetcode.cn/problems/maximize-the-profit-as-the-salesman/
 * 排序 + 二分查找 + 动态规划、动态规划、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
 */
public class LT2830MaximizeTheProfitAsTheSalesman {
    public int maximizeTheProfit(int n, List<List<Integer>> offers) {
        return new Method1.Solution().maximizeTheProfit(n, offers);
    }

    public int maximizeTheProfitV2(int n, List<List<Integer>> offers) {
        return new Method2.Solution().maximizeTheProfit(n, offers);
    }

    public int maximizeTheProfitV3(int n, List<List<Integer>> offers) {
        return new Method3.Solution().maximizeTheProfit(n, offers);
    }

    /**
     * 解法 1 · 排序 + 二分查找 + 动态规划
     * 房屋不能重叠出售，要约之间存在先后约束。按结束位置排序后， $f[i]$ 表示前 $i$ 个要约的最大收益：不选第 $i$ 个则继承 $f[i-1]$，选则需找到最后一个结束位置不超过其起点的要约。结束位置单调，故该前驱可用二分在 $O(log n)$ 内定位。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是购买要约的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximizeTheProfit(int n, List<List<Integer>> offers) {
                offers.sort((a, b) -> a.get(1) - b.get(1));
                n = offers.size();
                int[] f = new int[n + 1];
                int[] g = new int[n];
                for (int i = 0; i < n; ++i) {
                    g[i] = offers.get(i).get(1);
                }
                for (int i = 1; i <= n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 o 的变化（节选）  [0,0,1] → [0,2,2] → [1,3,2]。
                    var o = offers.get(i - 1);
                    int j = search(g, o.get(0));
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i - 1], f[j] + o.get(2));
                }
                return f[n];
            }

            private int search(int[] nums, int x) {
                int l = 0, r = nums.length;
                while (l < r) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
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
     * 解法 2 · 动态规划
     * 时间 O(n + ／offers／)，空间 O(n + ／offers／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
     */
    public static class Method2 {
        public static class Solution {
          public int maximizeTheProfit(int n, List<List<Integer>> offers) {
            // dp[i] := the maximum amount of gold of selling the first i houses
            int[] dp = new int[n + 1];
            List<Pair<Integer, Integer>>[] endToStartAndGolds = new List[n];

            for (int i = 0; i < n; ++i)
              endToStartAndGolds[i] = new ArrayList<>();

            for (List<Integer> offer : offers) {
              final int start = offer.get(0);
              final int end = offer.get(1);
              final int gold = offer.get(2);
              endToStartAndGolds[end].add(new Pair<>(start, gold));
            }

            for (int end = 1; end <= n; ++end) {
              // Get at least the same gold as selling the first `end - 1` houses.
              dp[end] = dp[end - 1];
              for (Pair<Integer, Integer> pair : endToStartAndGolds[end - 1]) {
                final Integer start = pair.getKey();
                final Integer gold = pair.getValue();
                // 写入 dp[end] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[end] = Math.max(dp[end], dp[start] + gold);
              }
            }

            return dp[n];
          }
        }
    }

    /**
     * 解法 3 · 位运算
     * 详见 动态规划入门：从记忆化搜索到递推【基础算法精讲 17】 定义 $f[i+1]$ 表示销售编号不超过 $i$ 的房屋的最大盈利。 考虑编号为 $i$ 的房屋卖或不卖： - 不卖，有 $f[i+1]=f[i]$。 - 卖，那么遍历所有 $end_j=i$ 的购买请求，有 $f[i+1] = max (f[start_j]+gold_j)$。为了方便遍历，可以先把所有 $end$ 相同的数据归类。 - 两种情况取最大值。 初始值 $f[0]=0$。 最终答案为 $f[n]$。
     * 时间复杂度：O(n+m)，其中 m 为 offers 的长度。 空间复杂度：O(n+m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximizeTheProfit(int n, List<List<Integer>> offers) {
                List<int[]>[] groups = new ArrayList[n];
                Arrays.setAll(groups, i -> new ArrayList<>());
                for (List<Integer> offer : offers) {
                    groups[offer.get(1)].add(new int[]{offer.get(0), offer.get(2)});
                }

                int[] f = new int[n + 1];
                for (int end = 0; end < n; end++) {
                    f[end + 1] = f[end];
                    for (int[] p : groups[end]) {
                        // 写入 f[end + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[end + 1] = Math.max(f[end + 1], f[p[0]] + p[1]);
                    }
                }
                return f[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2830, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2830,\"name\":\"maximizeTheProfit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,0,1],[0,2,2],[1,3,2]]],\"expected\":3},{\"inputs\":[5,[[0,0,1],[0,2,10],[1,3,2]]],\"expected\":10}]}";
}
