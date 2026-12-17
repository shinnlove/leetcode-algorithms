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
 * LeetCode 1915 · 最美子字符串的数目 / Number of Wonderful Substrings · Medium
 * 配套笔记  ../LT_1915_前后缀与差分_最美子字符串的数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["aba"] → 4
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1686
 * https://leetcode.cn/problems/number-of-wonderful-substrings/
 * 前缀异或 + 计数、前缀和、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1915.Number%20of%20Wonderful%20Substrings/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1915.%20Number%20of%20Wonderful%20Substrings
 */
public class LT1915NumberOfWonderfulSubstrings {
    public long wonderfulSubstrings(String word) {
        return new Method1.Solution().wonderfulSubstrings(word);
    }

    public long wonderfulSubstringsV2(String word) {
        return new Method2.Solution().wonderfulSubstrings(word);
    }

    /**
     * 解法 1 · 前缀异或 + 计数
     * 「至多一个字母出现奇数次」若对每个子串统计频次，时间为 $O(n^2\Sigma)$， $n≤ 10^5$ 不可行。 字母仅 $10$ 个，奇偶可用 $10$ 位掩码表示。前缀异或相等则区间全部为偶；相差恰好一位则恰有一个字母为奇。 扫到位置 $i$ 时，答案累加历史中与当前掩码相同或只差一位的前缀个数，再把当前掩码计入哈希。
     * 时间复杂度 O(n\Sigma)，空间复杂度 O(2^{\Sigma})。其中 \Sigma = 10，而 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1915.Number%20of%20Wonderful%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long wonderfulSubstrings(String word) {
                int[] cnt = new int[1 << 10];
                cnt[0] = 1;
                long ans = 0;
                int st = 0;
                for (char c : word.toCharArray()) {
                    st ^= 1 << (c - 'a');
                    // 1. 本轮对 ans 的贡献是 cnt[st]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += cnt[st];
                    for (int i = 0; i < 10; ++i) {
                        ans += cnt[st ^ (1 << i)];
                    }
                    // 2. cnt 以 st 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[st];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和、位运算
     * 时间 O(10n) = O(n)，空间 O(1024) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1915.%20Number%20of%20Wonderful%20Substrings
     */
    public static class Method2 {
        public static class Solution {
          public long wonderfulSubstrings(String word) {
            long ans = 0;
            int prefix = 0;              // the binary prefix
            int[] count = new int[1024]; // the binary prefix count
            count[0] = 1;                // the empty string ""

            for (final char c : word.toCharArray()) {
              // 1. 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 3 → 2。
              prefix ^= 1 << c - 'a';
              // All the letters occur even number of times.
              ans += count[prefix];
              // ('a' + i) occurs odd number of times.
              for (int i = 0; i < 10; ++i)
                ans += count[prefix ^ 1 << i];
              // 2. count 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[prefix];
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1915, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1915,\"name\":\"wonderfulSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aba\"],\"expected\":4},{\"inputs\":[\"aabb\"],\"expected\":9},{\"inputs\":[\"he\"],\"expected\":2}]}";
}
