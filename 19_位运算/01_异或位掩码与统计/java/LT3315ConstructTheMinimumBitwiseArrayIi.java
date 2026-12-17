package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 3315 · 构造最小位运算数组 II / Construct the Minimum Bitwise Array II · Medium
 * 配套笔记  ../LT_3315_位运算_构造最小位运算数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,7]] → [-1,1,4,3]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1614
 * https://leetcode.cn/problems/construct-the-minimum-bitwise-array-ii/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3315.Construct%20the%20Minimum%20Bitwise%20Array%20II/README.md
 */
public class LT3315ConstructTheMinimumBitwiseArrayIi {
    public int[] minBitwiseArray(List<Integer> nums) {
        return new Method1.Solution().minBitwiseArray(nums);
    }

    /**
     * 解法 1 · 位运算
     * 关系与 I 相同，只是 $x$ 可至 $10^9$。位运算结论不依赖值域：偶数质数仍只有 $2$，奇数仍把最低 $0$ 的下一位翻转。 循环到第 $32$ 位即可覆盖整个值域，无需按 $x$ 的大小另寻结构。 因此实现与 I 一致，对每个奇数 $x$ 从低位扫描并异或 $2^{i-1}$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3315.Construct%20the%20Minimum%20Bitwise%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] minBitwiseArray(List<Integer> nums) {
                int n = nums.size();
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    int x = nums.get(i);
                    if (x == 2) {
                        ans[i] = -1;
                    } else {
                        for (int j = 1; j < 32; ++j) {
                            // 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                            if ((x >> j & 1) == 0) {
                                ans[i] = x ^ 1 << (j - 1);
                                break;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(\Sigma lognums[i]) \approx O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3315.%20Construct%20the%20Minimum%20Bitwise%20Array%20II
     */
    public static class Method2 {
        public static class Solution {
          // Same as 3314. Construct the Minimum Bitwise Array I
          public int[] minBitwiseArray(List<Integer> nums) {
            int[] ans = new int[nums.size()];

            for (int i = 0; i < nums.size(); ++i)
              ans[i] = nums.get(i) == 2 ? -1 : nums.get(i) - getLeadingOneOfLastGroupOfOnes(nums.get(i));

            return ans;
          }

          // Returns the leading one of the last group of 1s in the binary
          // representation of num. For example, if num = 0b10111, the leading one of
          // the last group of 1s is 0b100.
          private int getLeadingOneOfLastGroupOfOnes(int num) {
            int leadingOne = 1;
            while ((num & leadingOne) > 0)
              leadingOne <<= 1;
            return leadingOne >> 1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3315, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3315,\"name\":\"minBitwiseArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,7]],\"expected\":[-1,1,4,3]},{\"inputs\":[[11,13,31]],\"expected\":[9,12,15]}]}";
}
