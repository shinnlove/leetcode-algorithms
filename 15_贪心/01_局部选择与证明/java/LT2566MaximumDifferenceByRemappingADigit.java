package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 2566 · 替换一个数字后的最大差值 / Maximum Difference by Remapping a Digit · Easy
 * 配套笔记  ../LT_2566_贪心_替换一个数字后的最大差值.md
 * 手算样例 1（参数列表 → 参考结果）  [11891] → 99009
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #941
 * https://leetcode.cn/problems/maximum-difference-by-remapping-a-digit/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2566.Maximum%20Difference%20by%20Remapping%20a%20Digit/README.md
 */
public class LT2566MaximumDifferenceByRemappingADigit {
    public int minMaxDifference(int num) {
        return new Method1.Solution().minMaxDifference(num);
    }

    /**
     * 解法 1 · 贪心
     * 把某一种数字一律改成另一个数字，分别得到尽可能大与尽可能小的结果，求二者之差。位数很少，枚举被改数字与目标数字亦可，但最优改法是确定的。 最小数把最高位那种数字全部改成 $0$；最大数把从左起第一个非 $9$ 的数字全部改成 $9$。若已全是 $9$，最大值就是自身。 我们先将数字转为字符串 $s$。 要得到最小值，我们只需要将找到字符串 $s$ 的第一个数字 $s[0]$，然后把字符串中所有的 $s[0]$ 替换成 $0$ 即可。 要得到最大值，我们需要找到字符串 $s$ 中第一个不是 $9$ 的数字 $s[i]$，然后把字符串中所有的 $s[i]$ 替换成 $9$ 即可。 最后返回最大值和最小值的差即可。
     * 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为数字 num 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2566.Maximum%20Difference%20by%20Remapping%20a%20Digit/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMaxDifference(int num) {
                String s = String.valueOf(num);
                int mi = Integer.parseInt(s.replace(s.charAt(0), '0'));
                for (char c : s.toCharArray()) {
                    if (c != '9') {
                        return Integer.parseInt(s.replace(c, '9')) - mi;
                    }
                }
                return num - mi;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2566.%20Maximum%20Difference%20by%20Remapping%20a%20Digit
     */
    public static class Method2 {
        public static class Solution {
          public int minMaxDifference(int num) {
            final String s = String.valueOf(num);
            final char to9 = s.charAt(firstNotNineIndex(s));
            final char to0 = s.charAt(0);
            return getMax(new StringBuilder(s), to9) - getMin(new StringBuilder(s), to0);
          }

          private int firstNotNineIndex(final String s) {
            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) != '9')
                return i;
            return 0;
          }

          private int getMax(StringBuilder sb, char to9) {
            for (int i = 0; i < sb.length(); ++i)
              if (sb.charAt(i) == to9)
                sb.setCharAt(i, '9');
            return Integer.parseInt(sb.toString());
          }

          private int getMin(StringBuilder sb, char to0) {
            for (int i = 0; i < sb.length(); ++i)
              if (sb.charAt(i) == to0)
                sb.setCharAt(i, '0');
            return Integer.parseInt(sb.toString());
          }
        }
    }


    /**
     * 解法 3 · 乘除取位实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2566.java
     */
    public static class Method3 {
        public static class Solution {
        public int minMaxDifference(int num) {
            List<Integer> digits = new ArrayList<>();
            while (num != 0) {
                // 1. 样例 1 中，观察本行执行后 digits 的变化（节选）  [1] → [1,9] → [1,9,8] → [1,9,8,1]。
                digits.add(num % 10);
                num /= 10;
            }
            // 2. 给 toReplace 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int toReplace = Integer.MAX_VALUE;
            List<Integer> maxDigits = new ArrayList<>();
            for (int i = digits.size() - 1; i >= 0; i--) {
                if (toReplace == Integer.MAX_VALUE && digits.get(i) != 9) {
                    toReplace = digits.get(i);
                    maxDigits.add(9);
                } else if (digits.get(i) == toReplace) {
                    maxDigits.add(9);
                } else {
                    maxDigits.add(digits.get(i));
                }
            }
            int max = 0;
            int times = 1;
            for (int i = maxDigits.size() - 1; i >= 0; i--) {
                max += maxDigits.get(i) * times;
                times *= 10;
            }

            toReplace = Integer.MIN_VALUE;
            List<Integer> minDigits = new ArrayList<>();
            for (int i = digits.size() - 1; i >= 0; i--) {
                if (toReplace == Integer.MIN_VALUE && digits.get(i) != 0) {
                    toReplace = digits.get(i);
                    minDigits.add(0);
                } else if (digits.get(i) == toReplace) {
                    minDigits.add(0);
                } else {
                    minDigits.add(digits.get(i));
                }
            }
            int min = 0;
            times = 1;
            for (int i = minDigits.size() - 1; i >= 0; i--) {
                min += minDigits.get(i) * times;
                times *= 10;
            }
            return max - min;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2566, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2566,\"name\":\"minMaxDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[11891],\"expected\":99009},{\"inputs\":[90],\"expected\":99}]}";
}
