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
 * LeetCode 678 · 有效的括号字符串 / Valid Parenthesis String · Medium
 * 配套笔记  ../LT_0678_贪心_有效的括号字符串.md
 * 星号可变，维护未匹配左括号数量范围。
 * 手算样例 1（参数列表 → 参考结果）  ["()"] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #183
 * https://leetcode.cn/problems/valid-parenthesis-string/
 * 动态规划、贪心 + 两遍扫描、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-parenthesis-string.md
 */
public class LT0678ValidParenthesisString {
    public boolean checkValidString(String s) {
        return new Method1.Solution().checkValidString(s);
    }

    public boolean checkValidStringV2(String s) {
        return new Method2.Solution().checkValidString(s);
    }

    public boolean checkValidStringV3(String s) {
        return new Method3.Solution().checkValidString(s);
    }

    /**
     * 解法 1 · 动态规划
     * `*` 可当左、右或空，判断整串是否合法。回溯三种选择在长度 $100$ 时偏慢。 区间 DP： $dp[i][j]$ 表示 $s[i..j]$ 是否合法。长度为 $1$ 仅 `*` 为真；更长则「两端能配对且内部合法」或在某处拆成两段合法串。 定义 $dp[i][j]$ 表示字符串 $s$ 中下标范围 $[i..j]$ 内的子串是否为有效括号字符串。答案为 $dp[0][n - 1]$。 子串长度为 $1$ 时，如果字符 $s[i]$ 为 `*`，则 $dp[i][i]$ 为 `true`，否则为 `false`。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkValidString(String s) {
                // * 可当左、右或空，判断整串是否合法。回溯三种选择在长度 100 时偏慢。 区间 DP： dp[i][j] 表示 s[i..j] 是否合法。长度为 1 仅 * 为真；更长则「两端能配对且内部合法」或在某处拆成两段合法串。
                int n = s.length();
                boolean[][] dp = new boolean[n][n];
                for (int i = 0; i < n; ++i) {
                    dp[i][i] = s.charAt(i) == '*';
                }
                for (int i = n - 2; i >= 0; --i) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        char a = s.charAt(i), b = s.charAt(j);
                        dp[i][j] = (a == '(' || a == '*') && (b == '*' || b == ')')
                            && (i + 1 == j || dp[i + 1][j - 1]);
                        for (int k = i; k < j && !dp[i][j]; ++k) {
                            dp[i][j] = dp[i][k] && dp[k + 1][j];
                        }
                    }
                }
                return dp[0][n - 1];
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 两遍扫描
     * 区间 DP 是立方。从左把 `(` 与 `*` 都当可匹配存量，遇 `)` 必须能减；再从右对 `)` 与 `*` 同样扫一遍。两遍都过则左右都能配平。 两遍扫描，第一遍从左往右，确定每一个右括号都可以成功配对，第二遍从右往左，确定每一个左括号都可以成功配对。 相似题目： - 2116. 判断一个括号字符串是否有效
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean checkValidString(String s) {
                // 区间 DP 是立方。从左把 ( 与 * 都当可匹配存量，遇 ) 必须能减；再从右对 ) 与 * 同样扫一遍。两遍都过则左右都能配平。
                int x = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) != ')') {
                        ++x;
                    } else if (x > 0) {
                        --x;
                    } else {
                        return false;
                    }
                }
                x = 0;
                for (int i = n - 1; i >= 0; --i) {
                    if (s.charAt(i) != '(') {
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
     * 解法 3 · 递归
     * 以 dfs(0, 0, s) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem asks whether a string containing `'('`, `')'`, and `'*'` can be interpreted as a valid parentheses string. The tricky part is `'*'`, because it can represent: - `'('` - `')'` - an empty string `''` Using recursion, we try all valid interpretations of the string while keeping track of how many opening parentheses are currently unmatched. The recursive function answers: "Is it possible to make the substring start…
     * 时间: O(3 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-parenthesis-string.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean checkValidString(String s) {

                return dfs(0, 0, s);
            }

            private boolean dfs(int i, int open, String s) {
                if (open < 0) return false;
                if (i == s.length()) return open == 0;

                if (s.charAt(i) == '(') {
                    return dfs(i + 1, open + 1, s);
                } else if (s.charAt(i) == ')') {
                    return dfs(i + 1, open - 1, s);
                } else {
                    return dfs(i + 1, open, s) ||
                           dfs(i + 1, open + 1, s) ||
                           dfs(i + 1, open - 1, s);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(678, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":678,\"name\":\"checkValidString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"()\"],\"expected\":true},{\"inputs\":[\"(*)\"],\"expected\":true},{\"inputs\":[\"(*))\"],\"expected\":true},{\"inputs\":[\"(\"],\"expected\":false}]}";
}
