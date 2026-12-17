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
 * LeetCode 2606 · 找到最大开销的子字符串 / Find the Substring With Maximum Cost · Medium
 * 配套笔记  ../LT_2606_前后缀与差分_找到最大开销的子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["adaa","d",[-1000]] → 2
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1668
 * https://leetcode.cn/problems/find-the-substring-with-maximum-cost/
 * 前缀和 + 维护前缀和的最小值、转化为最大子数组和问题、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/101/b/README.md
 */
public class LT2606FindTheSubstringWithMaximumCost {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        return new Method1.Solution().maximumCostSubstring(s, chars, vals);
    }

    public int maximumCostSubstringV2(String s, String chars, int[] vals) {
        return new Method2.Solution().maximumCostSubstring(s, chars, vals);
    }

    public int maximumCostSubstringV3(String s, String chars, int[] vals) {
        return new Method3.Solution().maximumCostSubstring(s, chars, vals);
    }

    /**
     * 解法 1 · 前缀和 + 维护前缀和的最小值
     * 子串开销是区间价值和，空串开销为 $0$。若枚举左右端点再求和， $n ≤ 10^5$ 不可行。 固定右端后，最大开销等于当前前缀和减去历史上的最小前缀和（含空前缀 $0$）。因此扫一遍维护前缀和 $tot$ 及其最小值 $mi$，用 $tot-mi$ 更新答案。 字符价值先放入哈希表，未出现的字母取默认序号。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集的大小，本题中 C=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumCostSubstring(String s, String chars, int[] vals) {
                int[] d = new int[26];
                for (int i = 0; i < d.length; ++i) {
                    d[i] = i + 1;
                }
                int m = chars.length();
                for (int i = 0; i < m; ++i) {
                    d[chars.charAt(i) - 'a'] = vals[i];
                }
                int ans = 0, tot = 0, mi = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    int v = d[s.charAt(i) - 'a'];
                    // 1. 本轮对 tot 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    tot += v;
                    ans = Math.max(ans, tot - mi);
                    // 2. mi 是滚动维护的历史最小值。新候选 tot 不能改进时保留原值。
                    mi = Math.min(mi, tot);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 转化为最大子数组和问题
     * 方法一显式维护全局最小前缀。同一问题等价于最大子数组和：若当前累计为负，则丢弃前缀再从下一个字符开始。 Kadane 形式 $f=max(f,0)+v$ 省去前缀数组，答案同样覆盖空串（初值 $0$）。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集的大小，本题中 C=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumCostSubstring(String s, String chars, int[] vals) {
                int[] d = new int[26];
                for (int i = 0; i < d.length; ++i) {
                    d[i] = i + 1;
                }
                int m = chars.length();
                for (int i = 0; i < m; ++i) {
                    d[chars.charAt(i) - 'a'] = vals[i];
                }
                int ans = 0, f = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    int v = d[s.charAt(i) - 'a'];
                    f = Math.max(f, 0) + v;
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 时间复杂度：O(n+／\Sigma／)，其中 n 为 nums 的长度，／\Sigma／ 为字符集合的大小，本题中字符均为小写字母，所以 ／\Sigma／=26。 空间复杂度：O(／\Sigma／)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/101/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumCostSubstring(String s, String chars, int[] vals) {
                int[] mapping = new int[26];
                for (int i = 0; i < 26; i++) {
                    mapping[i] = i + 1;
                }
                for (int i = 0; i < vals.length; i++) {
                    mapping[chars.charAt(i) - 'a'] = vals[i];
                }

                // 最大子数组和（允许子数组为空）
                int ans = 0;
                int f = 0;
                for (char c : s.toCharArray()) {
                    f = Math.max(f, 0) + mapping[c - 'a'];
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2606, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2606,\"name\":\"maximumCostSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"adaa\",\"d\",[-1000]],\"expected\":2},{\"inputs\":[\"abc\",\"abc\",[-1,-1,-1]],\"expected\":0}]}";
}
