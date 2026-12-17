package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 2239 · 找到最接近 0 的数字 / Find Closest Number to Zero · Easy
 * 配套笔记  ../LT_2239_数组与哈希_找到最接近_0_的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [[-4,-2,1,4,8]] → 1
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #1041
 * https://leetcode.cn/problems/find-closest-number-to-zero/
 * 一次遍历、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2239.Find%20Closest%20Number%20to%20Zero/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2239.%20Find%20Closest%20Number%20to%20Zero
 */
public class LT2239FindClosestNumberToZero {
    public int findClosestNumber(int[] nums) {
        return new Method1.Solution().findClosestNumber(nums);
    }

    public int findClosestNumberV2(int[] nums) {
        return new Method2.Solution().findClosestNumber(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 找绝对值最小的数；并列时取较大者。 $n ≤ 10^3$，排序后取最靠近零的几个即可，但只需维护当前最优。 一遍扫描：若绝对值更小，或绝对值相同且数值更大，则更新答案。额外空间 $O(1)$。 我们定义一个变量 $d$ 来记录当前最小的距离，初始时 $d=\infty$。然后我们遍历数组，对于每个元素 $x$，我们计算 $y=|x|$，如果 $y \lt d$ 或者 $y=d$ 且 $x \gt ans$，我们就更新答案 $ans=x$ 和 $d=y$。 遍历结束后返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2239.Find%20Closest%20Number%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findClosestNumber(int[] nums) {
                int ans = 0, d = 1 << 30;
                for (int x : nums) {
                    int y = Math.abs(x);
                    if (y < d || (y == d && x > ans)) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  -4 → -2 → 1。
                        ans = x;
                        d = y;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2239.%20Find%20Closest%20Number%20to%20Zero
     */
    public static class Method2 {
        public static class Solution {
          public int findClosestNumber(int[] nums) {
            int ans = 0;
            // 1. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int mn = Integer.MAX_VALUE;

            for (final int num : nums)
              if (Math.abs(num) < mn) {
                // 2. 样例 1 中，观察本行执行后 mn 的变化（节选）  4 → 2 → 1。
                mn = Math.abs(num);
                ans = num;
              } else if (Math.abs(num) == mn && num > ans) {
                ans = num;
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2239, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2239,\"name\":\"findClosestNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-4,-2,1,4,8]],\"expected\":1},{\"inputs\":[[2,-1,1]],\"expected\":1}]}";
}
