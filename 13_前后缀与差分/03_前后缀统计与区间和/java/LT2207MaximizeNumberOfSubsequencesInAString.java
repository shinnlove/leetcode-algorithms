package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2207 · 字符串中最多数目的子序列 / Maximize Number of Subsequences in a String · Medium
 * 配套笔记  ../LT_2207_前后缀与差分_字符串中最多数目的子序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["abdcdbc","ac"] → 4
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1626
 * https://leetcode.cn/problems/maximize-number-of-subsequences-in-a-string/
 * 遍历 + 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2207.Maximize%20Number%20of%20Subsequences%20in%20a%20String/README.md
 */
public class LT2207MaximizeNumberOfSubsequencesInAString {
    public long maximumSubsequenceCount(String text, String pattern) {
        return new Method1.Solution().maximumSubsequenceCount(text, pattern);
    }

    /**
     * 解法 1 · 遍历 + 计数
     * 可在 $text$ 任意位置插入一个 $pattern$ 中的字符，使作为子序列出现的 $pattern$ 尽量多。 $|text| ≤ 10^5$，不能对每个插入位置重新统计子序列个数。 不插入时，从左扫描即可： $x$ 记下已出现的 $pattern[0]$，每遇到 $pattern[1]$ 就累加 $x$。插入一次后，新增的子序列只可能来自「多一个前缀字符」或「多一个后缀字符」：插在最前则新增量为现有 $pattern[1]$ 的个数，插在最后则新增量为现有 $pattern[0]$ 的个数。 因此一遍扫描同时得到不插入的答案以及 $x$、 $y$，最后再把 $max(x, y)$ 加上即可。注意两个字符相同时，判断顺序要先结算 $pattern[1]$ 再增加 $x$，以免把当前位置与自身配对。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 text 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2207.Maximize%20Number%20of%20Subsequences%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumSubsequenceCount(String text, String pattern) {
                long ans = 0;
                int x = 0, y = 0;
                for (int i = 0; i < text.length(); ++i) {
                    if (text.charAt(i) == pattern.charAt(1)) {
                        ++y;
                        // 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += x;
                    }
                    if (text.charAt(i) == pattern.charAt(0)) {
                        ++x;
                    }
                }
                ans += Math.max(x, y);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2207, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2207,\"name\":\"maximumSubsequenceCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abdcdbc\",\"ac\"],\"expected\":4},{\"inputs\":[\"aabb\",\"ab\"],\"expected\":6}]}";
}
