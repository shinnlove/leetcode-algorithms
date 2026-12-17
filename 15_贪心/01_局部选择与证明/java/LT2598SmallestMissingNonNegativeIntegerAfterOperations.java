package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2598 · 执行操作后的最大 MEX / Smallest Missing Non-negative Integer After Operations · Medium
 * 配套笔记  ../LT_2598_贪心_执行操作后的最大_MEX.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-10,7,13,6,8],5] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1874
 * https://leetcode.cn/problems/smallest-missing-non-negative-integer-after-operations/
 * 计数、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2598.Smallest%20Missing%20Non-negative%20Integer%20After%20Operations/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/337/d/README.md
 */
public class LT2598SmallestMissingNonNegativeIntegerAfterOperations {
    public int findSmallestInteger(int[] nums, int value) {
        return new Method1.Solution().findSmallestInteger(nums, value);
    }

    public int findSmallestIntegerV2(int[] nums, int m) {
        return new Method2.Solution().findSmallestInteger(nums, m);
    }

    /**
     * 解法 1 · 计数
     * 每个数可加减任意次 $value$，即可以变成与它同余的任意整数。求操作后能达到的最小 $mex$。 同余类 $r$ 能提供 $r,r+value,r+2value,\ldots$。从 $0$ 起依次需要余数 $0,1,\ldots$，某余数用尽时该整数即为 $mex$。统计各余数个数后线性扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(value)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2598.Smallest%20Missing%20Non-negative%20Integer%20After%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findSmallestInteger(int[] nums, int value) {
                int[] cnt = new int[value];
                for (int x : nums) {
                    ++cnt[(x % value + value) % value];
                }
                for (int i = 0;; ++i) {
                    if (cnt[i % value]-- == 0) {
                        return i;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。由于加多少个数，就只能减多少个数，所以第二个循环至多循环 $O(n)$ 次。 - 空间复杂度：$O(min(n,m))$。哈希表中至多有 $O(min(n,m))$ 个元素。 此外，把哈希表换成数组更快。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/337/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findSmallestInteger(int[] nums, int m) {
                int[] cnt = new int[m];
                for (int x : nums) {
                    // cnt 以 (x % m + m) % m 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[(x % m + m) % m]++;
                }

                int i = 0;
                for (int j = 1; j < m; j++) {
                    if (cnt[j] < cnt[i]) {
                        i = j;
                    }
                }

                return m * cnt[i] + i;
            }
        }
    }


    /**
     * 解法 3 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2598.%20Smallest%20Missing%20Non-negative%20Integer%20After%20Operations
     */
    public static class Method3 {
        public static class Solution {
          public int findSmallestInteger(int[] nums, int value) {
            Map<Integer, Integer> count = new HashMap<>();

            for (final int num : nums)
              // 1. count 用 (num % value + value) % value 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge((num % value + value) % value, 1, Integer::sum);

            for (int i = 0; i < nums.length; ++i) {
              // 2. 查 count 时，键 i % value 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              if (count.getOrDefault(i % value, 0) == 0)
                return i;
              count.merge(i % value, -1, Integer::sum);
            }

            return nums.length;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2598, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2598,\"name\":\"findSmallestInteger\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-10,7,13,6,8],5],\"expected\":4},{\"inputs\":[[1,-10,7,13,6,8],7],\"expected\":2}]}";
}
