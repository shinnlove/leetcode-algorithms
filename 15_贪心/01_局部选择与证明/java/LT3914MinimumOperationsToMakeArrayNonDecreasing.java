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
 * LeetCode 3914 · 使数组非递减需要的最小累计值 / Minimum Operations to Make Array Non Decreasing · Medium
 * 配套笔记  ../LT_3914_贪心_使数组非递减需要的最小累计值.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,3,2,1]] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1523
 * https://leetcode.cn/problems/minimum-operations-to-make-array-non-decreasing/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
 */
public class LT3914MinimumOperationsToMakeArrayNonDecreasing {
    public long minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 贪心
     * 每次只允许把某个元素加一，使数组非降。从左到右若出现下降，后面的元素必须至少抬到前一个的高度，且抬高不会影响更左侧已满足的关系。 因此对每一对相邻元素 $(a,b)$，若 $a>b$，贡献恰为 $a-b$，否则为 $0$。把这些局部差额求和即为最少操作次数。 $n≤ 10^5$，一次线性扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minOperations(int[] nums) {
                long ans = 0;
                for (int i = 1; i < nums.length; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 2。
                    ans += Math.max(nums[i - 1] - nums[i], 0);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3914, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3914,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,3,2,1]],\"expected\":2},{\"inputs\":[[5,1,2,3]],\"expected\":4}]}";
}
