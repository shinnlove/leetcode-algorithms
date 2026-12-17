package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 459 · 重复的子字符串 / Repeated Substring Pattern · Easy
 * 配套笔记  ../LT_0459_字符串专项_重复的子字符串.md
 * 整个字符串能否由更短单元重复构成。
 * 手算样例 1（参数列表 → 参考结果）  ["abab"] → true
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #380
 * https://leetcode.cn/problems/repeated-substring-pattern/
 * 双倍字符串
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0459.Repeated%20Substring%20Pattern/README.md
 */
public class LT0459RepeatedSubstringPattern {
    public boolean repeatedSubstringPattern(String s) {
        return new Method1.Solution().repeatedSubstringPattern(s);
    }

    /**
     * 解法 1 · 双倍字符串
     * 判断 $s$ 是否由某一真前缀重复而成。枚举前缀长度并比较是 $O(n^2)$。 构造 $s+s$，从下标 $1$ 起查找 $s$：若第一次出现的位置小于 $n$，说明 $s$ 在拼接串内部对齐，即存在周期。 查找从 $1$ 开始是为了避开开头的平凡匹配；位置等于 $n$ 表示只在正中间对齐，没有更小周期。 若长度为 $n$ 的字符串 $s$ 由 $m$ 个重复子串组成，将 $s$ 拼接在自身上，得到字符串 $ss$，长度为 $2n$，此时若从下标 $1$ 开始查找 $s$，那么查找到的下标一定小于 $s$ 的长度。 若长度为 $n$ 的字符串 $s$ 不由重复子串组成，将 $s$ 拼接在自身上，得到字符串 $ss$，长度为 $2n$，此时若从下标 $1$ 开始查找 $s$，那么查找到的下标一定等于 $s$ 的长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0459.Repeated%20Substring%20Pattern/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean repeatedSubstringPattern(String s) {
                String str = s + s;
                return str.substring(1, str.length() - 1).contains(s);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_459.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean repeatedSubstringPattern(String s) {
            int len = s.length();
            for (int i = len / 2; i >= 1; i--) {
                String pattern = s.substring(0, i);
                if (len % i == 0) {
                    String formedString = formStringByCopying(pattern, len / i);
                    if (formedString.equals(s)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private String formStringByCopying(String pattern, int k) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < k; i++) {
                sb.append(pattern);
            }
            return sb.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(459, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":459,\"name\":\"repeatedSubstringPattern\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abab\"],\"expected\":true},{\"inputs\":[\"aba\"],\"expected\":false},{\"inputs\":[\"abcabcabcabc\"],\"expected\":true}]}";
}
