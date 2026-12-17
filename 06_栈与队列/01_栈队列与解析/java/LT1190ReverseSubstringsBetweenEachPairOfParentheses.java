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
 * LeetCode 1190 · 反转每对括号间的子串 / Reverse Substrings Between Each Pair of Parentheses · Medium
 * 配套笔记  ../LT_1190_栈与队列_反转每对括号间的子串.md
 * 手算样例 1（参数列表 → 参考结果）  ["(abcd)"] → "dcba"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #714
 * https://leetcode.cn/problems/reverse-substrings-between-each-pair-of-parentheses/
 * 模拟、脑筋急转弯、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1190.Reverse%20Substrings%20Between%20Each%20Pair%20of%20Parentheses/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1190.%20Reverse%20Substrings%20Between%20Each%20Pair%20of%20Parentheses
 */
public class LT1190ReverseSubstringsBetweenEachPairOfParentheses {
    public String reverseParentheses(String s) {
        return new Method1.Solution().reverseParentheses(s);
    }

    public String reverseParenthesesV2(String s) {
        return new Method2.Solution().reverseParentheses(s);
    }

    public String reverseParenthesesV3(String s) {
        return new Method3.Solution().reverseParentheses(s);
    }

    /**
     * 解法 1 · 模拟
     * 括号从内向外反转，可用栈模拟：遇 `)` 则弹出至配对 `(`，倒序再压回。每层反转可能移动 $O(n)$ 个字符，最坏 $O(n^2)$，但 $n≤ 2000$ 可接受。 我们可以直接用栈来模拟反转的过程。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1190.Reverse%20Substrings%20Between%20Each%20Pair%20of%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reverseParentheses(String s) {
                // 括号从内向外反转，可用栈模拟：遇 ) 则弹出至配对 (，倒序再压回。每层反转可能移动 O(n) 个字符，最坏 O(n^2)，但 n\le 2000 可接受。
                StringBuilder stk = new StringBuilder();
                for (char c : s.toCharArray()) {
                    if (c == ')') {
                        StringBuilder t = new StringBuilder();
                        while (stk.charAt(stk.length() - 1) != '(') {
                            t.append(stk.charAt(stk.length() - 1));
                            stk.deleteCharAt(stk.length() - 1);
                        }
                        stk.deleteCharAt(stk.length() - 1);
                        stk.append(t);
                    } else {
                        stk.append(c);
                    }
                }
                return stk.toString();
            }
        }
    }

    /**
     * 解法 2 · 脑筋急转弯
     * 方法一反复搬动字符。配对括号相当于「跳到对端并掉头」：预处理每对括号的下标，遍历时遇括号则跳转并取反步长，只把字母写入答案，线性扫完。 我们观察发现，遍历字符串时，每一次遇到 `(` 或者 `)`，都是跳到对应的 `)` 或者 `(`，然后反转遍历的方向，继续遍历。 因此，我们可以用一个数组 $d$ 来记录每个 `(` 或者 `)` 对应的另一个括号的位置，即 $d[i]$ 表示 $i$ 处的括号对应的另一个括号的位置。直接用栈就可以求出 $d$ 数组。 然后，我们从左到右遍历字符串，遇到 `(` 或者 `)` 时，根据 $d$ 数组跳到对应的位置，然后反转方向，继续遍历，直到遍历完整个字符串。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1190.Reverse%20Substrings%20Between%20Each%20Pair%20of%20Parentheses/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String reverseParentheses(String s) {
                // 方法一反复搬动字符。配对括号相当于「跳到对端并掉头」：预处理每对括号的下标，遍历时遇括号则跳转并取反步长，只把字母写入答案，线性扫完。
                int n = s.length();
                int[] d = new int[n];
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '(') {
                        stk.push(i);
                    } else if (s.charAt(i) == ')') {
                        int j = stk.pop();
                        d[i] = j;
                        d[j] = i;
                    }
                }
                StringBuilder ans = new StringBuilder();
                int i = 0, x = 1;
                // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    if (s.charAt(i) == '(' || s.charAt(i) == ')') {
                        i = d[i];
                        x = -x;
                    } else {
                        ans.append(s.charAt(i));
                    }
                    i += x;
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1190.%20Reverse%20Substrings%20Between%20Each%20Pair%20of%20Parentheses
     */
    public static class Method3 {
        public static class Solution {
          public String reverseParentheses(String s) {
            StringBuilder sb = new StringBuilder();
            Deque<Integer> stack = new ArrayDeque<>();
            Map<Integer, Integer> pair = new HashMap<>();

            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) == '(') {
                stack.push(i);
              } else if (s.charAt(i) == ')') {
                final int j = stack.pop();
                pair.put(i, j);
                pair.put(j, i);
              }

            for (int i = 0, d = 1; i < s.length(); i += d)
              if (s.charAt(i) == '(' || s.charAt(i) == ')') {
                i = pair.get(i);
                // 样例 1 中，观察本行执行后 d 的变化（节选）  -1 → 1。
                d = -d;
              } else {
                sb.append(s.charAt(i));
              }

            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1190, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1190,\"name\":\"reverseParentheses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(abcd)\"],\"expected\":\"dcba\"},{\"inputs\":[\"(u(love)i)\"],\"expected\":\"iloveu\"},{\"inputs\":[\"(ed(et(oc))el)\"],\"expected\":\"leetcode\"}]}";
}
