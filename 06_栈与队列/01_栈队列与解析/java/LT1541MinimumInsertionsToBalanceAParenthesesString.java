package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 1541 · 平衡括号字符串的最少插入次数 / Minimum Insertions to Balance a Parentheses String · Medium
 * 配套笔记  ../LT_1541_栈与队列_平衡括号字符串的最少插入次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["(()))"] → 1
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #801
 * https://leetcode.cn/problems/minimum-insertions-to-balance-a-parentheses-string/
 * 贪心、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1541.Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1541.%20Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String
 */
public class LT1541MinimumInsertionsToBalanceAParenthesesString {
    public int minInsertions(String s) {
        return new Method1.Solution().minInsertions(s);
    }

    public int minInsertionsV2(String s) {
        return new Method2.Solution().minInsertions(s);
    }

    /**
     * 解法 1 · 贪心
     * 合法括号要求每个 '(' 配两个连续的 ')'。 $n≤ 10^5$，反复扫描插入位置不如一次贪心。 从左到右维护尚未匹配的左括号个数 $x$。遇到 '(' 则 $x$ 加一；遇到 ')' 时，若不是成对则先插入一个右括号。此时若没有左括号可配，再插入一个 '('，否则消耗一个 $x$。扫完后每个剩余的左括号还要补两个 ')'。 我们用 $x$ 表示字符串中待匹配的左括号的数量，初始时为 $0$。遍历字符串 $s$： 如果遇到左括号，则 $x$ 的值加 $1$；如果遇到右括号，我们分情况讨论： - 如果有两个连续的右括号，那么我们先让指针往后移动一位；否则，我们需要插入一个右括号，使得出现两个连续的右括号，因此插入次数加 $1$； - 如果 $x = 0$，说明当前没有待匹配的左括号，我们需要插入一个左括号，用于匹配上面准备好的两个连续的右括号，因此插入次数加 $1$；否则，我们让 $x$ 的值减 $1$。 然后指针往后移动一位，继续下一次遍历。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1541.Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minInsertions(String s) {
                // 合法括号要求每个 '(' 配两个连续的 ')'。 n\le 10^5，反复扫描插入位置不如一次贪心。 从左到右维护尚未匹配的左括号个数 x。遇到 '(' 则 x 加一；遇到 ')' 时，若不是成对则先插入一个右括号。此时若没有左括号可配，再插入一个 '('，否则消耗一个 x。扫完后每个剩余的左括号还要补两个 ')'。
                int ans = 0, x = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '(') {
                        ++x;
                    } else {
                        if (i < n - 1 && s.charAt(i + 1) == ')') {
                            ++i;
                        } else {
                            ++ans;
                        }
                        if (x == 0) {
                            ++ans;
                        } else {
                            --x;
                        }
                    }
                }
                ans += x << 1;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1541.%20Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String
     */
    public static class Method2 {
        public static class Solution {
          public int minInsertions(String s) {
            int neededRight = 0;  // Increment by 2 for each '('.
            int missingLeft = 0;  // Increment by 1 for each missing '('.
            int missingRight = 0; // Increment by 1 for each missing ')'.

            for (final char c : s.toCharArray())
              if (c == '(') {
                if (neededRight % 2 == 1) {
                  // e.g. "()(..."
                  ++missingRight;
                  --neededRight;
                }
                // 样例 1 中，观察本行执行后 neededRight 的变化（节选）  2 → 4。
                neededRight += 2;
              } else if (--neededRight < 0) { // c == ')'
                // e.g. "()))..."
                ++missingLeft;
                neededRight += 2;
              }

            return neededRight + missingLeft + missingRight;
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1541.java
     */
    public static class Method3 {
        public static class Solution {
        /**
         * There are only a few cases:
         * 1. when we encounter '(', always push it onto the stack;
         * 2. when we encounter ')':
         *          if there's nothing on the stack, then we need to insert one open paren,
         *          then check if the one character following this ')' is another ')' or not, if not, we need to insert one more closed parent;
         * 3. after going through all characters in the string, we need to iterate through all characters remaining on the stack which must be all open paren '(':
         *          for each, we'll have to insert two closed parent
         */
        public int minInsertions(String s) {
            int insertions = 0;
            Deque<Character> stack = new LinkedList<>();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '(') {
                    // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [(] → [(,(]。
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) {
                        //this is to insert an open paren '('
                        insertions++;
                    } else {
                        stack.pop();
                    }
                    if (i < s.length() - 1 && s.charAt(i + 1) == ')') {
                        i++;
                    } else {
                        //this is to insert a closed paren ')'
                        insertions++;
                    }
                }
            }
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stack.isEmpty()) {
                insertions += 2;
                stack.pop();
            }
            return insertions;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1541, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1541,\"name\":\"minInsertions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(()))\"],\"expected\":1},{\"inputs\":[\"())\"],\"expected\":0},{\"inputs\":[\"))())(\"],\"expected\":3}]}";
}
