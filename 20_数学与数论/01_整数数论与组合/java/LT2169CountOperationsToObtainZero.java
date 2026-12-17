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
 * LeetCode 2169 · 得到 0 的操作数 / Count Operations to Obtain Zero · Easy
 * 配套笔记  ../LT_2169_数学与数论_得到_0_的操作数.md
 * 手算样例 1（参数列表 → 参考结果）  [2,3] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1488
 * https://leetcode.cn/problems/count-operations-to-obtain-zero/
 * 模拟、数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
 */
public class LT2169CountOperationsToObtainZero {
    public int countOperations(int num1, int num2) {
        return new Method1.Solution().countOperations(num1, num2);
    }

    public int countOperationsV2(int num1, int num2) {
        return new Method2.Solution().countOperations(num1, num2);
    }

    /**
     * 解法 1 · 模拟
     * 每次从较大数中减去较小数，直到一方为 $0$，这与辗转相减相同。数值不超过 $10^4$，直接模拟步数可接受。 循环中比较 $num1$ 与 $num2$，减去较小者并计数。 任一方为 $0$ 时返回计数。
     * 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为 num1 和 num2 的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countOperations(int num1, int num2) {
                int ans = 0;
                for (; num1 != 0 && num2 != 0; ++ans) {
                    // 边界自测  令 num1 恰好等于 num2，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (num1 >= num2) {
                        num1 -= num2;
                    } else {
                        num2 -= num1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 方法一在两数相差很大时会减许多次。辗转相减可改成辗转相除：一次加上商、把被减数换成余数。 步数降到 $O(log m)$，与欧几里得算法同阶。
     * 时间复杂度 O(log m)，空间复杂度 O(1)。其中 m 为 num1 和 num2 的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countOperations(int num1, int num2) {
                int ans = 0;
                while (num1 != 0 && num2 != 0) {
                    // 边界自测  令 num1 恰好等于 num2，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (num1 >= num2) {
                        ans += num1 / num2;
                        num1 %= num2;
                    } else {
                        ans += num2 / num1;
                        num2 %= num1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2169, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2169,\"name\":\"countOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,3],\"expected\":3},{\"inputs\":[10,10],\"expected\":1}]}";
}
