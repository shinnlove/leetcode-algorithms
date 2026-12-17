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
 * LeetCode 3751 · 范围内总波动值 I / Total Waviness of Numbers in Range I · Medium
 * 配套笔记  ../LT_3751_数学与数论_范围内总波动值_I.md
 * 手算样例 1（参数列表 → 参考结果）  [120,130] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1310
 * https://leetcode.cn/problems/total-waviness-of-numbers-in-range-i/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3751.Total%20Waviness%20of%20Numbers%20in%20Range%20I/README.md
 */
public class LT3751TotalWavinessOfNumbersInRangeI {
    public int totalWaviness(int num1, int num2) {
        return new Method1.Solution().totalWaviness(num1, num2);
    }

    /**
     * 解法 1 · 模拟
     * 区间上界只有 $10^5$，逐个数拆位统计峰谷即可。位数不足 $3$ 的波动值为 $0$；中间位与左右严格比较后累加，再对 $[num1,num2]$ 求和。
     * 时间复杂度 O((num2 - num1 + 1) log num2)，空间复杂度 O(log num2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3751.Total%20Waviness%20of%20Numbers%20in%20Range%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalWaviness(int num1, int num2) {
                int ans = 0;
                for (int x = num1; x <= num2; x++) {
                    // 本轮对 ans 的贡献是 f(x)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f(x);
                }
                return ans;
            }

            private int f(int x) {
                int[] nums = new int[20];
                int m = 0;
                while (x > 0) {
                    nums[m++] = x % 10;
                    x /= 10;
                }
                if (m < 3) {
                    return 0;
                }
                int s = 0;
                for (int i = 1; i < m - 1; i++) {
                    if ((nums[i] > nums[i - 1] && nums[i] > nums[i + 1])
                        || (nums[i] < nums[i - 1] && nums[i] < nums[i + 1])) {
                        s++;
                    }
                }
                return s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3751, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3751,\"name\":\"totalWaviness\",\"systemdesign\":false,\"examples\":[{\"inputs\":[120,130],\"expected\":3},{\"inputs\":[198,202],\"expected\":3},{\"inputs\":[4848,4848],\"expected\":2}]}";
}
