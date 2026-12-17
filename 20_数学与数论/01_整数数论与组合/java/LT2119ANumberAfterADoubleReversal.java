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
 * LeetCode 2119 · 反转两次的数字 / A Number After a Double Reversal · Easy
 * 配套笔记  ../LT_2119_数学与数论_反转两次的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [526] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1097
 * https://leetcode.cn/problems/a-number-after-a-double-reversal/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2119.A%20Number%20After%20a%20Double%20Reversal/README.md
 */
public class LT2119ANumberAfterADoubleReversal {
    public boolean isSameAfterReversals(int num) {
        return new Method1.Solution().isSameAfterReversals(num);
    }

    /**
     * 解法 1 · 数学
     * 反转整数会丢掉前导零，因而第二次反转能否回到原数，取决于第一次是否丢掉了末尾零。对 $num$ 做两次真实反转即可验证，但数字范围虽不大，仍可直接看数位性质。 若 $num=0$，两次反转仍为 $0$。否则，第一次反转丢掉末尾零当且仅当 $num$ 含因子 $10$，即个位为 $0$。 因此当且仅当 $num=0$ 或 $num\bmod 10\neq 0$ 时答案为真。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2119.A%20Number%20After%20a%20Double%20Reversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isSameAfterReversals(int num) {
                return num == 0 || num % 10 != 0;
            }
        }
    }


    /**
     * 解法 2 · Heuristic
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2119.%20A%20Number%20After%20a%20Double%20Reversal
     */
    public static class Method2 {
        public static class Solution {
          public boolean isSameAfterReversals(int num) {
            final int reversed1 = getReversed(num);
            final int reversed2 = getReversed(reversed1);
            return reversed2 == num;
          }

          private int getReversed(int num) {
            int reversed = 0;
            while (num > 0) {
              // reversed 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
              reversed = reversed * 10 + num % 10;
              num /= 10;
            }
            return reversed;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2119, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2119,\"name\":\"isSameAfterReversals\",\"systemdesign\":false,\"examples\":[{\"inputs\":[526],\"expected\":true},{\"inputs\":[1800],\"expected\":false},{\"inputs\":[0],\"expected\":true}]}";
}
