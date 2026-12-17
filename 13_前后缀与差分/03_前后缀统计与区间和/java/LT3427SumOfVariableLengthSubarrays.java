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
 * LeetCode 3427 · 变长子数组求和 / Sum of Variable Length Subarrays · Easy
 * 配套笔记  ../LT_3427_前后缀与差分_变长子数组求和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1]] → 11
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1178
 * https://leetcode.cn/problems/sum-of-variable-length-subarrays/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3427.Sum%20of%20Variable%20Length%20Subarrays/README.md
 */
public class LT3427SumOfVariableLengthSubarrays {
    public int subarraySum(int[] nums) {
        return new Method1.Solution().subarraySum(nums);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 每个下标 $i$ 对应子数组 $nums[max(0,i-nums[i]):i]$，求这些子数组之和。 $n≤ 100$，即便朴素双重循环也可过。 每个询问都是一段前缀和之差。若每次现场累加，会重复访问同一前缀。 预处理 $s[i]=nums[0]+…+nums[i-1]$，则第 $i$ 段的和为 $s[i+1]-s[max(0,i-x)]$。全部相加即答案。
     * 前缀或分组累计使每个元素只处理常数次。总时间 O(n)，数组型预处理 O(n) 空间，若滚动保存可更低。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3427.Sum%20of%20Variable%20Length%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarraySum(int[] nums) {
                int n = nums.length;
                int[] s = new int[n + 1];
                for (int i = 1; i <= n; ++i) {
                    s[i] = s[i - 1] + nums[i - 1];
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 7 → 11。
                    ans += s[i + 1] - s[Math.max(0, i - nums[i])];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3427.%20Sum%20of%20Variable%20Length%20Subarrays
     */
    public static class Method2 {
        public static class Solution {
          public int subarraySum(int[] nums) {
            final int n = nums.length;
            int ans = 0;
            int[] prefix = new int[n + 1];

            for (int i = 0; i < n; ++i)
              prefix[i + 1] = prefix[i] + nums[i];

            for (int i = 0; i < n; ++i)
              ans += prefix[i + 1] - prefix[Math.max(0, i - nums[i])];

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3427, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3427,\"name\":\"subarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1]],\"expected\":11},{\"inputs\":[[3,1,1,2]],\"expected\":13}]}";
}
