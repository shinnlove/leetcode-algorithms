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
 * LeetCode 3863 · 将一个字符串排序的最小操作次数 / Minimum Operations to Sort a String · Medium
 * 配套笔记  ../LT_3863_字符串专项_将一个字符串排序的最小操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["dog"] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1998
 * https://leetcode.cn/problems/minimum-operations-to-sort-a-string/
 * 分类讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
 */
public class LT3863MinimumOperationsToSortAString {
    public int minOperations(String s) {
        return new Method1.Solution().minOperations(s);
    }

    /**
     * 解法 1 · 分类讨论
     * 每次只能排序一个真子串，求使整串非降的最少次数。 $|s| ≤ 10^5$，不能模拟多次排序。 一次操作可排好任意真子串，故答案只取决于最小、最大字符能否被一次或两次「搬到端点」。 已有序则 $0$；长度为 $2$ 且无序则无法选真子串覆盖全部，为 $-1$。最小已在首或最大已在尾，一次即可；二者之一在中间则两次；否则三次。 分类讨论覆盖全部情形，线性检查。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(String s) {
                boolean isSorted = true;
                char[] cs = s.toCharArray();
                int n = cs.length;
                char mn = cs[0], mx = cs[0];
                for (int i = 1; i < n; ++i) {
                    mn = (char) Math.min(mn, cs[i]);
                    mx = (char) Math.max(mx, cs[i]);
                    if (cs[i] < cs[i - 1]) {
                        isSorted = false;
                    }
                }
                if (isSorted) {
                    return 0;
                }
                if (n == 2) {
                    return -1;
                }
                if (cs[0] == mn || cs[n - 1] == mx) {
                    return 1;
                }
                for (int i = 1; i < n - 1; ++i) {
                    if (cs[i] == mn || cs[i] == mx) {
                        return 2;
                    }
                }
                return 3;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3801_3900/s3863_minimum_operations_to_sort_a_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(String s) {
                int n = s.length();
                if (n == 1) {
                    return 0;
                }
                if (n == 2) {
                    return s.charAt(0) > s.charAt(1) ? -1 : 0;
                }
                char min = 'z';
                char max = 'a';
                char first = s.charAt(0);
                char last = s.charAt(n - 1);
                char prev = 'a';
                int[] cnt = new int[26];
                boolean sorted = true;
                for (char c : s.toCharArray()) {
                    // 1. 样例 1 中，观察本行执行后 sorted 的变化（节选）  true → true → false。
                    sorted &= prev <= c;
                    min = (char) Math.min(min, c);
                    max = (char) Math.max(max, c);
                    prev = c;
                    // 2. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[c - 'a']++;
                }
                if (sorted) {
                    return 0;
                }
                return calculateOperations(first, last, min, max, cnt);
            }

            private int calculateOperations(char first, char last, char min, char max, int[] cnt) {
                if (first == min || last == max) {
                    return 1;
                }
                if (first != max || last != min) {
                    return 2;
                }
                return cnt[max - 'a'] > 1 || cnt[min - 'a'] > 1 ? 2 : 3;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3863, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3863,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"dog\"],\"expected\":1},{\"inputs\":[\"card\"],\"expected\":2},{\"inputs\":[\"gf\"],\"expected\":-1}]}";
}
