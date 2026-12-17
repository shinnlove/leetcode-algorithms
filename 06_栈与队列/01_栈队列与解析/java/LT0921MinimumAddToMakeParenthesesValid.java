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
 * LeetCode 921 · 使括号有效的最少添加 / Minimum Add to Make Parentheses Valid · Medium
 * 配套笔记  ../LT_0921_栈与队列_使括号有效的最少添加.md
 * 只统计需要补多少括号。
 * 手算样例 1（参数列表 → 参考结果）  ["())"] → 1
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #409
 * https://leetcode.cn/problems/minimum-add-to-make-parentheses-valid/
 * 贪心 + 栈、贪心 + 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0921.Minimum%20Add%20to%20Make%20Parentheses%20Valid/README.md
 */
public class LT0921MinimumAddToMakeParenthesesValid {
    public int minAddToMakeValid(String s) {
        return new Method1.Solution().minAddToMakeValid(s);
    }

    public int minAddToMakeValidV2(String s) {
        return new Method2.Solution().minAddToMakeValid(s);
    }

    /**
     * 解法 1 · 贪心 + 栈
     * 添加最少括号使序列合法。栈匹配后剩余的左右括号都必须各补一个配对。左括号入栈，右括号优先与栈顶左括号抵消，否则入栈；结束时栈长即为答案。 这个问题属于经典的括号匹配问题，可以使用“贪心 + 栈”来解决。 遍历字符串 $s$ 的每个字符 $c$： - 若 $c$ 为左括号，直接将 $c$ 入栈； - 若 $c$ 为右括号，此时如果栈不为空，且栈顶元素为左括号，则将栈顶元素出栈，表示匹配成功；否则将 $c$ 入栈。 遍历结束后，栈中剩余的元素个数即为需要添加的括号数。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0921.Minimum%20Add%20to%20Make%20Parentheses%20Valid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minAddToMakeValid(String s) {
                // 添加最少括号使序列合法。栈匹配后剩余的左右括号都必须各补一个配对。左括号入栈，右括号优先与栈顶左括号抵消，否则入栈；结束时栈长即为答案。
                Deque<Character> stk = new ArrayDeque<>();
                for (char c : s.toCharArray()) {
                    if (c == ')' && !stk.isEmpty() && stk.peek() == '(') {
                        stk.pop();
                    } else {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [(] → [)]。
                        stk.push(c);
                    }
                }
                return stk.size();
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 计数
     * 栈中实际只需记录未匹配的左括号个数，不必存字符。用 $cnt$ 计待匹配左括号，无法匹配的右括号计入 $ans$，最后再把剩余 $cnt$ 加上，空间降为常数。 方法一借助了栈来实现括号匹配，也可以直接通过计数来实现。 定义变量 $cnt$ 表示当前待匹配的左括号个数，变量 $ans$ 记录答案。初始时两个变量的值均为 $0$。 同样遍历字符串 $s$ 的每个字符 $c$： - 若 $c$ 为左括号，将 $cnt$ 的值增加 $1$； - 若 $c$ 为右括号，此时如果 $cnt \gt 0$，说明当前有左括号可以匹配，将 $cnt$ 的值减 $1$；否则说明当前右括号无法匹配，将 $ans$ 的值增加 $1$。 遍历结束后，将 $cnt$ 的值加到 $ans$ 中，即为答案。 Rust 实现使用 `fold`，把 $(ans, cnt)$ 作为状态元组在字节序列上折叠完成遍历，省去了显式循环；贪心计数策略与上述相同。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0921.Minimum%20Add%20to%20Make%20Parentheses%20Valid/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minAddToMakeValid(String s) {
                // 栈中实际只需记录未匹配的左括号个数，不必存字符。用 cnt 计待匹配左括号，无法匹配的右括号计入 ans，最后再把剩余 cnt 加上，空间降为常数。
                int ans = 0, cnt = 0;
                for (char c : s.toCharArray()) {
                    if (c == '(') {
                        ++cnt;
                    } else if (cnt > 0) {
                        --cnt;
                    } else {
                        ++ans;
                    }
                }
                ans += cnt;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(921, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":921,\"name\":\"minAddToMakeValid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"())\"],\"expected\":1},{\"inputs\":[\"(((\"],\"expected\":3}]}";
}
