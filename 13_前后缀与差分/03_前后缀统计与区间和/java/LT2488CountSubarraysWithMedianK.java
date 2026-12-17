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
 * LeetCode 2488 · 统计中位数为 K 的子数组 / Count Subarrays With Median K · Hard
 * 配套笔记  ../LT_2488_前后缀与差分_统计中位数为_K_的子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,1,4,5],4] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1147
 * https://leetcode.cn/problems/count-subarrays-with-median-k/
 * 遍历 + 计数、写法一：哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
 */
public class LT2488CountSubarraysWithMedianK {
    public int countSubarrays(int[] nums, int k) {
        return new Method1.Solution().countSubarrays(nums, k);
    }

    public int countSubarraysV2(int[] nums, int k) {
        return new Method2.Solution().countSubarrays(nums, k);
    }

    /**
     * 解法 1 · 遍历 + 计数
     * 数组是 $1..n$ 的排列，中位数为 $k$ 的子数组必须包含 $k$，且其中大于 $k$ 与小于 $k$ 的个数之差为 $0$（奇数长）或 $1$（偶数长）。 $n ≤ 10^5$，从 $k$ 的位置向右统计差 $x$ 的出现次数，再向左用 $-x$ 与 $-x+1$ 配对。 单独一侧差在 $\{0,1\}$ 的段也计入。哈希表存右侧差的频次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countSubarrays(int[] nums, int k) {
                int n = nums.length;
                int i = 0;
                for (; nums[i] != k; ++i) {
                }
                int[] cnt = new int[n << 1 | 1];
                int ans = 1;
                int x = 0;
                // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; ++j) {
                    x += nums[j] > k ? 1 : -1;
                    if (x >= 0 && x <= 1) {
                        ++ans;
                    }
                    // 2. cnt 以 x + n 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x + n];
                }
                x = 0;
                for (int j = i - 1; j >= 0; --j) {
                    x += nums[j] > k ? 1 : -1;
                    if (x >= 0 && x <= 1) {
                        ++ans;
                    }
                    ans += cnt[-x + n] + cnt[-x + 1 + n];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 写法一：哈希表
     * 为避免出现负数下标，$sum$ 初始化为 $n$。
     * 时间复杂度：O(n)，其中 n 为 nums 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
     */
    public static class Method2 {
        public static class Solution {
            public int countSubarrays(int[] nums, int k) {
                int n = nums.length;
                int[] cnt = new int[n * 2];
                cnt[n] = 1;
                int sum = n;
                int ans = 0;
                boolean foundK = false;
                for (int x : nums) {
                    if (x == k) {
                        foundK = true;
                    } else if (x < k) {
                        // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  4 → 3 → 2。
                        sum--;
                    } else {
                        sum++;
                    }
                    if (!foundK) {
                        cnt[sum]++; // 统计 k 左边的前缀和的出现次数
                    } else {
                        // 2. 本轮对 ans 的贡献是 cnt[sum] + cnt[sum - 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cnt[sum] + cnt[sum - 1];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2488.%20Count%20Subarrays%20With%20Median%20K
     */
    public static class Method3 {
        public static class Solution {
          public int countSubarrays(int[] nums, int k) {
            final int INDEX = find(nums, k);
            int ans = 0;
            Map<Integer, Integer> count = new HashMap<>();

            for (int i = INDEX, balance = 0; i >= 0; --i) {
              if (nums[i] < k)
                --balance;
              else if (nums[i] > k)
                ++balance;
              // count 用 balance 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(balance, 1, Integer::sum);
            }

            for (int i = INDEX, balance = 0; i < nums.length; ++i) {
              if (nums[i] < k)
                --balance;
              else if (nums[i] > k)
                ++balance;
              // The subarray that has balance == 0 or 1 having median equal to k.
              // So, add count[0 - balance] and count[1 - balance] to `ans`.
              ans += count.getOrDefault(-balance, 0) + count.getOrDefault(1 - balance, 0);
            }

            return ans;
          }

          private int find(int[] nums, int k) {
            for (int i = 0; i < nums.length; ++i)
              if (nums[i] == k)
                return i;
            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2488, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2488,\"name\":\"countSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1,4,5],4],\"expected\":3},{\"inputs\":[[2,3,1],3],\"expected\":1}]}";
}
