package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 2470 · 最小公倍数等于 K 的子数组数目 / Number of Subarrays With LCM Equal to K · Medium
 * 配套笔记  ../LT_2470_数学与数论_最小公倍数等于_K_的子数组数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,2,7,1],6] → 4
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1935
 * https://leetcode.cn/problems/number-of-subarrays-with-lcm-equal-to-k/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
 */
public class LT2470NumberOfSubarraysWithLcmEqualToK {
    public int subarrayLCM(int[] nums, int k) {
        return new Method1.Solution().subarrayLCM(nums, k);
    }

    /**
     * 解法 1 · 枚举
     * $n ≤ 1000$，可以从每个左端点向右扫描。某个元素不能整除 $k$ 时，包含它的连续段的最小公倍数也不可能是 $k$，因此立刻停止。停止之前，运行中的最小公倍数始终整除 $k$，从而不超过 $k$。若先把两数相乘再除以最大公约数， $a × b$ 会在真正的最小公倍数仍不超过 $2^{31}-1$ 时溢出，把本不是 $k$ 的段误判为答案。
     * 时间复杂度 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarrayLCM(int[] nums, int k) {
                int ans = 0;
                for (int i = 0; i < nums.length; ++i) {
                    int a = 1;
                    for (int j = i; j < nums.length; ++j) {
                        if (k % nums[j] != 0) {
                            break;
                        }
                        a = lcm(a, nums[j]);
                        if (a == k) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }

            private int lcm(int a, int b) {
                return a / gcd(a, b) * b;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2470, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2470,\"name\":\"subarrayLCM\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,2,7,1],6],\"expected\":4},{\"inputs\":[[3],2],\"expected\":0}]}";
}
