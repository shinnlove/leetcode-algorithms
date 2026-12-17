package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 224 · 基本计算器 / Basic Calculator · Hard
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #113
 * https://leetcode.cn/problems/basic-calculator/
 * 栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0224.Basic%20Calculator/README.md
 */
public class LT0224BasicCalculator {
    public int calculate(String s) {
        return new Method1.Solution().calculate(s);
    }

    /**
     * 解法 1 · 栈
     * 表达式含括号与正负号，不能从左到右直接累加。括号内是一段独立求和，需要在进入时保存外层结果与符号。 用栈在遇到 $($ 时压入当前 $ans$ 与 $sign$，括号内重新累计；遇到 $)$ 再弹出，把内层结果乘上外层符号后加回。数字按当前符号并入 $ans$。 我们用一个栈 $stk$ 来保存当前的计算结果和操作符，用一个变量 $sign$ 保存当前的符号，变量 $ans$ 保存最终的计算结果。 接下来，我们遍历字符串 $s$ 的每一个字符： - 如果当前字符是数字，那么我们用一个循环将后面的连续数字都读进来，然后用当前的符号将其加或者减到 $ans$ 中。 - 如果当前字符是 `'+'`，我们修改变量 $sign$ 为正号。 - 如果当前字符是 `'-'`，我们修改变量 $sign$ 为负号。 - 如果当前字符是 `'('`，我们把当前的 $ans$ 和 $sign$ 入栈，并分别置空置 1，重新开始计算新的 $ans$ 和 $sign$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0224.Basic%20Calculator/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calculate(String s) {
                // 表达式含括号与正负号，不能从左到右直接累加。括号内是一段独立求和，需要在进入时保存外层结果与符号。 用栈在遇到 ( 时压入当前 ans 与 sign，括号内重新累计；遇到 ) 再弹出，把内层结果乘上外层符号后加回。数字按当前符号并入 ans。
                Deque<Integer> stk = new ArrayDeque<>();
                int sign = 1;
                int ans = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    char c = s.charAt(i);
                    if (Character.isDigit(c)) {
                        int j = i;
                        int x = 0;
                        while (j < n && Character.isDigit(s.charAt(j))) {
                            x = x * 10 + s.charAt(j) - '0';
                            j++;
                        }
                        ans += sign * x;
                        i = j - 1;
                    } else if (c == '+') {
                        sign = 1;
                    } else if (c == '-') {
                        sign = -1;
                    } else if (c == '(') {
                        stk.push(ans);
                        stk.push(sign);
                        ans = 0;
                        sign = 1;
                    } else if (c == ')') {
                        ans = stk.pop() * ans + stk.pop();
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键、递归调用实现
     * 代码使用字符排序键、递归调用。与首解相比，省去双端队列、显式栈。 完整实现位于本题的 Java 文件。返回处 `return prenum + num * (isPlus ? 1 : -1)` 给出了这一版最终取值的位置。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0224_basic_calculator/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int i = 0;

            public int calculate(String s) {
                char[] ca = s.toCharArray();
                return helper(ca);
            }

            private int helper(char[] ca) {
                int num = 0;
                int prenum = 0;
                boolean isPlus = true;
                for (; i < ca.length; i++) {
                    char c = ca[i];
                    if (c != ' ') {
                        if (c >= '0' && c <= '9') {
                            if (num == 0) {
                                num = (c - '0');
                            } else {
                                num = num * 10 + c - '0';
                            }
                        } else if (c == '+') {
                            prenum += num * (isPlus ? 1 : -1);
                            isPlus = true;
                            num = 0;
                        } else if (c == '-') {
                            prenum += num * (isPlus ? 1 : -1);
                            num = 0;
                            isPlus = false;
                        } else if (c == '(') {
                            i++;
                            prenum += helper(ca) * (isPlus ? 1 : -1);
                            isPlus = true;
                            num = 0;
                        } else if (c == ')') {
                            return prenum + num * (isPlus ? 1 : -1);
                        }
                    }
                }
                return prenum + num * (isPlus ? 1 : -1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(224, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":224,\"name\":\"calculate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1 + 1\"],\"expected\":2},{\"inputs\":[\" 2-1 + 2 \"],\"expected\":3},{\"inputs\":[\"(1+(4+5+2)-3)+(6+8)\"],\"expected\":23}]}";
}
