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
 * LeetCode 3730 · 跳跃燃烧的最大卡路里 / Maximum Calories Burnt from Jumps · Medium
 * 配套笔记  ../LT_3730_贪心_跳跃燃烧的最大卡路里.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,7,9]] → 181
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1724
 * https://leetcode.cn/problems/maximum-calories-burnt-from-jumps/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3730.Maximum%20Calories%20Burnt%20from%20Jumps/README.md
 */
public class LT3730MaximumCaloriesBurntFromJumps {
    public long maxCaloriesBurnt(int[] heights) {
        return new Method1.Solution().maxCaloriesBurnt(heights);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 消耗是相邻高度差的平方，从 $0$ 起跳且不能返回地面。差的平方对两端极值更敏感，排序后在最高与最低之间交替跳跃，可使每一步的落差尽量大。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3730.Maximum%20Calories%20Burnt%20from%20Jumps/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxCaloriesBurnt(int[] heights) {
                // 1. 先确定 heights 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(heights);
                long ans = 0;
                int pre = 0;
                // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int r = heights.length - 1;
                for (int l = 0; l < r; ++l, --r) {
                    ans += 1L * (heights[r] - pre) * (heights[r] - pre);
                    ans += 1L * (heights[l] - heights[r]) * (heights[l] - heights[r]);
                    pre = heights[l];
                }
                ans += 1L * (heights[r] - pre) * (heights[r] - pre);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3730, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3730,\"name\":\"maxCaloriesBurnt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,7,9]],\"expected\":181},{\"inputs\":[[5,2,4]],\"expected\":38},{\"inputs\":[[3,3]],\"expected\":9}]}";
}
