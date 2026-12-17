package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 2275 · 按位与结果大于零的最长组合 / Largest Combination With Bitwise AND Greater Than Zero · Medium
 * 配套笔记  ../LT_2275_位运算_按位与结果大于零的最长组合.md
 * 手算样例 1（参数列表 → 参考结果）  [[16,17,71,62,12,24,14]] → 4
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1779
 * https://leetcode.cn/problems/largest-combination-with-bitwise-and-greater-than-zero/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2275.Largest%20Combination%20With%20Bitwise%20AND%20Greater%20Than%20Zero/README.md
 */
public class LT2275LargestCombinationWithBitwiseAndGreaterThanZero {
    public int largestCombination(int[] candidates) {
        return new Method1.Solution().largestCombination(candidates);
    }

    /**
     * 解法 1 · 位运算
     * 子集的按位与大于 $0$，当且仅当存在某一比特在子集中全为 $1$。要子集尽量大，等价于某一比特上 $1$ 的个数的最大值。 $n ≤ 10^5$，枚举子集不可行。 对每一位 $i$，统计 $x>>i\&1$ 的个数，取最大。位数由最大值决定，不超过 $24$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 candidates 的长度和数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2275.Largest%20Combination%20With%20Bitwise%20AND%20Greater%20Than%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestCombination(int[] candidates) {
                int mx = Arrays.stream(candidates).max().getAsInt();
                int m = Integer.SIZE - Integer.numberOfLeadingZeros(mx);
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    int cnt = 0;
                    for (int x : candidates) {
                        // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                        cnt += x >> i & 1;
                    }
                    // 2. ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    ans = Math.max(ans, cnt);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2275, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2275,\"name\":\"largestCombination\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[16,17,71,62,12,24,14]],\"expected\":4},{\"inputs\":[[8,8]],\"expected\":2}]}";
}
