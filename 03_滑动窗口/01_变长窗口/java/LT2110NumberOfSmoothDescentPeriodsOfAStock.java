package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2110 · 股票平滑下跌阶段的数目 / Number of Smooth Descent Periods of a Stock · Medium
 * 配套笔记  ../LT_2110_滑动窗口_股票平滑下跌阶段的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,1,4]] → 7
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1145
 * https://leetcode.cn/problems/number-of-smooth-descent-periods-of-a-stock/
 * 双指针、动态规划、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2110.Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2110.%20Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/272/c/2110.md
 */
public class LT2110NumberOfSmoothDescentPeriodsOfAStock {
    public long getDescentPeriods(int[] prices) {
        return new Method1.Solution().getDescentPeriods(prices);
    }

    public long getDescentPeriodsV2(int[] prices) {
        return new Method2.Solution().getDescentPeriods(prices);
    }

    public long getDescentPeriodsV3(int[] prices) {
        return new Method3.Solution().getDescentPeriods(prices);
    }

    /**
     * 解法 1 · 双指针
     * 平滑下降阶段是一段连续下标，且相邻元素恰好相差 $1$。长度为 $L$ 的阶段包含 $L(L+1)/2$ 个非空子段。若枚举所有子数组再验证，时间为 $O(n^2)$，在 $n≤ 10^5$ 时不可行。 最长平滑段互不重叠、可贪心切分：从左端尽量向右延伸，直到相邻差不再为 $1$，该段的子段数可直接用公式计算。 双指针 $i$、 $j$ 划出每一段，累加三角形数后再从 $j$ 开始下一段。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2110.Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long getDescentPeriods(int[] prices) {
                long ans = 0;
                int n = prices.length;
                for (int i = 0, j = 0; i < n; i = j) {
                    j = i + 1;
                    while (j < n && prices[j - 1] - prices[j] == 1) {
                        ++j;
                    }
                    // 样例 1 中，观察本行执行后 cnt 的变化（节选）  3 → 1。
                    int cnt = j - i;
                    ans += (1L + cnt) * cnt / 2;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2110.%20Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock
     */
    public static class Method2 {
        public static class Solution {
          public long getDescentPeriods(int[] prices) {
            long ans = 1; // prices[0]
            int dp = 1;

            for (int i = 1; i < prices.length; ++i) {
              if (prices[i] == prices[i - 1] - 1)
                ++dp;
              else
                dp = 1;
              // 本轮对 ans 的贡献是 dp。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += dp;
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 状态递推
     * 题意：计算 $prices$ 有多少个连续子数组是连续递减的。
     * 时间复杂度：O(n)，其中 n 是 prices 的长度。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/272/c/2110.md
     */
    public static class Method3 {
        public static class Solution {
            public long getDescentPeriods(int[] prices) {
                long ans = 0;
                int dec = 0;
                for (int i = 0; i < prices.length; i++) {
                    if (i > 0 && prices[i] == prices[i - 1] - 1) {
                        dec++; // 连续递减
                    } else {
                        dec = 1; // 连续递减中断，重新统计
                    }
                    ans += dec; // dec 是右端点为 i 的连续递减子数组个数
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2110, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2110,\"name\":\"getDescentPeriods\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1,4]],\"expected\":7},{\"inputs\":[[8,6,7,7]],\"expected\":4},{\"inputs\":[[1]],\"expected\":1}]}";
}
