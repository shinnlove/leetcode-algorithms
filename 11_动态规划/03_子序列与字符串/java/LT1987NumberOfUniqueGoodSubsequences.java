package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 1987 · 不同的好子序列数目 / Number of Unique Good Subsequences · Hard
 * 配套笔记  ../LT_1987_动态规划_不同的好子序列数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["001"] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1749
 * https://leetcode.cn/problems/number-of-unique-good-subsequences/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1987.Number%20of%20Unique%20Good%20Subsequences/README.md
 */
public class LT1987NumberOfUniqueGoodSubsequences {
    public int numberOfUniqueGoodSubsequences(String binary) {
        return new Method1.Solution().numberOfUniqueGoodSubsequences(binary);
    }

    /**
     * 解法 1 · 动态规划
     * 好子序列不以 $0$ 开头（单独的 $0$ 除外）。不同子序列若按集合计数，需避免重复拼接。 $f$ 统计以 $1$ 结尾、 $g$ 统计以 $1$ 开头且以 $0$ 结尾的不同串。遇 $0$ 时旧串均可补 $0$ 更新 $g$；遇 $1$ 时可补在 $f$、 $g$ 之后或单开。 若出现过 $0$，答案再加单独的 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1987.Number%20of%20Unique%20Good%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfUniqueGoodSubsequences(String binary) {
                final int mod = (int) 1e9 + 7;
                int f = 0, g = 0;
                int ans = 0;
                for (int i = 0; i < binary.length(); ++i) {
                    if (binary.charAt(i) == '0') {
                        g = (g + f) % mod;
                        ans = 1;
                    } else {
                        f = (f + g + 1) % mod;
                    }
                }
                ans = (ans + f + g) % mod;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1987, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1987,\"name\":\"numberOfUniqueGoodSubsequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"001\"],\"expected\":2},{\"inputs\":[\"11\"],\"expected\":2},{\"inputs\":[\"101\"],\"expected\":5}]}";
}
