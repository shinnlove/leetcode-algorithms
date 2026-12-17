package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.Arrays;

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
 * LeetCode 2967 · 使数组成为等数数组的最小代价 / Minimum Cost to Make Array Equalindromic · Medium
 * 配套笔记  ../LT_2967_二分查找_使数组成为等数数组的最小代价.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 6
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1803
 * https://leetcode.cn/problems/minimum-cost-to-make-array-equalindromic/
 * 预处理 + 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
 */
public class LT2967MinimumCostToMakeArrayEqualindromic {
    public long minimumCost(int[] nums) {
        return new Method1.Solution().minimumCost(nums);
    }

    /**
     * 解法 1 · 预处理 + 排序 + 二分查找
     * 把所有数改成同一个回文数，代价为绝对差之和，最优目标接近中位数。回文数可在 $[1,10^5]$ 枚举半边并镜像，预处理排序后的 $ps$。 对 $nums$ 排序取中位数，在 $ps$ 中二分出邻近的两三个回文，计算代价取最小。 $n ≤ 10^5$，避免枚举全部目标。
     * 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是回文数组 ps 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static long[] ps;
            private int[] nums;

            static {
                ps = new long[2 * (int) 1e5];
                for (int i = 1; i <= 1e5; i++) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  "1" → "2" → "3" → "4"。
                    String s = Integer.toString(i);
                    String t1 = new StringBuilder(s).reverse().toString();
                    String t2 = new StringBuilder(s.substring(0, s.length() - 1)).reverse().toString();
                    ps[2 * i - 2] = Long.parseLong(s + t1);
                    ps[2 * i - 1] = Long.parseLong(s + t2);
                }
                // 2. 先使 ps 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(ps);
            }

            public long minimumCost(int[] nums) {
                this.nums = nums;
                // 3. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int i = Arrays.binarySearch(ps, nums[nums.length / 2]);
                i = i < 0 ? -i - 1 : i;
                long ans = 1L << 60;
                for (int j = i - 1; j <= i + 1; j++) {
                    if (0 <= j && j < ps.length) {
                        // 4. ans 是滚动维护的历史最小值。新候选 f(ps[j]) 不能改进时保留原值。
                        ans = Math.min(ans, f(ps[j]));
                    }
                }
                return ans;
            }

            private long f(long x) {
                long ans = 0;
                for (int v : nums) {
                    ans += Math.abs(v - x);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2967.%20Minimum%20Cost%20to%20Make%20Array%20Equalindromic
     */
    public static class Method2 {
        public static class Solution {
          public long minimumCost(int[] nums) {
            // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(nums);
            final int median = nums[nums.length / 2];
            final int nextPalindrome = getPalindrome(median, 1);
            final int prevPalindrome = getPalindrome(median, -1);
            return Math.min(cost(nums, nextPalindrome), cost(nums, prevPalindrome));
          }

          // Returns the cost to change all the numbers to `palindrome`.
          private long cost(int[] nums, int palindrome) {
            return Arrays.stream(nums).mapToLong(num -> Math.abs(palindrome - num)).sum();
          }

          // Returns the palindrome `p`, where p = num + a * delta and a > 0.
          private int getPalindrome(int num, int delta) {
            while (!isPalindrome(num))
              num += delta;
            return num;
          }

          private boolean isPalindrome(int num) {
            final String original = Integer.toString(num);
            final String reversed = new StringBuilder(original).reverse().toString();
            return original.equals(reversed);
          }
        }
    }


    /**
     * 解法 3 · 乘除取位实现
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2967_minimum_cost_to_make_array_equalindromic/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long minimumCost(int[] nums) {
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int len = nums.length;
                int m = len % 2 != 0 ? len / 2 : len / 2 - 1;
                int previousPalindrome = getPreviousPalindrome(nums[m]);
                int nextPalindrome = getNextPalindrome(nums[m]);
                long ans1 = 0;
                long ans2 = 0;
                for (int num : nums) {
                    // 2. 样例 1 中，观察本行执行后 ans1 的变化（节选）  2 → 3 → 3 → 4。
                    ans1 += Math.abs(previousPalindrome - num);
                    ans2 += Math.abs(nextPalindrome - num);
                }
                return Math.min(ans1, ans2);
            }

            private int getPreviousPalindrome(int num) {
                int previousPalindrome = num;
                while (!isPalindrome(previousPalindrome)) {
                    previousPalindrome--;
                }
                return previousPalindrome;
            }

            private int getNextPalindrome(int num) {
                int nextPalindrome = num;
                while (!isPalindrome(nextPalindrome)) {
                    nextPalindrome++;
                }
                return nextPalindrome;
            }

            private boolean isPalindrome(int num) {
                int copyNum = num;
                int reverseNum = 0;
                while (num > 0) {
                    reverseNum = reverseNum * 10 + num % 10;
                    num /= 10;
                }
                return copyNum == reverseNum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2967, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2967,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":6},{\"inputs\":[[10,12,13,14,15]],\"expected\":11},{\"inputs\":[[22,33,22,33,22]],\"expected\":22}]}";
}
