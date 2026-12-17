package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 3097 · 或值至少为 K 的最短子数组 II / Shortest Subarray With OR at Least K II · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1586
 * https://leetcode.cn/problems/shortest-subarray-with-or-at-least-k-ii/
 * 双指针 + 计数、哈希计数、位运算、LogTrick
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3097.Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3097.%20Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/127/c/README.md
 */
public class LT3097ShortestSubarrayWithOrAtLeastKIi {
    public int minimumSubarrayLength(int[] nums, int k) {
        return new Method1.Solution().minimumSubarrayLength(nums, k);
    }

    public int minimumSubarrayLengthV2(int[] nums, int k) {
        return new Method2.Solution().minimumSubarrayLength(nums, k);
    }

    public int minimumSubarrayLengthV3(int[] nums, int k) {
        return new Method3.Solution().minimumSubarrayLength(nums, k);
    }

    /**
     * 解法 1 · 双指针 + 计数
     * 题意与 I 相同，但 $n ≤ 2 × 10^5$，枚举子数组不再可行。 I 中「或值随右端单调、用位计数支持左端删除」的做法已是 $O(n log M)$，直接套用即可。 同一套双指针加 $32$ 位计数维护当前或值。
     * 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 和 M 分别是数组的长度和数组中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3097.Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumSubarrayLength(int[] nums, int k) {
                int n = nums.length;
                int[] cnt = new int[32];
                int ans = n + 1;
                for (int i = 0, j = 0, s = 0; j < n; ++j) {
                    s |= nums[j];
                    for (int h = 0; h < 32; ++h) {
                        if ((nums[j] >> h & 1) == 1) {
                            ++cnt[h];
                        }
                    }
                    for (; s >= k && i <= j; ++i) {
                        ans = Math.min(ans, j - i + 1);
                        for (int h = 0; h < 32; ++h) {
                            if ((nums[i] >> h & 1) == 1) {
                                if (--cnt[h] == 0) {
                                    s ^= 1 << h;
                                }
                            }
                        }
                    }
                }
                return ans > n ? -1 : ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、位运算
     * 完整实现位于本题的 Java 文件。返回处 `return ors` 给出了这一版最终取值的位置。
     * 时间 O(30n) = O(n)，空间 O(30) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3097.%20Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II
     */
    public static class Method2 {
        public static class Solution {
          // Same as 3095. Shortest Subarray With OR at Least K I
          public int minimumSubarrayLength(int[] nums, int k) {
            final int MAX = 50;
            final int n = nums.length;
            int ans = n + 1;
            int ors = 0;
            int[] count = new int[MAX + 1];

            for (int l = 0, r = 0; r < n; ++r) {
              ors = orNum(ors, nums[r], count);
              while (ors >= k && l <= r) {
                ans = Math.min(ans, r - l + 1);
                ors = undoOrNum(ors, nums[l], count);
                ++l;
              }
            }

            return (ans == n + 1) ? -1 : ans;
          }

          private static final int MAX_BIT = 30;

          private int orNum(int ors, int num, int[] count) {
            for (int i = 0; i < MAX_BIT; ++i)
              if ((num >> i & 1) == 1 && ++count[i] == 1)
                ors += 1 << i;
            return ors;
          }

          private int undoOrNum(int ors, int num, int[] count) {
            for (int i = 0; i < MAX_BIT; ++i)
              if ((num >> i & 1) == 1 && --count[i] == 0)
                ors -= 1 << i;
            return ors;
          }
        }
    }

    /**
     * 解法 3 · LogTrick
     * 本题和 3171. 找到按位或最接近 K 的子数组 思路是一样的，我的题解 详细解释了两个方法的原理。本文只留代码。
     * 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。由于 10^9<2^{30}，二进制数对应集合的大小不会超过 30，因此在或运算下，每个数字至多可以增大 30 次（从空集增大到有 30 个元素）。总体上看，二重循环的总循环次数等于每个数字可以增大的次数之和，即 O(nlog U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/127/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumSubarrayLength(int[] nums, int k) {
                int ans = Integer.MAX_VALUE;
                for (int i = 0; i < nums.length; i++) {
                    int x = nums[i];
                    if (x >= k) {
                        return 1;
                    }
                    for (int j = i - 1; j >= 0 && (nums[j] | x) != nums[j]; j--) {
                        nums[j] |= x;
                        if (nums[j] >= k) {
                            ans = Math.min(ans, i - j + 1);
                        }
                    }
                }
                return ans == Integer.MAX_VALUE ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3097, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3097,\"name\":\"minimumSubarrayLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],2],\"expected\":1},{\"inputs\":[[2,1,8],10],\"expected\":3},{\"inputs\":[[1,2],0],\"expected\":1}]}";
}
