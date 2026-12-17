package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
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
 * LeetCode 360 · 有序转化数组 / Sort Transformed Array · Medium
 * 配套笔记  ../LT_0360_双指针_有序转化数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[-4,-2,2,4],1,3,5] → [3,9,15,33]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1029
 * https://leetcode.cn/problems/sort-transformed-array/
 * 数学 + 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0360.Sort%20Transformed%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/360.%20Sort%20Transformed%20Array
 */
public class LT0360SortTransformedArray {
    public int[] sortTransformedArray(int[] nums, int a, int b, int c) {
        return new Method1.Solution().sortTransformedArray(nums, a, b, c);
    }

    public int[] sortTransformedArrayV2(int[] nums, int a, int b, int c) {
        return new Method2.Solution().sortTransformedArray(nums, a, b, c);
    }

    /**
     * 解法 1 · 数学 + 双指针
     * $nums$ 已排序，对 $ax^2+bx+c$ 后再排序。直接计算再 $O(n log n)$ 排序即可，但二次函数在有序定义域上单调性已知。 $a>0$ 开口向上，两端较大，从答案尾部填较大值； $a≤ 0$ 则两端较小，从头部填较小值。双指针向内收，一次线性完成。 根据数学知识可知，二次函数的图像是一条抛物线，当 $a \gt 0$ 时，抛物线开口向上，顶点为最小值；当 $a \lt 0$ 时，抛物线开口向下，顶点为最大值。 由于数组 $nums$ 已经排好序，我们可以使用双指针分别指向数组的两端，根据 $a$ 的正负决定从结果数组的头部还是尾部开始填充较大（或较小）的值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0360.Sort%20Transformed%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortTransformedArray(int[] nums, int a, int b, int c) {
                // nums 已排序，对 ax^2+bx+c 后再排序。直接计算再 O(n \log n) 排序即可，但二次函数在有序定义域上单调性已知。 a>0 开口向上，两端较大，从答案尾部填较大值； a\le 0 则两端较小，从头部填较小值。双指针向内收，一次线性完成。
                int n = nums.length;
                int[] ans = new int[n];
                int i = 0, j = n - 1;

                IntUnaryOperator f = x -> a * x * x + b * x + c;

                for (int k = 0; k < n; k++) {
                    // 1. 样例 1 中，观察本行执行后 y1 的变化（节选）  9 → 9 → 9 → 3。
                    int y1 = f.applyAsInt(nums[i]);
                    int y2 = f.applyAsInt(nums[j]);
                    // 2. 边界自测  令 a 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > 0) {
                        if (y1 > y2) {
                            ans[n - k - 1] = y1;
                            i++;
                        } else {
                            ans[n - k - 1] = y2;
                            j--;
                        }
                    } else {
                        if (y1 > y2) {
                            ans[k] = y2;
                            j--;
                        } else {
                            ans[k] = y1;
                            i++;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/360.%20Sort%20Transformed%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int[] sortTransformedArray(int[] nums, int a, int b, int c) {
            final int n = nums.length;
            final boolean upward = a > 0;
            int[] ans = new int[n];
            int[] quad = new int[n];

            for (int i = 0; i < nums.length; ++i)
              quad[i] = f(nums[i], a, b, c);

            int i = upward ? n - 1 : 0;
            for (int l = 0, r = n - 1; l <= r;)
              if (upward) // is the maximum in the both ends
                ans[i--] = quad[l] > quad[r] ? quad[l++] : quad[r--];
              else // is the minimum in the both ends
                ans[i++] = quad[l] < quad[r] ? quad[l++] : quad[r--];

            return ans;
          }

          // The concavity of f only depends on a's sign.
          private int f(int x, int a, int b, int c) {
            return (a * x + b) * x + c;
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_360.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] sortTransformedArray(int[] nums, int a, int b, int c) {
            int[] result = new int[nums.length];
            for (int i = 0; i < nums.length; i++) {
                result[i] = function(nums[i], a, b, c);
            }
            // 先把 result 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            Arrays.sort(result);
            return result;
        }

        private int function(int num, int a, int b, int c) {
            return a * (num * num) + b * num + c;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(360, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":360,\"name\":\"sortTransformedArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-4,-2,2,4],1,3,5],\"expected\":[3,9,15,33]},{\"inputs\":[[-4,-2,2,4],-1,3,5],\"expected\":[-23,-5,1,7]}]}";
}
