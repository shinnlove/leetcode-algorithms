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
 * LeetCode 2116 · 判断一个括号字符串是否有效 / Check if a Parentheses String Can Be Valid · Medium
 * 配套笔记  ../LT_2116_栈与队列_判断一个括号字符串是否有效.md
 * 手算样例 1（参数列表 → 参考结果）  ["))()))","010100"] → true
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #900
 * https://leetcode.cn/problems/check-if-a-parentheses-string-can-be-valid/
 * 贪心 + 两次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2116.Check%20if%20a%20Parentheses%20String%20Can%20Be%20Valid/README.md
 */
public class LT2116CheckIfAParenthesesStringCanBeValid {
    public boolean canBeValid(String s, String locked) {
        return new Method1.Solution().canBeValid(s, locked);
    }

    /**
     * 解法 1 · 贪心 + 两次遍历
     * 可变括号可改成任一方向，锁定括号则不能改。奇数长度无法两两匹配，直接判否。若枚举每个可变位置的方向，状态数为指数级，不可行。 从左向右看，每个前缀中「可当作左括号的位置」不得少于右括号；从右向左对称。锁定的左括号必须向右匹配，锁定的右括号必须向左匹配，可变位置在对应方向上均可充当匹配方。 为此先排除奇数长度，再做两次扫描：向右时将 `'('` 或未锁定位置计入余额，遇到锁定的 `')'` 则消耗；向左时角色对调。任一次余额不足即无效。 我们观察发现，奇数长度的字符串一定不是有效的括号字符串，因为无论怎么匹配，都会剩下一个括号。因此，如果字符串 $s$ 的长度是奇数，提前返回 $false$。 接下来，我们进行两次遍历。 第一次从左到右，判断所有的 `'('` 括号是否可以被 `')'` 或者可变括号匹配，如果不可以，直接返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2116.Check%20if%20a%20Parentheses%20String%20Can%20Be%20Valid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canBeValid(String s, String locked) {
                // 可变括号可改成任一方向，锁定括号则不能改。奇数长度无法两两匹配，直接判否。若枚举每个可变位置的方向，状态数为指数级，不可行。 从左向右看，每个前缀中「可当作左括号的位置」不得少于右括号；从右向左对称。锁定的左括号必须向右匹配，锁定的右括号必须向左匹配，可变位置在对应方向上均可充当匹配方。 为此先排除奇数长度，再做两次扫描：向右时将 '(' 或未锁定位置计入余额，遇到锁定的 ')' 则消耗；向左时角色对调。任一次余额不足即无效。
                int n = s.length();
                if (n % 2 == 1) {
                    return false;
                }
                int x = 0;
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '(' || locked.charAt(i) == '0') {
                        ++x;
                    } else if (x > 0) {
                        --x;
                    } else {
                        return false;
                    }
                }
                x = 0;
                for (int i = n - 1; i >= 0; --i) {
                    if (s.charAt(i) == ')' || locked.charAt(i) == '0') {
                        ++x;
                    } else if (x > 0) {
                        --x;
                    } else {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 反转顺序、递归调用实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2116.%20Check%20if%20a%20Parentheses%20String%20Can%20Be%20Valid
     */
    public static class Method2 {
        public static class Solution {
          public boolean canBeValid(String s, String locked) {
            if (s.length() % 2 == 1)
              return false;

            return check(s, locked, true) && check(new StringBuilder(s).reverse().toString(),
                                                   new StringBuilder(locked).reverse().toString(), false);
          }

          private boolean check(final String s, final String locked, boolean isForward) {
            int changeable = 0;
            int l = 0;
            int r = 0;

            for (int i = 0; i < s.length(); ++i) {
              final char c = s.charAt(i);
              final char lock = locked.charAt(i);
              if (lock == '0')
                ++changeable;
              else if (c == '(')
                ++l;
              else // c == ')'
                ++r;
              if (isForward && changeable + l - r < 0)
                return false;
              if (!isForward && changeable + r - l < 0)
                return false;
            }

            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2116, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2116,\"name\":\"canBeValid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"))()))\",\"010100\"],\"expected\":true},{\"inputs\":[\"()()\",\"0000\"],\"expected\":true},{\"inputs\":[\")\",\"0\"],\"expected\":false},{\"inputs\":[\"(((())(((())\",\"111111010111\"],\"expected\":true}]}";
}
