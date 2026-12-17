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
 * LeetCode 260 · 只出现一次的数字 III / Single Number III · Medium
 * 配套笔记  ../LT_0260_位运算_只出现一次的数字_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,3,2,5]] → [3,5]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #834
 * https://leetcode.cn/problems/single-number-iii/
 * 位运算、哈希集合、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0260.Single%20Number%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number-iii.md
 */
public class LT0260SingleNumberIII {
    public int[] singleNumber(int[] nums) {
        return new Method1.Solution().singleNumber(nums);
    }

    public int[] singleNumberV2(int[] nums) {
        return new Method2.Solution().singleNumber(nums);
    }

    public int[] singleNumberV3(int[] nums) {
        return new Method3.Solution().singleNumber(nums);
    }

    /**
     * 解法 1 · 位运算
     * 除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 $xs$。二者不等，故 $xs$ 至少有一位为 $1$。 取 $xs$ 的 $lowbit$ 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 $a$，则 $b=xs\oplus a$。 异或运算有以下性质： - 任何数和 $0$ 做异或运算，结果仍然是原来的数，即 $x \oplus 0 = x$； - 任何数和其自身做异或运算，结果是 $0$，即 $x \oplus x = 0$； 由于数组中除了两个数字之外，其他数字都出现了两次，因此我们对数组中的所有数字进行异或运算，得到的结果即为两个只出现一次的数字的异或结果。 而由于这两个数字不相等，因此异或结果中至少存在一位为 $1$。我们可以通过 $lowbit$ 运算找到异或结果中最低位的 $1$，并将数组中的所有数字按照该位是否为 $1$ 分为两组，这样两个只出现一次的数字就被分到了不同的组中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0260.Single%20Number%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] singleNumber(int[] nums) {
                // 除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 xs。二者不等，故 xs 至少有一位为 1。 取 xs 的 lowbit 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 a，则 b=xs\oplus a。
                int xs = 0;
                for (int x : nums) {
                    // 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                    xs ^= x;
                }
                int lb = xs & -xs;
                int a = 0;
                for (int x : nums) {
                    if ((x & lb) != 0) {
                        a ^= x;
                    }
                }
                int b = xs ^ a;
                return new int[] {a, b};
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * A hash set can track numbers we have seen. When we encounter a number for the first time, we add it. When we see it again, we remove it. After processing all numbers, only the two unique elements remain in the set.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number-iii.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] singleNumber(int[] nums) {
                HashSet<Integer> seen = new HashSet<>();
                for (int num : nums) {
                    if (seen.contains(num)) {
                        seen.remove(num);
                    } else {
                        // 样例 1 中，观察本行执行后 seen 的变化（节选）  [1] → [1,2] → [2,3] → [3,5]。
                        seen.add(num);
                    }
                }

                int[] res = new int[2];
                int index = 0;
                for (int num : seen) {
                    res[index++] = num;
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * Sorting the array groups duplicate numbers together. After sorting, each element should equal either its left or right neighbor if it has a duplicate. Elements that differ from both neighbors are the unique numbers we seek.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number-iii.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] singleNumber(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                List<Integer> res = new ArrayList<>();
                int n = nums.length;

                for (int i = 0; i < n; i++) {
                    if ((i > 0 && nums[i] == nums[i - 1]) ||
                        (i + 1 < n && nums[i] == nums[i + 1])) {
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [3] → [3,5]。
                    res.add(nums[i]);
                }

                return res.stream().mapToInt(i -> i).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(260, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":260,\"name\":\"singleNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,3,2,5]],\"expected\":[3,5]},{\"inputs\":[[-1,0]],\"expected\":[-1,0]},{\"inputs\":[[0,1]],\"expected\":[1,0]}]}";
}
