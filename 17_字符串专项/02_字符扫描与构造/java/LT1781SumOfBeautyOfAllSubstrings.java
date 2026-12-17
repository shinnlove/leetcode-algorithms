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
 * LeetCode 1781 · 所有子字符串美丽值之和 / Sum of Beauty of All Substrings · Medium
 * 配套笔记  ../LT_1781_字符串专项_所有子字符串美丽值之和.md
 * 手算样例 1（参数列表 → 参考结果）  ["aabcb"] → 5
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #651
 * https://leetcode.cn/problems/sum-of-beauty-of-all-substrings/
 * 枚举 + 计数、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
 */
public class LT1781SumOfBeautyOfAllSubstrings {
    public int beautySum(String s) {
        return new Method1.Solution().beautySum(s);
    }

    public int beautySumV2(String s) {
        return new Method2.Solution().beautySum(s);
    }

    /**
     * 解法 1 · 枚举 + 计数
     * 子串美丽值是最高频减去最低频。 $n≤ 500$，枚举全部 $O(n^2)$ 个子串可行。 固定左端，向右加入字符并维护计数表，每次用 $max-min$ 累加。
     * 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串的长度，而 C 为字符集的大小。本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int beautySum(String s) {
                int ans = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    int[] cnt = new int[26];
                    for (int j = i; j < n; ++j) {
                        // 1. cnt 以 s.charAt(j) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[s.charAt(j) - 'a'];
                        int mi = 1000, mx = 0;
                        for (int v : cnt) {
                            if (v > 0) {
                                // 2. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                                mi = Math.min(mi, v);
                                mx = Math.max(mx, v);
                            }
                        }
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 2。
                        ans += mx - mi;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 方法一每次扫描计数表取最大最小。再维护频次的频次，以及当前 $mi,mx$，加入字符后 $O(1)$ 调整两端，省去内层对 $26$ 的扫描。
     * 枚举 O(n²) 个子串，维护并查看 A 种字符的频数。时间 O(An²)，辅助 O(A)，题面 A=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int beautySum(String s) {
                int n = s.length();
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int[] cnt = new int[26];
                    Map<Integer, Integer> freq = new HashMap<>();
                    int mi = 1, mx = 1;
                    for (int j = i; j < n; ++j) {
                        int k = s.charAt(j) - 'a';
                        freq.merge(cnt[k], -1, Integer::sum);
                        // 1. cnt 以 k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[k];
                        freq.merge(cnt[k], 1, Integer::sum);

                        if (cnt[k] == 1) {
                            mi = 1;
                        }
                        // 2. 查 freq 时，键 mi 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        if (freq.getOrDefault(mi, 0) == 0) {
                            ++mi;
                        }
                        if (cnt[k] > mx) {
                            mx = cnt[k];
                        }
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 2。
                        ans += mx - mi;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1781.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/problems/sum-of-beauty-of-all-substrings/discuss/1096380/Java-or-T%3A-O(N2)-or-S%3A-O(1)-Get-the-beauty-of-all-substrings-and-sum-them
         */
        public int beautySum(String s) {
            int sum = 0;
            for (int i = 0; i < s.length(); i++) {
                int[] charCount = new int[26];
                for (int j = i; j < s.length(); j++) {
                    // 1. charCount 以 s.charAt(j) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    charCount[s.charAt(j) - 'a']++;
                    // get beauty of s.substring(i, j)
                    int beauty = getMaxCount(charCount) - getMinCount(charCount);
                    sum += beauty;
                }
            }
            return sum;
        }

        private int getMinCount(int[] charCount) {
            // 2. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int min = Integer.MAX_VALUE;
            for (int i = 0; i < 26; i++) {
                if (charCount[i] != 0) {
                    // 3. min 是滚动维护的历史最小值。新候选 charCount[i] 不能改进时保留原值。
                    min = Math.min(min, charCount[i]);
                }
            }
            return min;
        }

        private int getMaxCount(int[] charCount) {
            int max = 0;
            for (int i = 0; i < 26; i++) {
                if (charCount[i] != 0) {
                    // 4. 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 2 → 2 → 2。
                    max = Math.max(max, charCount[i]);
                }
            }
            return max;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1781, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1781,\"name\":\"beautySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabcb\"],\"expected\":5},{\"inputs\":[\"aabcbaa\"],\"expected\":17}]}";
}
