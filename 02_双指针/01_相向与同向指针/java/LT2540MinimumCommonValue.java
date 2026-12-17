package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 2540 · 最小公共值 / Minimum Common Value · Easy
 * 配套笔记  ../LT_2540_双指针_最小公共值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[2,4]] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1599
 * https://leetcode.cn/problems/minimum-common-value/
 * 双指针、逐项迭代、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2540.Minimum%20Common%20Value/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2540.%20Minimum%20Common%20Value
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/96/a/README.md
 */
public class LT2540MinimumCommonValue {
    public int getCommon(int[] nums1, int[] nums2) {
        return new Method1.Solution().getCommon(nums1, nums2);
    }

    public int getCommonV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().getCommon(nums1, nums2);
    }

    public int getCommonV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().getCommon(nums1, nums2);
    }

    /**
     * 解法 1 · 双指针
     * 两数组均已升序且各自无重复，求最小的公共元素。把一侧放入集合再扫描另一侧，额外占用线性空间。 双指针同时前进：相等即当前值为最小公共元；较小一侧右移。至多各走一遍，空间常数。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2540.Minimum%20Common%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getCommon(int[] nums1, int[] nums2) {
                int m = nums1.length, n = nums2.length;
                for (int i = 0, j = 0; i < m && j < n;) {
                    if (nums1[i] == nums2[j]) {
                        return nums1[i];
                    }
                    if (nums1[i] < nums2[j]) {
                        ++i;
                    } else {
                        ++j;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2540.%20Minimum%20Common%20Value
     */
    public static class Method2 {
        public static class Solution {
          public int getCommon(int[] nums1, int[] nums2) {
            int i = 0; // nums1's index
            int j = 0; // nums2's index

            while (i < nums1.length && j < nums1.length) {
              if (nums1[i] == nums2[j])
                return nums1[i];
              if (nums1[i] < nums2[j])
                ++i;
              else
                ++j;
            }

            return -1;
          }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 构建一侧哈希集合并扫描另一侧，期望 O(n+m) 时间，O(n+m) 空间上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/96/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int getCommon(int[] nums1, int[] nums2) {
                int i = 0, n = nums1.length;
                int j = 0, m = nums2.length;
                while (i < n && j < m) {
                    if (nums1[i] == nums2[j]) {
                        return nums1[i];
                    }
                    if (nums1[i] < nums2[j]) {
                        i++;
                    } else {
                        j++;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2540, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2540,\"name\":\"getCommon\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[2,4]],\"expected\":2},{\"inputs\":[[1,2,3,6],[2,3,4,5]],\"expected\":2}]}";
}
