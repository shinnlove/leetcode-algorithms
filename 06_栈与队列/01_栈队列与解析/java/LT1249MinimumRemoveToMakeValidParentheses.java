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
 * LeetCode 1249 · 移除无效的括号 / Minimum Remove to Make Valid Parentheses · Medium
 * 配套笔记  ../LT_1249_栈与队列_移除无效的括号.md
 * 移除不可能配对的括号，返回任一合法结果。
 * 手算样例 1（参数列表 → 参考结果）  ["lee(t(c)o)de)"] → "lee(t(c)o)de"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #305
 * https://leetcode.cn/problems/minimum-remove-to-make-valid-parentheses/
 * 两遍扫描、栈、Without 栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1249.Minimum%20Remove%20to%20Make%20Valid%20Parentheses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-remove-to-make-valid-parentheses.md
 */
public class LT1249MinimumRemoveToMakeValidParentheses {
    public String minRemoveToMakeValid(String s) {
        return new Method1.Solution().minRemoveToMakeValid(s);
    }

    public String minRemoveToMakeValidV2(String s) {
        return new Method2.Solution().minRemoveToMakeValid(s);
    }

    public String minRemoveToMakeValidV3(String s) {
        return new Method3.Solution().minRemoveToMakeValid(s);
    }

    /**
     * 解法 1 · 两遍扫描
     * 要删最少括号使剩余串合法， $n ≤ 10^5$。栈匹配可以标出所有非法括号，但也可以用计数器分向扫描：从左向右丢掉无法匹配的右括号，再从右向左丢掉多余左括号。 第一遍保证前缀中右括号从不超过左括号；第二遍对称处理左括号。两遍后剩余括号可一一匹配，字母原样保留。 我们先从左向右扫描，将多余的右括号删除，再从右向左扫描，将多余的左括号删除。 相似题目： - 678. 有效的括号字符串 - 2116. 判断一个括号字符串是否有效
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1249.Minimum%20Remove%20to%20Make%20Valid%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String minRemoveToMakeValid(String s) {
                // 要删最少括号使剩余串合法， n \le 10^5。栈匹配可以标出所有非法括号，但也可以用计数器分向扫描：从左向右丢掉无法匹配的右括号，再从右向左丢掉多余左括号。 第一遍保证前缀中右括号从不超过左括号；第二遍对称处理左括号。两遍后剩余括号可一一匹配，字母原样保留。
                Deque<Character> stk = new ArrayDeque<>();
                int x = 0;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (c == ')' && x == 0) {
                        continue;
                    }
                    if (c == '(') {
                        ++x;
                    } else if (c == ')') {
                        --x;
                    }
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [l] → [e,l] → [e,e,l] → [(,e,e,l]。
                    stk.push(c);
                }
                StringBuilder ans = new StringBuilder();
                x = 0;
                while (!stk.isEmpty()) {
                    char c = stk.pop();
                    if (c == '(' && x == 0) {
                        continue;
                    }
                    if (c == ')') {
                        ++x;
                    } else if (c == '(') {
                        --x;
                    }
                    ans.append(c);
                }
                return ans.reverse().toString();
            }
        }
    }

    /**
     * 解法 2 · 栈
     * A string of parentheses is valid when every opening parenthesis has a matching closing one, and they nest properly. The key insight is that we can process the string in two passes. In the first pass (left to right), we skip any closing parenthesis that doesn't have a matching open one. After this pass, we know exactly how many unmatched opening parentheses remain. In the second pass (right to left), we remove those excess o…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-remove-to-make-valid-parentheses.md
     */
    public static class Method2 {
        public static class Solution {
            public String minRemoveToMakeValid(String s) {
                StringBuilder res = new StringBuilder();
                int cnt = 0;

                for (char c : s.toCharArray()) {
                    if (c == '(') {
                        res.append(c);
                        // 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2。
                        cnt++;
                    } else if (c == ')' && cnt > 0) {
                        res.append(c);
                        cnt--;
                    } else if (c != ')') {
                        res.append(c);
                    }
                }

                StringBuilder filtered = new StringBuilder();
                for (int i = res.length() - 1; i >= 0; i--) {
                    char c = res.charAt(i);
                    if (c == '(' && cnt > 0) {
                        cnt--;
                    } else {
                        filtered.append(c);
                    }
                }
                return filtered.reverse().toString();
            }
        }
    }

    /**
     * 解法 3 · Without 栈
     * This approach follows the same logic as the stack solution but modifies the string in place. Instead of building a new result list during the first pass, we mark invalid closing parentheses directly in the original array. The second pass still removes excess opening parentheses from the right side.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-remove-to-make-valid-parentheses.md
     */
    public static class Method3 {
        public static class Solution {
            public String minRemoveToMakeValid(String s) {
                char[] arr = s.toCharArray();
                int cnt = 0;

                for (int i = 0; i < s.length(); i++) {
                    char c = s.charAt(i);
                    if (c == '(') {
                        // 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2。
                        cnt++;
                    } else if (c == ')' && cnt > 0) {
                        cnt--;
                    } else if (c == ')') {
                        arr[i] = '\0';
                    }
                }

                StringBuilder res = new StringBuilder();
                for (int i = arr.length - 1; i >= 0; i--) {
                    char c = arr[i];
                    if (c == '(' && cnt > 0) {
                        cnt--;
                    } else if (c != '\0') {
                        res.append(c);
                    }
                }

                return res.reverse().toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1249, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1249,\"name\":\"minRemoveToMakeValid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"lee(t(c)o)de)\"],\"expected\":\"lee(t(c)o)de\"},{\"inputs\":[\"a)b(c)d\"],\"expected\":\"ab(c)d\"},{\"inputs\":[\"))((\"],\"expected\":\"\"}]}";
}
