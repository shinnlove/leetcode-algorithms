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
 * LeetCode 12 · 整数转罗马数字 / Integer to Roman · Medium
 * 配套笔记  ../LT_0012_数学与数论_整数转罗马数字.md
 * 按数值从大到小贪心拼罗马数字。
 * 手算样例 1（参数列表 → 参考结果）  [3749] → "MMMDCCXLIX"
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #108
 * https://leetcode.cn/problems/integer-to-roman/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
 */
public class LT0012IntegerToRoman {
    public String intToRoman(int num) {
        return new Method1.Solution().intToRoman(num);
    }

    /**
     * 解法 1 · 贪心
     * 按千、百、十、个分别查表，再单独处理 $4$、 $9$ 的减法写法，在 $1 ≤ num ≤ 3999$ 的范围内可以接受，但普通累加与减法形式要分成两套规则，分支多、容易遗漏。 注意到，若把 $CM=900$、 $CD=400$、 $XC=90$ 等也视为独立面额，罗马数字就变成一组从大到小的固定面值。题目保证表示唯一，因此每次选取还能放下的最大面额一定合法。我们按面额从大到小扫描，当前剩余值不小于该面额时便减去并拼接对应符号。 我们可以先将所有可能的符号 $cs$ 和对应的数值 $vs$ 列出来，然后从大到小枚举每个数值 $vs[i]$，每次尽可能多地使用该数值对应的符号 $cs[i]$，直到数字 $num$ 变为 $0$。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为符号的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String intToRoman(int num) {
                // 按千、百、十、个分别查表，再单独处理 4、 9 的减法写法，在 1 \le num \le 3999 的范围内可以接受，但普通累加与减法形式要分成两套规则，分支多、容易遗漏。 注意到，若把 CM=900、 CD=400、 XC=90 等也视为独立面额，罗马数字就变成一组从大到小的固定面值。题目保证表示唯一，因此每次选取还能放下的最大面额一定合法。我们按面额从大到小扫描，当前剩余值不小于该面额时便减去并拼接对应符号。
                List<String> cs
                    = Arrays.asList("M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I");
                List<Integer> vs = Arrays.asList(1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1);
                StringBuilder ans = new StringBuilder();
                for (int i = 0, n = cs.size(); i < n; ++i) {
                    while (num >= vs.get(i)) {
                        // 样例 1 中，观察本行执行后 num 的变化（节选）  2749 → 1749 → 749 → 249。
                        num -= vs.get(i);
                        ans.append(cs.get(i));
                    }
                }
                return ans.toString();
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * Java 时间 O(1)，空间 O(1)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0012_integer_to_roman/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String intToRoman(int num) {
                StringBuilder sb = new StringBuilder();
                int m = 1000;
                int c = 100;
                int x = 10;
                int i = 1;
                num = numerals(sb, num, m, ' ', ' ', 'M');
                num = numerals(sb, num, c, 'M', 'D', 'C');
                num = numerals(sb, num, x, 'C', 'L', 'X');
                numerals(sb, num, i, 'X', 'V', 'I');
                return sb.toString();
            }

            private int numerals(StringBuilder sb, int num, int one, char cTen, char cFive, char cOne) {
                // 样例 1 中，观察本行执行后 div 的变化（节选）  3 → 7 → 4 → 9。
                int div = num / one;
                switch (div) {
                    case 9:
                        sb.append(cOne);
                        sb.append(cTen);
                        break;
                    case 8:
                        sb.append(cFive);
                        sb.append(cOne);
                        sb.append(cOne);
                        sb.append(cOne);
                        break;
                    case 7:
                        sb.append(cFive);
                        sb.append(cOne);
                        sb.append(cOne);
                        break;
                    case 6:
                        sb.append(cFive);
                        sb.append(cOne);
                        break;
                    case 5:
                        sb.append(cFive);
                        break;
                    case 4:
                        sb.append(cOne);
                        sb.append(cFive);
                        break;
                    case 3:
                        sb.append(cOne);
                        sb.append(cOne);
                        sb.append(cOne);
                        break;
                    case 2:
                        sb.append(cOne);
                        sb.append(cOne);
                        break;
                    case 1:
                        sb.append(cOne);
                        break;
                    default:
                        break;
                }
                return num - (div * one);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(12, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":12,\"name\":\"intToRoman\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3749],\"expected\":\"MMMDCCXLIX\"},{\"inputs\":[58],\"expected\":\"LVIII\"},{\"inputs\":[1994],\"expected\":\"MCMXCIV\"}]}";
}
