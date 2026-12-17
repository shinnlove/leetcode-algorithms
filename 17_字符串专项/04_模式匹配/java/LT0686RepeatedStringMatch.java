package com.shinnlove.springall.algorithm.leetcode.string_17.matching;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 686 · 重复叠加字符串匹配 / Repeated String Match · Medium
 * 17_字符串专项 / 04_模式匹配 · 全局 #528
 * https://leetcode.cn/problems/repeated-string-match/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0686.Repeated%20String%20Match/README.md
 */
public class LT0686RepeatedStringMatch {
    public int repeatedStringMatch(String a, String b) {
        return new Method1.Solution().repeatedStringMatch(a, b);
    }

    /**
     * 解法 1 · 扩展周期串并查找目标
     * $a$ 重复若干次后要包含 $b$。次数下界是 $⌈ |b|/|a|⌉$，再多两三次即可覆盖跨边界的匹配； $|a|,|b|$ 不大，直接拼接判断即可。 从该下界起至多再追加 $3$ 个 $a$，若 `b in t` 则返回次数，否则无法构成。
     * m、n 为两串长度。扩展到 O(m+n) 个字符，若使用普通子串匹配，保守上界 O((m+n)n)，辅助 O(m+n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0686.Repeated%20String%20Match/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int repeatedStringMatch(String a, String b) {
                int m = a.length(), n = b.length();
                int ans = (n + m - 1) / m;
                StringBuilder t = new StringBuilder(a.repeat(ans));
                for (int i = 0; i < 3; ++i) {
                    if (t.toString().contains(b)) {
                        return ans;
                    }
                    ++ans;
                    t.append(a);
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(N(N+M))，辅助 O(N + M)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_686.java
     */
    public static class Method2 {
        public static class Solution {
        public int repeatedStringMatch(String A, String B) {
            Set<Character> set = new HashSet<>();
            for (char c : A.toCharArray()) {
                set.add(c);
            }
            for (char c : B.toCharArray()) {
                if (!set.contains(c)) {
                    return -1;
                }
            }
            StringBuilder stringBuilder = new StringBuilder(A);
            for (int i = 0; i < B.length(); i++) {
                if (stringBuilder.toString().contains(B)) {
                    return i + 1;
                }
                stringBuilder.append(A);
            }
            return -1;
        }

        }
    }


    /**
     * 解法 3 · 字符排序键、递归调用实现
     * 代码使用字符排序键、递归调用。 完整实现位于本题的 Java 文件。返回处 `return false` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0686_repeated_string_match/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int repeatedStringMatch(String a, String b) {
                char[] existsChar = new char[127];
                for (char chA : a.toCharArray()) {
                    existsChar[chA] = 1;
                }
                for (char chB : b.toCharArray()) {
                    if (existsChar[chB] < 1) {
                        return -1;
                    }
                }

                int lenB = b.length() - 1;
                StringBuilder sb = new StringBuilder(a);
                int lenSbA = sb.length() - 1;
                int repeatCount = 1;
                while (lenSbA < lenB) {
                    sb.append(a);
                    repeatCount++;
                    lenSbA = sb.length() - 1;
                }
                if (!isFound(sb, b)) {
                    sb.append(a);
                    repeatCount++;
                    return !isFound(sb, b) ? -1 : repeatCount;
                }
                return repeatCount;
            }

            private boolean isFound(StringBuilder a, String b) {
                for (int i = 0; i < a.length(); i++) {
                    int k = i;
                    int m = 0;
                    while (k < a.length() && m < b.length()) {
                        if (a.charAt(k) != b.charAt(m)) {
                            break;
                        } else {
                            k++;
                            m++;
                        }
                    }
                    if (m == b.length()) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(686, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":686,\"name\":\"repeatedStringMatch\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",\"cdabcdab\"],\"expected\":3},{\"inputs\":[\"a\",\"aa\"],\"expected\":2}]}";
}
