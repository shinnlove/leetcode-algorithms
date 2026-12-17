package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2144 · 打折购买糖果的最小开销 / Minimum Cost of Buying Candies With Discount · Easy
 * 配套笔记  ../LT_2144_贪心_打折购买糖果的最小开销.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1246
 * https://leetcode.cn/problems/minimum-cost-of-buying-candies-with-discount/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
 */
public class LT2144MinimumCostOfBuyingCandiesWithDiscount {
    public int minimumCost(int[] cost) {
        return new Method1.Solution().minimumCost(cost);
    }

    /**
     * 解法 1 · 贪心
     * 每买两颗可免费获得一颗不超过二者较便宜者的糖。为让免费糖尽可能贵，应优先把贵的糖放进付费位置。枚举分组是多余的。 按价格降序排列后，每三颗中的第三颗免费，总开销为全部价格减去这些位置。 排序后用切片 $cost[2::3]$ 求和并从总和中减去。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是糖果数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumCost(int[] cost) {
                // 1. 先确定 cost 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(cost);
                int ans = 0;
                for (int i = cost.length - 1; i >= 0; i -= 3) {
                    // 2. 本轮对 ans 的贡献是 cost[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += cost[i];
                    if (i > 0) {
                        // 3. 本轮对 ans 的贡献是 cost[i - 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cost[i - 1];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2144, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2144,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":5},{\"inputs\":[[6,5,7,9,2,2]],\"expected\":23},{\"inputs\":[[5,5]],\"expected\":10}]}";
}
