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
 * LeetCode 856 · 括号的分数 / Score of Parentheses · Medium
 * 配套笔记  ../LT_0856_栈与队列_括号的分数.md
 * 按嵌套与相邻规则计算分数。
 * 手算样例 1（参数列表 → 参考结果）  ["()"] → 1
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #376
 * https://leetcode.cn/problems/score-of-parentheses/
 * 计数、递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0856.Score%20of%20Parentheses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
 */
public class LT0856ScoreOfParentheses {
    public int scoreOfParentheses(String s) {
        return new Method1.Solution().scoreOfParentheses(s);
    }

    public int scoreOfParenthesesV2(String s) {
        return new Method2.Solution().scoreOfParentheses(s);
    }

    public int scoreOfParenthesesV3(String s) {
        return new Method3.Solution().scoreOfParentheses(s);
    }

    /**
     * 解法 1 · 计数
     * 分值按嵌套深度以 $2$ 为底累加：最内层 $()$ 为 $1$，每多一层翻倍。不必建树或用栈模拟完整求值。 扫描时用 $d$ 记录当前深度，遇到 $()$ 这一对时把 $1\ll d$ 加入答案。其余右括号只回退深度。 我们通过观察发现，`()` 是唯一贡献分数的结构，外括号只是为该结构添加了一些乘数。所以我们只需要关心 `()`。 我们用 $d$ 维护当前括号的深度，对于每个 `(`，我们将深度加一，对于每个 `)`，我们将深度减一。当我们遇到 `()` 时，我们将 $2^d$ 加到答案中。 我们举个实际的例子，以 `(()(()))` 为例，我们首先找到内部两个闭合括号 `()`，然后将分数加上对应的 $2^d$。实际上，我们是在计算 `(()) + ((()))` 的分数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0856.Score%20of%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int scoreOfParentheses(String s) {
                // 分值按嵌套深度以 2 为底累加：最内层 () 为 1，每多一层翻倍。不必建树或用栈模拟完整求值。 扫描时用 d 记录当前深度，遇到 () 这一对时把 1\ll d 加入答案。其余右括号只回退深度。
                int ans = 0, d = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == '(') {
                        ++d;
                    } else {
                        --d;
                        if (s.charAt(i - 1) == '(') {
                            ans += 1 << d;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(s, start + 1, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间: O(n ^ 2) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
     */
    public static class Method2 {
        public static class Solution {
            public int scoreOfParentheses(String s) {
                return dfs(s, 0, s.length());
            }

            private int dfs(String s, int l, int r) {
                int res = 0, bal = 0, start = l;
                for (int i = l; i < r; i++) {
                    if (s.charAt(i) == '(') {
                        bal++;
                    } else {
                        bal--;
                    }
                    if (bal == 0) {
                        if (i - start == 1) {
                            res += 1;
                        } else {
                            res += 2 * dfs(s, start + 1, i);
                        }
                        start = i + 1;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 栈
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
     */
    public static class Method3 {
        public static class Solution {
            public int scoreOfParentheses(String s) {
                Deque<Integer> stack = new ArrayDeque<>();
                stack.push(0);
                for (char c : s.toCharArray()) {
                    if (c == '(') {
                        stack.push(0);
                    } else {
                        int cur = stack.pop();
                        stack.push(stack.pop() + Math.max(2 * cur, 1));
                    }
                }
                return stack.peek();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(856, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":856,\"name\":\"scoreOfParentheses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"()\"],\"expected\":1},{\"inputs\":[\"(())\"],\"expected\":2},{\"inputs\":[\"()()\"],\"expected\":2}]}";
}
