package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 161 · 相隔为 1 的编辑距离 / One Edit Distance · Medium
 * 配套笔记  ../LT_0161_双指针_相隔为_1_的编辑距离.md
 * 手算样例 1（参数列表 → 参考结果）  ["ab","acb"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1971
 * https://leetcode.cn/problems/one-edit-distance/
 * 分情况讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
 */
public class LT0161OneEditDistance {
    public boolean isOneEditDistance(String s, String t) {
        return new Method1.Solution().isOneEditDistance(s, t);
    }

    /**
     * 解法 1 · 分情况讨论
     * 判断能否用恰好一次插入、删除或替换把 $s$ 变成 $t$。长度差超过 $1$ 则不可能。 $n≤ 10^4$。先保证 $s$ 不短于 $t$，扫到第一处不同：等长则比较后面是否相同（替换），不等长则比较 $s$ 删掉该字符后是否等于 $t$ 剩余（删除）。全部相同则只能是 $s$ 恰好比 $t$ 多一个字符。
     * 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isOneEditDistance(String s, String t) {
                int m = s.length(), n = t.length();
                // 边界自测  令 m 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (m < n) {
                    return isOneEditDistance(t, s);
                }
                if (m - n > 1) {
                    return false;
                }
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) != t.charAt(i)) {
                        if (m == n) {
                            return s.substring(i + 1).equals(t.substring(i + 1));
                        }
                        return s.substring(i + 1).equals(t.substring(i));
                    }
                }
                return m == n + 1;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_161.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean isOneEditDistance(String s, String t) {
            char[] schar = s.toCharArray();
            char[] tchar = t.toCharArray();

            if (Math.abs(s.length() - t.length()) == 1) {
                char[] longer = (s.length() > t.length()) ? schar : tchar;
                char[] shorter = (longer == schar) ? tchar : schar;

                int diffCnt = 0;
                int i = 0;
                int j = 0;
                for (; i < shorter.length && j < longer.length; ) {
                    if (longer[j] != shorter[i]) {
                        diffCnt++;
                        j++;
                    } else {
                        i++;
                        j++;
                    }
                }
                return diffCnt == 1 || diffCnt == 0;
                // it could be the last char of the longer is the different one, in that case,
                // diffCnt remains to be zero
            } else if (s.length() == t.length()) {
                int diffCnt = 0;
                for (int i = 0; i < s.length(); i++) {
                    if (schar[i] != tchar[i]) {
                        diffCnt++;
                    }
                    // 边界自测  令 diffCnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (diffCnt > 1) {
                        return false;
                    }
                }
                return diffCnt == 1;
            }
            return false;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(161, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":161,\"name\":\"isOneEditDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab\",\"acb\"],\"expected\":true},{\"inputs\":[\"cab\",\"ad\"],\"expected\":false}]}";
}
