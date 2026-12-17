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
 * LeetCode 3499 · 操作后最大活跃区段数 I / Maximize Active Section with Trade I · Medium
 * 配套笔记  ../LT_3499_字符串专项_操作后最大活跃区段数_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["01"] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #631
 * https://leetcode.cn/problems/maximize-active-section-with-trade-i/
 * 贪心 + 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3499.Maximize%20Active%20Section%20with%20Trade%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3499.%20Maximize%20Active%20Section%20with%20Trade%20I
 */
public class LT3499MaximizeActiveSectionWithTradeI {
    public int maxActiveSectionsAfterTrade(String s) {
        return new Method1.Solution().maxActiveSectionsAfterTrade(s);
    }

    public int maxActiveSectionsAfterTradeV2(String s) {
        return new Method2.Solution().maxActiveSectionsAfterTrade(s);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 一次交易把一段 $1$ 两侧的 $0$ 段一起翻成 $1$，收益是这两段 $0$ 的长度之和，再加原本所有 $1$。 $n≤ 10^5$，按段扫描。 不相邻的两段 $0$ 无法被同一次交易合并，因此只需相邻的 $0$ 段对。 双指针切出 runs： $1$ 的长度直接累加；相邻两段 $0$ 用 $pre+cur$ 更新 $mx$。答案为 $1$ 的总数加 $mx$。 题目实际上等价于求字符串 $s$ 中，字符 `'1'` 的数量，再加上相邻两个连续的字符 `'0'` 串中 `'0'` 的最大数量。 因此，我们可以使用双指针来遍历字符串 $s$，用一个变量 $mx$ 来记录相邻两个连续的字符 `'0'` 串中 `'0'` 的最大数量。我们还需要一个变量 $pre$ 来记录上一个连续的字符 `'0'` 串的数量。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3499.Maximize%20Active%20Section%20with%20Trade%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxActiveSectionsAfterTrade(String s) {
                // 一次交易把一段 1 两侧的 0 段一起翻成 1，收益是这两段 0 的长度之和，再加原本所有 1。 n\le 10^5，按段扫描。 不相邻的两段 0 无法被同一次交易合并，因此只需相邻的 0 段对。 双指针切出 runs： 1 的长度直接累加；相邻两段 0 用 pre+cur 更新 mx。答案为 1 的总数加 mx。
                int n = s.length();
                int ans = 0, i = 0;
                int pre = Integer.MIN_VALUE, mx = 0;

                while (i < n) {
                    int j = i + 1;
                    while (j < n && s.charAt(j) == s.charAt(i)) {
                        j++;
                    }
                    int cur = j - i;
                    if (s.charAt(i) == '1') {
                        ans += cur;
                    } else {
                        // mx 是滚动维护的历史最大值。新候选 pre + cur 不能改进时保留原值。
                        mx = Math.max(mx, pre + cur);
                        pre = cur;
                    }
                    i = j;
                }

                ans += mx;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3499.%20Maximize%20Active%20Section%20with%20Trade%20I
     */
    public static class Method2 {
        public static class Solution {
          public int maxActiveSectionsAfterTrade(String s) {
            List<Integer> zeroGroupLengths = new ArrayList<>();
            int maxZeroMerge = 0;

            for (int i = 0; i < s.length(); ++i) {
              if (s.charAt(i) == '0') {
                if (i > 0 && s.charAt(i - 1) == '0')
                  zeroGroupLengths.set(zeroGroupLengths.size() - 1,
                                       zeroGroupLengths.get(zeroGroupLengths.size() - 1) + 1);
                else
                  zeroGroupLengths.add(1);
              }
            }

            for (int i = 0; i < zeroGroupLengths.size() - 1; ++i)
              maxZeroMerge = Math.max(maxZeroMerge, zeroGroupLengths.get(i) + zeroGroupLengths.get(i + 1));

            return (int) s.chars().filter(c -> c == '1').count() + maxZeroMerge;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3499, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3499,\"name\":\"maxActiveSectionsAfterTrade\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"01\"],\"expected\":1},{\"inputs\":[\"0100\"],\"expected\":4},{\"inputs\":[\"1000100\"],\"expected\":7},{\"inputs\":[\"01010\"],\"expected\":4}]}";
}
