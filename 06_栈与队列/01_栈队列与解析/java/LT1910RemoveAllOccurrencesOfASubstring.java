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
 * LeetCode 1910 · 删除一个字符串中所有出现的给定子字符串 / Remove All Occurrences of a Substring · Medium
 * 配套笔记  ../LT_1910_栈与队列_删除一个字符串中所有出现的给定子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["daabcbaabcbc","abc"] → "dab"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #569
 * https://leetcode.cn/problems/remove-all-occurrences-of-a-substring/
 * 暴力替换、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
 */
public class LT1910RemoveAllOccurrencesOfASubstring {
    public String removeOccurrences(String s, String part) {
        return new Method1.Solution().removeOccurrences(s, part);
    }

    public String removeOccurrencesV2(String s, String part) {
        return new Method2.Solution().removeOccurrences(s, part);
    }

    /**
     * 解法 1 · 暴力替换
     * $s$ 与 $part$ 长度分别不超过 $10^3$，反复寻找并删除一次出现的代价可接受，不必先构造自动机。 每次用库函数替换最左侧的 $part$，直到不再出现。删除后可能拼出新的 $part$，因此必须循环而非只扫一遍。 总长度每次至少缩短 $|part|$，循环次数有上界，实现与题意一致。 我们循环判断 $s$ 中是否存在字符串 $part$，是则进行一次替换，继续循环此操作，直至 $s$ 中不存在字符串 $part$，返回此时的 $s$ 作为答案字符串。
     * 时间复杂度 O(n^2 + nm)，空间复杂度 O(n + m)。其中 n 和 m 分别是字符串 s 和字符串 part 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeOccurrences(String s, String part) {
                // s 与 part 长度分别不超过 10^3，反复寻找并删除一次出现的代价可接受，不必先构造自动机。 每次用库函数替换最左侧的 part，直到不再出现。删除后可能拼出新的 part，因此必须循环而非只扫一遍。 总长度每次至少缩短 |part|，循环次数有上界，实现与题意一致。
                while (s.contains(part)) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "dabaabcbc" → "dababc" → "dab"。
                    s = s.replaceFirst(part, "");
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 方法一每删掉一次就要重新扫描整串。 $|s|$ 每次至少减少 $1$，轮数可达 $O(n)$，总时间是 $O(n^2)$。 从左往右读时，当前结果里若还有 $part$，最左侧的那一次一定贴在当前结果的末尾：更早的出现在读到它的时候就已经删掉了。 因此用一个栈保存还没被删掉的字符。每压入一个字符，若末尾的 $m$ 个字符等于 $part$ 就弹出。一遍扫描即按题意完成所有删除。 用字符串 $st$ 模拟栈，从左到右扫描 $s$。把当前字符追加到 $st$ 末尾；若 $st$ 的长度至少为 $m = |part|$，且末尾 $m$ 个字符恰好是 $part$，则删掉这 $m$ 个字符。扫描结束后， $st$ 就是答案。 这样做与方法一等价：任意时刻 $st$ 中都不含 $part$，下一次能匹配上的 $part$ 必然以当前字符结尾，也就是剩余字符串中最左侧的一次出现。
     * 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别是 s 和 part 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeOccurrences(String s, String part) {
                // 方法一每删掉一次就要重新扫描整串。 |s| 每次至少减少 1，轮数可达 O(n)，总时间是 O(n^2)。 从左往右读时，当前结果里若还有 part，最左侧的那一次一定贴在当前结果的末尾：更早的出现在读到它的时候就已经删掉了。 因此用一个栈保存还没被删掉的字符。每压入一个字符，若末尾的 m 个字符等于 part 就弹出。一遍扫描即按题意完成所有删除。
                int m = part.length();
                StringBuilder st = new StringBuilder();
                for (int i = 0; i < s.length(); ++i) {
                    st.append(s.charAt(i));
                    if (st.length() >= m && st.substring(st.length() - m).equals(part)) {
                        st.setLength(st.length() - m);
                    }
                }
                return st.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1910, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1910,\"name\":\"removeOccurrences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"daabcbaabcbc\",\"abc\"],\"expected\":\"dab\"},{\"inputs\":[\"axxxxyyyyb\",\"xy\"],\"expected\":\"ab\"}]}";
}
