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
 * LeetCode 3688 · 偶数的按位或运算 / Bitwise OR of Even Numbers in an Array · Easy
 * 配套笔记  ../LT_3688_位运算_偶数的按位或运算.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 6
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1902
 * https://leetcode.cn/problems/bitwise-or-of-even-numbers-in-an-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
 */
public class LT3688BitwiseOrOfEvenNumbersInAnArray {
    public int evenNumberBitwiseORs(int[] nums) {
        return new Method1.Solution().evenNumberBitwiseORs(nums);
    }

    /**
     * 解法 1 · 模拟
     * 只对偶数做按位或。没有偶数时答案为 $0$，与或的单位元一致。 过滤偶数后 $reduce$ 求或，初值 $0$。 $n≤ 100$，一次遍历。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int evenNumberBitwiseORs(int[] nums) {
                int ans = 0;
                for (int x : nums) {
                    if (x % 2 == 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 6 → 6。
                        ans |= x;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3688, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3688,\"name\":\"evenNumberBitwiseORs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6]],\"expected\":6},{\"inputs\":[[7,9,11]],\"expected\":0},{\"inputs\":[[1,8,16]],\"expected\":24}]}";
}
