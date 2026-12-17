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
 * LeetCode 1614 · 括号的最大嵌套深度 / Maximum Nesting Depth of the Parentheses · Easy
 * 配套笔记  ../LT_1614_栈与队列_括号的最大嵌套深度.md
 * 只求最大嵌套深度。
 * 手算样例 1（参数列表 → 参考结果）  ["(1+(2*3)+((8)/4))+1"] → 3
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #426
 * https://leetcode.cn/problems/maximum-nesting-depth-of-the-parentheses/
 * 遍历、递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1614.Maximum%20Nesting%20Depth%20of%20the%20Parentheses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-nesting-depth-of-the-parentheses.md
 */
public class LT1614MaximumNestingDepthOfTheParentheses {
    public int maxDepth(String s) {
        return new Method1.Solution().maxDepth(s);
    }

    public int maxDepthV2(String s) {
        return new Method2.Solution().maxDepth(s);
    }

    public int maxDepthV3(String s) {
        return new Method3.Solution().maxDepth(s);
    }

    /**
     * 解法 1 · 遍历
     * 字符串保证合法且长度不超过 $100$，嵌套深度就是扫描过程中未匹配左括号的个数的最大值。 数字与四则运算符不影响深度，只需处理括号。 用变量 $d$ 遇 `(` 加一并更新答案，遇 `)` 减一，一遍扫描即可。 我们用一个变量 $d$ 记录当前的深度，初始时 $d = 0$。 遍历字符串 $s$，当遇到左括号时，深度 $d$ 加一，同时更新答案为当前深度 $d$ 和答案的最大值。当遇到右括号时，深度 $d$ 减一。 最后返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1614.Maximum%20Nesting%20Depth%20of%20the%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDepth(String s) {
                int ans = 0, d = 0;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (c == '(') {
                        // ans 是滚动维护的历史最大值。新候选 ++d 不能改进时保留原值。
                        ans = Math.max(ans, ++d);
                    } else if (c == ')') {
                        --d;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We can process the string from right to left using recursion. Each open parenthesis increases our depth count, and each close parenthesis decreases it. By tracking the maximum absolute value of this count at any point, we find the deepest nesting level. Processing from right to left means we encounter closing parentheses first, which decrement the counter, and opening parentheses later, which increment it.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-nesting-depth-of-the-parentheses.md
     */
    public static class Method2 {
        public static class Solution {
            private int res = 0;

            public int maxDepth(String s) {
                dfs(s, 0);
                return res;
            }

            private int dfs(String s, int i) {
                if (i == s.length()) {
                    return 0;
                }

                // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  0 → 0 → 0 → -1。
                int cur = dfs(s, i + 1);
                if (s.charAt(i) == '(') {
                    cur += 1;
                } else if (s.charAt(i) == ')') {
                    cur -= 1;
                }

                // 2. res 是滚动维护的历史最大值。新候选 Math.abs(cur) 不能改进时保留原值。
                res = Math.max(res, Math.abs(cur));
                return cur;
            }
        }
    }

    /**
     * 解法 3 · 栈
     * A stack naturally models nested structures. Each time we see an opening parenthesis, we push it onto the stack, increasing the current depth. Each closing parenthesis pops from the stack, decreasing the depth. The maximum stack size during traversal equals the maximum nesting depth.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-nesting-depth-of-the-parentheses.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxDepth(String s) {
                int res = 0;
                Stack<Character> stack = new Stack<>();

                for (char c : s.toCharArray()) {
                    if (c == '(') {
                        stack.push(c);
                        // 1. res 是滚动维护的历史最大值。新候选 stack.size() 不能改进时保留原值。
                        res = Math.max(res, stack.size());
                    } else if (c == ')') {
                        // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [(] → [(,(] → [(] → []。
                        stack.pop();
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1614, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1614,\"name\":\"maxDepth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(1+(2*3)+((8)/4))+1\"],\"expected\":3},{\"inputs\":[\"(1)+((2))+(((3)))\"],\"expected\":3},{\"inputs\":[\"()(())((()()))\"],\"expected\":3}]}";
}
