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
 * LeetCode 1827 · 最少操作使数组递增 / Minimum Operations to Make the Array Increasing · Easy
 * 配套笔记  ../LT_1827_贪心_最少操作使数组递增.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1]] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1228
 * https://leetcode.cn/problems/minimum-operations-to-make-the-array-increasing/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1827.Minimum%20Operations%20to%20Make%20the%20Array%20Increasing/README.md
 */
public class LT1827MinimumOperationsToMakeTheArrayIncreasing {
    public int minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 每次只能把某个元素加一，要使数组严格递增且操作尽量少。若对每个位置枚举最终取值，搜索空间过大。 从左到右，前缀的最大值已经确定了后一项的下界。记当前应为 $mx+1$，若 $v$ 不足则补到该值并计入差值，再把 $mx$ 更新为新的前缀最大。贪心一次扫描即可，因为多加只会抬高后续下界。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1827.Minimum%20Operations%20to%20Make%20the%20Array%20Increasing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums) {
                int ans = 0, mx = 0;
                for (int v : nums) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 3。
                    ans += Math.max(0, mx + 1 - v);
                    mx = Math.max(mx + 1, v);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1827, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1827,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1]],\"expected\":3},{\"inputs\":[[1,5,2,4,1]],\"expected\":14},{\"inputs\":[[8]],\"expected\":0}]}";
}
