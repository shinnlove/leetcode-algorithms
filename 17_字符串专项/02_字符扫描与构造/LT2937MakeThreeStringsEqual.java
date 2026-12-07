package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 2937 · 使三个字符串相等 / Make Three Strings Equal · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1966
 * https://leetcode.cn/problems/make-three-strings-equal/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
 */
public class LT2937MakeThreeStringsEqual {
    public int findMinimumOperations(String s1, String s2, String s3) {
        return new Method1.Solution().findMinimumOperations(s1, s2, s3);
    }

    /**
     * 解法 1 · 枚举
     * 每次只能删某一串的最后一个字符，最终三串相等当且仅当它们共享一段非空公共前缀，且该前缀即最终串。枚举前缀长度 $i$：三位字符首次分叉时，前缀只能到 $i$。 $i=0$ 则无法得到非空相等串。否则删除次数为总长减去 $3i$。若一直相等，则取最短串长度。 $n ≤ 100$，一次对齐扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为三个字符串的最小长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMinimumOperations(String s1, String s2, String s3) {
                int s = s1.length() + s2.length() + s3.length();
                int n = Math.min(Math.min(s1.length(), s2.length()), s3.length());
                for (int i = 0; i < n; ++i) {
                    if (!(s1.charAt(i) == s2.charAt(i) && s2.charAt(i) == s3.charAt(i))) {
                        return i == 0 ? -1 : s - 3 * i;
                    }
                }
                return s - 3 * n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2937, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2937,\"name\":\"findMinimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"abb\",\"ab\"],\"expected\":2},{\"inputs\":[\"dac\",\"bac\",\"cac\"],\"expected\":-1}]}";
}
