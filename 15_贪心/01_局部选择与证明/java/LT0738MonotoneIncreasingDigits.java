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
 * LeetCode 738 · 单调递增的数字 / Monotone Increasing Digits · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1420
 * https://leetcode.cn/problems/monotone-increasing-digits/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0738.Monotone%20Increasing%20Digits/README.md
 */
public class LT0738MonotoneIncreasingDigits {
    public int monotoneIncreasingDigits(int n) {
        return new Method1.Solution().monotoneIncreasingDigits(n);
    }

    /**
     * 解法 1 · 贪心
     * 求不超过 $n$ 的最大各位非降数。从 $n$ 向下逐个检查位数过多；需要直接改数字本身。 从高位找到第一处下降后，若只把后面改成 $9$，前面可能仍大于原数。应把下降处左侧连续偏大的位都减一，直到重新非降，再把右侧全部置 $9$，得到的是不超过 $n$ 的最大非降数。 先扫到第一处 $s[i-1]>s[i]$，再回退减一，最后把 $i$ 之后写成 $9$。位数为 $O(log n)$。
     * 时间复杂度 O(log n)，空间复杂度 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0738.Monotone%20Increasing%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int monotoneIncreasingDigits(int n) {
                char[] s = String.valueOf(n).toCharArray();
                int i = 1;
                for (; i < s.length && s[i - 1] <= s[i]; ++i)
                    ;
                if (i < s.length) {
                    for (; i > 0 && s[i - 1] > s[i]; --i) {
                        --s[i - 1];
                    }
                    ++i;
                    for (; i < s.length; ++i) {
                        s[i] = '9';
                    }
                }
                return Integer.parseInt(String.valueOf(s));
            }
        }
    }


    /**
     * 解法 2 · 乘除取位实现
     * 代码使用乘除取位。与首解相比，省去字符排序键。 完整实现位于本题的 Java 文件。返回处 `return n` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0738_monotone_increasing_digits/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int monotoneIncreasingDigits(int n) {
                for (int i = 10; n / i > 0; i *= 10) {
                    int digit = (n / i) % 10;
                    int endnum = n % i;
                    int firstendnum = endnum * 10 / i;
                    if (digit > firstendnum) {
                        n -= endnum + 1;
                    }
                }
                return n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(738, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":738,\"name\":\"monotoneIncreasingDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":9},{\"inputs\":[1234],\"expected\":1234},{\"inputs\":[332],\"expected\":299}]}";
}
