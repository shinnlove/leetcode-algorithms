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
 * LeetCode 670 · 最大交换 / Maximum Swap · Medium
 * 配套笔记  ../LT_0670_数学与数论_最大交换.md
 * 允许任意交换一次，优先改进最靠左位置。
 * 手算样例 1（参数列表 → 参考结果）  [2736] → 7236
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #281
 * https://leetcode.cn/problems/maximum-swap/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0670.Maximum%20Swap/README.md
 */
public class LT0670MaximumSwap {
    public int maximumSwap(int num) {
        return new Method1.Solution().maximumSwap(num);
    }

    /**
     * 解法 1 · 贪心
     * 至多交换两位使整数最大。枚举所有交换是平方级，位数很少也能更好。 从右往左记下每位右侧最大值下标；再从左往右找第一处 $s[i]<s[d[i]]$ 并交换。高位尽早换成更大数字。 我们先将数字转为字符串 $s$，然后从右往左遍历字符串 $s$，用数组或哈希表 $d$ 记录每个数字右侧的最大数字的位置（可以是数字本身的位置）。 接着从左到右遍历 $d$，如果 $s[i] \lt s[d[i]]$，则进行交换，并退出遍历的过程。 最后将字符串 $s$ 转为数字，即为答案。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(log M)，空间复杂度 O(log M)。其中 M 是数字 num 的取值范围。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0670.Maximum%20Swap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumSwap(int num) {
                // 至多交换两位使整数最大。枚举所有交换是平方级，位数很少也能更好。 从右往左记下每位右侧最大值下标；再从左往右找第一处 s[i]<s[d[i]] 并交换。高位尽早换成更大数字。
                char[] s = String.valueOf(num).toCharArray();
                int n = s.length;
                int[] d = new int[n];
                for (int i = 0; i < n; ++i) {
                    d[i] = i;
                }
                for (int i = n - 2; i >= 0; --i) {
                    if (s[i] <= s[d[i + 1]]) {
                        d[i] = d[i + 1];
                    }
                }
                for (int i = 0; i < n; ++i) {
                    int j = d[i];
                    if (s[i] < s[j]) {
                        char t = s[i];
                        s[i] = s[j];
                        s[j] = t;
                        break;
                    }
                }
                return Integer.parseInt(String.valueOf(s));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(670, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":670,\"name\":\"maximumSwap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2736],\"expected\":7236},{\"inputs\":[9973],\"expected\":9973}]}";
}
