package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 69 · x 的平方根 / Sqrt(x) · Easy
 * 配套笔记  ../LT_0069_二分查找_x_的平方根.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #75
 * https://leetcode.cn/problems/sqrtx/
 * 二分查找、In-Built Function、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0069.Sqrt%28x%29/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sqrtx.md
 */
public class LT0069Sqrtx {
    public int mySqrt(int x) {
        return new Method1.Solution().mySqrt(x);
    }

    public int mySqrtV2(int x) {
        return new Method2.Solution().mySqrt(x);
    }

    public int mySqrtV3(int x) {
        return new Method3.Solution().mySqrt(x);
    }

    /**
     * 解法 1 · 二分查找
     * 题目要求不使用内置开方运算，求出不超过 $x$ 的最大整数平方根。若从 $0$ 线性枚举直至 $i^2 > x$，则 $x$ 最大约为 $2^{31}-1$，扫描过慢，且 $i^2$ 容易溢出。 答案具有单调性：若 $mid^2 ≤ x$，则更大的候选仍可能合法，否则只能缩小上界。因此可以在 $[0, x]$ 上二分。比较时写成 $mid > x / mid$，避免乘法溢出；取上中位数并将区间收缩为「最大的可行值」，结束时左端点即为整数平方根。 我们定义二分查找的左边界 $l = 0$，右边界 $r = x$，然后在 $[l, r]$ 范围内查找平方根。 在每一步查找中，我们找出中间值 $mid = (l + r + 1) / 2$，如果 $mid > x / mid$，说明平方根在 $[l, mid - 1]$ 范围内，我们令 $r = mid - 1$；否则说明平方根在 $[mid, r]$ 范围内，我们令 $l = mid$。
     * 时间复杂度 O(log x)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0069.Sqrt%28x%29/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mySqrt(int x) {
                int l = 0, r = x;
                while (l < r) {
                    // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >>> 1;
                    if (mid > x / mid) {
                        r = mid - 1;
                    } else {
                        l = mid;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 库函数实现
     * Most programming languages provide a built-in square root function that computes the result efficiently using optimized mathematical algorithms (often Newton's method or similar). We can leverage this and simply truncate the result to get the integer floor of the square root.
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sqrtx.md
     */
    public static class Method2 {
        public static class Solution {
            public int mySqrt(int x) {
                return (int) Math.sqrt(x);
            }
        }
    }

    /**
     * 解法 3 · 递归
     * We can exploit a mathematical property: `sqrt(x) = 2 * sqrt(x / 4)`. By right-shifting `x` by 2 bits (dividing by 4), we recursively compute the square root of a smaller number. Then we left-shift the result by 1 (multiply by 2) to scale it back up. Finally, we check if incrementing by 1 still gives a valid square root.
     * 时间: O(log n) 空间: O(log n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sqrtx.md
     */
    public static class Method3 {
        public static class Solution {
            public int mySqrt(int x) {
                // 边界自测  令 x 恰好等于 2，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (x < 2) {
                    return x;
                }

                int l = mySqrt(x >> 2) << 1;
                int r = l + 1;
                return (long) r * r > x ? l : r;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(69, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":69,\"name\":\"mySqrt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":2},{\"inputs\":[8],\"expected\":2}]}";
}
