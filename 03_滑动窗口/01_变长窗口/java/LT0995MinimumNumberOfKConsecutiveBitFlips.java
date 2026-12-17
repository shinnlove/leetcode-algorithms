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
 * LeetCode 995 · K 连续位的最小翻转次数 / Minimum Number of K Consecutive Bit Flips · Hard
 * 配套笔记  ../LT_0995_滑动窗口_K_连续位的最小翻转次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0],1] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1082
 * https://leetcode.cn/problems/minimum-number-of-k-consecutive-bit-flips/
 * 差分数组、滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
 */
public class LT0995MinimumNumberOfKConsecutiveBitFlips {
    public int minKBitFlips(int[] nums, int k) {
        return new Method1.Solution().minKBitFlips(nums, k);
    }

    public int minKBitFlipsV2(int[] nums, int k) {
        return new Method2.Solution().minKBitFlips(nums, k);
    }

    /**
     * 解法 1 · 差分数组
     * 每次翻转长度为 $k$ 的连续段，使全数组变为 $1$，次数最少。 $n≤ 10^5$，不能模拟每次翻转。从左到右贪心：当前位在此前翻转次数后仍为 $0$，则必须在此开一段。差分数组 $O(1)$ 标记 $[i,i+k)$ 的翻转。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minKBitFlips(int[] nums, int k) {
                int n = nums.length;
                int[] d = new int[n + 1];
                int ans = 0, s = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += d[i];
                    if (s % 2 == nums[i]) {
                        if (i + k > n) {
                            return -1;
                        }
                        // 2. d 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++d[i];
                        --d[i + k];
                        ++s;
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * 差分数组需要线性额外空间。用变量记录当前奇偶，并把翻转起点标成 $-1$，窗口滑出时异或回去，即可在原数组上 $O(1)$ 空间完成同样贪心。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minKBitFlips(int[] nums, int k) {
                int n = nums.length;
                int ans = 0, flipped = 0;
                for (int i = 0; i < n; ++i) {
                    if (i >= k && nums[i - k] == -1) {
                        flipped ^= 1;
                    }
                    if (flipped == nums[i]) {
                        if (i + k > n) {
                            return -1;
                        }
                        flipped ^= 1;
                        ++ans;
                        nums[i] = -1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(995, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":995,\"name\":\"minKBitFlips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0],1],\"expected\":2},{\"inputs\":[[1,1,0],2],\"expected\":-1},{\"inputs\":[[0,0,0,1,0,1,1,0],3],\"expected\":3}]}";
}
