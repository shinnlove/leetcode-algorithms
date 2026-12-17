package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 2553 · 分割数组中数字的数位 / Separate the Digits in an Array · Easy
 * 配套笔记  ../LT_2553_数组与哈希_分割数组中数字的数位.md
 * 手算样例 1（参数列表 → 参考结果）  [[13,25,83,77]] → [1,3,2,5,8,3,7,7]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1251
 * https://leetcode.cn/problems/separate-the-digits-in-an-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
 */
public class LT2553SeparateTheDigitsInAnArray {
    public int[] separateDigits(int[] nums) {
        return new Method1.Solution().separateDigits(nums);
    }

    /**
     * 解法 1 · 模拟
     * 按原顺序把每个整数拆成十进制数位。除十得到的是逆序数位，收集后反转再拼到答案即可。
     * 时间复杂度 O(n log_{10} M)，空间复杂度 O(n log_{10} M)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] separateDigits(int[] nums) {
                List<Integer> res = new ArrayList<>();
                for (int x : nums) {
                    List<Integer> t = new ArrayList<>();
                    for (; x > 0; x /= 10) {
                        t.add(x % 10);
                    }
                    Collections.reverse(t);
                    res.addAll(t);
                }
                int[] ans = new int[res.size()];
                for (int i = 0; i < ans.length; ++i) {
                    ans[i] = res.get(i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2553.%20Separate%20the%20Digits%20in%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int[] separateDigits(int[] nums) {
            List<Integer> ans = new ArrayList<>();

            for (final int num : nums)
              for (final char c : String.valueOf(num).toCharArray())
                ans.add(c - '0');

            return ans.stream().mapToInt(Integer::intValue).toArray();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2553, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2553,\"name\":\"separateDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[13,25,83,77]],\"expected\":[1,3,2,5,8,3,7,7]},{\"inputs\":[[7,1,3,9]],\"expected\":[7,1,3,9]}]}";
}
