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
 * LeetCode 1218 · 最长定差子序列 / Longest Arithmetic Subsequence of Given Difference · Medium
 * 配套笔记  ../LT_1218_动态规划_最长定差子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],1] → 4
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #931
 * https://leetcode.cn/problems/longest-arithmetic-subsequence-of-given-difference/
 * 动态规划、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
 */
public class LT1218LongestArithmeticSubsequenceOfGivenDifference {
    public int longestSubsequence(int[] arr, int difference) {
        return new Method1.Solution().longestSubsequence(arr, difference);
    }

    public int longestSubsequenceV2(int[] arr, int difference) {
        return new Method2.Solution().longestSubsequence(arr, difference);
    }

    /**
     * 解法 1 · 动态规划
     * 子序列需保持原相对顺序且公差固定为 $difference$。 $n ≤ 10^5$，枚举子集不可行。以 $x$ 结尾的最长长度只依赖以 $x-difference$ 结尾的长度，且该前驱若存在必已在此前出现。 从左到右扫描，令 $f[x]=f[x-difference]+1$。哈希表按值索引前驱，一遍得到所有结尾处的最长长度，取最大即可。 我们可以使用哈希表 $f$ 来存储以 $x$ 结尾的最长等差子序列的长度。 遍历数组 $arr$，对于每个元素 $x$，我们更新 $f[x]$ 为 $f[x - difference] + 1$。 遍历结束后，我们返回 $f$ 中的最大值作为答案返回即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestSubsequence(int[] arr, int difference) {
                // 子序列需保持原相对顺序且公差固定为 difference。 n \le 10^5，枚举子集不可行。以 x 结尾的最长长度只依赖以 x-difference 结尾的长度，且该前驱若存在必已在此前出现。 从左到右扫描，令 f[x]=f[x-difference]+1。哈希表按值索引前驱，一遍得到所有结尾处的最长长度，取最大即可。
                Map<Integer, Integer> f = new HashMap<>();
                int ans = 0;
                for (int x : arr) {
                    // 查 f 时，键 x - difference 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    f.put(x, f.getOrDefault(x - difference, 0) + 1);
                    ans = Math.max(ans, f.get(x));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
     */
    public static class Method2 {
        public static class Solution {
          public int longestSubsequence(int[] arr, int difference) {
            int ans = 0;
            Map<Integer, Integer> lengthAt = new HashMap<>();

            for (final int a : arr) {
              // 查 lengthAt 时，键 a - difference 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              lengthAt.put(a, lengthAt.getOrDefault(a - difference, 0) + 1);
              ans = Math.max(ans, lengthAt.get(a));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1218, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1218,\"name\":\"longestSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],1],\"expected\":4},{\"inputs\":[[1,3,5,7],1],\"expected\":1},{\"inputs\":[[1,5,7,8,5,3,4,2,1],-2],\"expected\":4}]}";
}
