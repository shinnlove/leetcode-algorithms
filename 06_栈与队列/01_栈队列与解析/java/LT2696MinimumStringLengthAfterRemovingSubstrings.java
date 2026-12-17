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
 * LeetCode 2696 · 删除子串后的字符串最小长度 / Minimum String Length After Removing Substrings · Easy
 * 配套笔记  ../LT_2696_栈与队列_删除子串后的字符串最小长度.md
 * 手算样例 1（参数列表 → 参考结果）  ["ABFCACDB"] → 2
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1529
 * https://leetcode.cn/problems/minimum-string-length-after-removing-substrings/
 * 栈、算法一：暴力
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2696.Minimum%20String%20Length%20After%20Removing%20Substrings/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/a/README.md
 */
public class LT2696MinimumStringLengthAfterRemovingSubstrings {
    public int minLength(String s) {
        return new Method1.Solution().minLength(s);
    }

    public int minLengthV2(String s) {
        return new Method2.Solution().minLength(s);
    }

    /**
     * 解法 1 · 栈
     * $AB$、 $CD$ 可删除且可能连锁。反复 `replace` 最坏平方。相邻可消时与括号匹配相同，栈顶与当前字符恰好组成这两对则弹出，否则入栈。 预先压入空哨兵省去空栈判断，剩余长度减一即答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2696.Minimum%20String%20Length%20After%20Removing%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minLength(String s) {
                Deque<Character> stk = new ArrayDeque<>();
                stk.push(' ');
                for (char c : s.toCharArray()) {
                    if ((c == 'B' && stk.peek() == 'A') || (c == 'D' && stk.peek() == 'C')) {
                        stk.pop();
                    } else {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [A, ] → [F, ] → [C,F, ] → [A,C,F, ]。
                        stk.push(c);
                    }
                }
                return stk.size() - 1;
            }
        }
    }

    /**
     * 解法 2 · 算法一：暴力
     * 本题思路和 20. 有效的括号 是一样的。把 AB 看成一对括号 `()`，CD 看成另一对括号 `{}`。 暴力做法是不断把 AB 和 CD 去掉，直到 $s$ 中没有 AB 和 CD 为止。
     * 时间复杂度：O(n^2)，其中 n 为 s 的长度。对于 AAA...BBB 这样的字符串，需要循环 O(n) 次，每次需要 O(n) 的时间。 空间复杂度：O(n)。替换过程中生成的字符串需要 O(n) 的空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minLength(String s) {
                while (s.contains("AB") || s.contains("CD"))
                    s = s.replace("AB", "").replace("CD", "");
                return s.length();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2696, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2696,\"name\":\"minLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ABFCACDB\"],\"expected\":2},{\"inputs\":[\"ACBBD\"],\"expected\":5}]}";
}
