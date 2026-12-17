package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Deque;
import java.util.ArrayDeque;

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
 * LeetCode 1432 · 改变一个整数能得到的最大差值 / Max Difference You Can Get From Changing an Integer · Medium
 * 配套笔记  ../LT_1432_贪心_改变一个整数能得到的最大差值.md
 * 手算样例 1（参数列表 → 参考结果）  [555] → 888
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1054
 * https://leetcode.cn/problems/max-difference-you-can-get-from-changing-an-integer/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
 */
public class LT1432MaxDifferenceYouCanGetFromChangingAnInteger {
    public int maxDiff(int num) {
        return new Method1.Solution().maxDiff(num);
    }

    /**
     * 解法 1 · 贪心
     * $num≤ 10^8$，数位很少。一次替换会改写所有相同数字，要让差值最大，应分别构造替换后的最大数与最小数。 最大数：从高位找到第一个不是 $9$ 的数字，把它全部换成 $9$。最小数：若首位不是 $1$，把该数字全换成 $1$；否则在后续位找一个不是 $0$ 或 $1$ 的数字换成 $0$，以免出现前导零或与首位冲突。 要想得到最大差值，那么我们应该拿到最大值与最小值，这样差值最大。 因此，我们先从高到低枚举 $nums$ 每个位置上的数，如果数字不为 `9`，就将所有该数字替换为 `9`，得到最大整数 $a$。 接下来，我们再从高到低枚举 $nums$ 每个位置上的数，首位不能为 `0`，因此如果首位不为 `1`，我们将其替换为 `1`；如果非首位，且数字不与首位相同，我们将其替换为 `0`，得到最大整数 $b$。 答案为差值 $a - b$。
     * 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 nums 为给定整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDiff(int num) {
                // num\le 10^8，数位很少。一次替换会改写所有相同数字，要让差值最大，应分别构造替换后的最大数与最小数。 最大数：从高位找到第一个不是 9 的数字，把它全部换成 9。最小数：若首位不是 1，把该数字全换成 1；否则在后续位找一个不是 0 或 1 的数字换成 0，以免出现前导零或与首位冲突。
                String a = String.valueOf(num);
                String b = a;
                for (int i = 0; i < a.length(); ++i) {
                    if (a.charAt(i) != '9') {
                        a = a.replace(a.charAt(i), '9');
                        break;
                    }
                }
                if (b.charAt(0) != '1') {
                    b = b.replace(b.charAt(0), '1');
                } else {
                    for (int i = 1; i < b.length(); ++i) {
                        if (b.charAt(i) != '0' && b.charAt(i) != '1') {
                            b = b.replace(b.charAt(i), '0');
                            break;
                        }
                    }
                }
                return Integer.parseInt(a) - Integer.parseInt(b);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(lognum)，空间 O(lognum)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1432.%20Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer
     */
    public static class Method2 {
        public static class Solution {
          public int maxDiff(int num) {
            final String s = String.valueOf(num);
            final int firstNot9 = firstNot(s, '9', '9');
            final int firstNot01 = firstNot(s, '0', '1');
            final String a = s.replace(s.charAt(firstNot9), '9');
            final String b = s.replace(s.charAt(firstNot01), firstNot01 == 0 ? '1' : '0');
            return Integer.parseInt(a) - Integer.parseInt(b);
          }

          private int firstNot(final String s, char a, char b) {
            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) != a && s.charAt(i) != b)
                return i;
            return 0;
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1432_max_difference_you_can_get_from_changing_an_integer/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxDiff(int num) {
                Deque<Integer> stack = new ArrayDeque<>();
                int xMax = 9;
                int yMax = 9;
                int xMin = 0;
                int yMin = 0;
                int min = 0;
                int max = 0;
                boolean areDigitsUnique = true;
                while (num != 0) {
                    if (!stack.isEmpty() && num % 10 != stack.peek()) {
                        areDigitsUnique = false;
                    }
                    // 样例 1 中，观察本行执行后 stack 的变化（节选）  [5] → [5,5] → [5,5,5]。
                    stack.push(num % 10);
                    num /= 10;
                    if (stack.peek() != 9) {
                        xMax = stack.peek();
                    }
                    if (stack.peek() > 1) {
                        xMin = stack.peek();
                    }
                }
                if (areDigitsUnique || stack.peek() == xMin) {
                    // Handles no leading zeros/non zero constraints.
                    yMin = 1;
                }
                while (!stack.isEmpty()) {
                    min = min * 10 + (stack.peek() == xMin ? yMin : stack.peek());
                    max = max * 10 + (stack.peek() == xMax ? yMax : stack.peek());
                    stack.pop();
                }
                return max - min;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1432, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1432,\"name\":\"maxDiff\",\"systemdesign\":false,\"examples\":[{\"inputs\":[555],\"expected\":888},{\"inputs\":[9],\"expected\":8}]}";
}
