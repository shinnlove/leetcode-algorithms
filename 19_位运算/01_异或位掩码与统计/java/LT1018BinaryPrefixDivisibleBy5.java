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
 * LeetCode 1018 · 可被 5 整除的二进制前缀 / Binary Prefix Divisible By 5 · Easy
 * 配套笔记  ../LT_1018_位运算_可被_5_整除的二进制前缀.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,1]] → [true,false,false]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1304
 * https://leetcode.cn/problems/binary-prefix-divisible-by-5/
 * 模拟、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1018.Binary%20Prefix%20Divisible%20By%205/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1018.%20Binary%20Prefix%20Divisible%20By%205
 */
public class LT1018BinaryPrefixDivisibleBy5 {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        return new Method1.Solution().prefixesDivBy5(nums);
    }

    public List<Boolean> prefixesDivBy5V2(int[] nums) {
        return new Method2.Solution().prefixesDivBy5(nums);
    }

    /**
     * 解法 1 · 模拟
     * 每个前缀对应的整数可直接算出再判断能否被 $5$ 整除，但 $n≤ 10^5$ 时数值高达 $2^{10^5}$，不能真的保存。可整除性只需要模 $5$。 新前缀等于旧值左移一位再或上当前位，即 $x≤ftarrow (2x+v)\bmod 5$。 按此递推每个前缀的余数，余数为 $0$ 则该前缀合法。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1018.Binary%20Prefix%20Divisible%20By%205/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Boolean> prefixesDivBy5(int[] nums) {
                List<Boolean> ans = new ArrayList<>();
                int x = 0;
                for (int v : nums) {
                    x = (x << 1 | v) % 5;
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [true] → [true,false] → [true,false,false]。
                    ans.add(x == 0);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1018.%20Binary%20Prefix%20Divisible%20By%205
     */
    public static class Method2 {
        public static class Solution {
          public List<Boolean> prefixesDivBy5(int[] nums) {
            List<Boolean> ans = new ArrayList<>();
            int curr = 0;

            for (final int num : nums) {
              // 样例 1 中，观察本行执行后 curr 的变化（节选）  0 → 1 → 3。
              curr = (curr * 2 + num) % 5;
              ans.add(curr % 5 == 0);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1018, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1018,\"name\":\"prefixesDivBy5\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,1]],\"expected\":[true,false,false]},{\"inputs\":[[1,1,1]],\"expected\":[false,false,false]}]}";
}
