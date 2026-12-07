package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 396 · 旋转函数 / Rotate Function · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #621
 * https://leetcode.cn/problems/rotate-function/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
 */
public class LT0396RotateFunction {
    public int maxRotateFunction(int[] nums) {
        return new Method1.Solution().maxRotateFunction(nums);
    }

    /**
     * 解法 1 · 由上次旋转值推下一次
     * $F(k)=\sum i· nums[(i+k)\bmod n]$，求最大 $F$。每次旋转后重算为 $O(n^2)$。相邻 $F$ 有线性关系。 $F(k+1)=F(k)+\sum nums-n· nums[n-1-k]$。先算 $F(0)$，再滚 $n-1$ 次取最大。
     * 先统计初始函数与总和，再枚举 n 次旋转。时间 O(n)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxRotateFunction(int[] nums) {
                long f = 0;
                long s = 0;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    f += 1L * i * nums[i];
                    s += nums[i];
                }
                long ans = f;
                for (int i = 1; i < n; ++i) {
                    f = f + s - 1L * n * nums[n - i];
                    ans = Math.max(ans, f);
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return a` 给出了这一版最终取值的位置。
     * 先统计初始函数与总和，再枚举 n 次旋转。时间 O(n)，辅助 O(1)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_396.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * F(k) = 0 * Bk[0] + 1 * Bk[1] + ... + (n-1) * Bk[n-1]
         */
        public int maxRotateFunction(int[] A) {
            if (A == null || A.length == 0) {
                return 0;
            }
            int[] F = new int[A.length];
            int[] B = A;
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < A.length; i++) {
                F[i] = compute(B);
                max = Math.max(max, F[i]);
                B = rotate(B);
            }
            return max;
        }

        private int compute(int[] b) {
            int sum = 0;
            for (int i = 0; i < b.length; i++) {
                sum += i * b[i];
            }
            return sum;
        }

        private int[] rotate(int[] a) {
            int first = a[0];
            for (int i = 1; i < a.length; i++) {
                a[i - 1] = a[i];
            }
            a[a.length - 1] = first;
            return a;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(396, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":396,\"name\":\"maxRotateFunction\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,6]],\"expected\":26},{\"inputs\":[[100]],\"expected\":0}]}";
}
