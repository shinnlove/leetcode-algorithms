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
 * LeetCode 1237 · 找出给定方程的正整数解 / Find Positive Integer Solution for a Given Equation · Medium
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1790
 * https://leetcode.cn/problems/find-positive-integer-solution-for-a-given-equation/
 * 枚举 + 二分查找、双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1237.%20Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation
 */
public class LT1237FindPositiveIntegerSolutionForAGivenEquation {
    public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
        return new Method1.Solution().findSolution(customfunction, z);
    }

    public List<List<Integer>> findSolutionV2(CustomFunction customfunction, int z) {
        return new Method2.Solution().findSolution(customfunction, z);
    }

    public List<List<Integer>> findSolutionV3(CustomFunction customfunction, int z) {
        return new Method3.Solution().findSolution(customfunction, z);
    }

    /**
     * 解法 1 · 枚举 + 二分查找
     * $f$ 对两个自变量均严格递增， $z ≤ 100$ 且解在 $1\ldots 1000$。双重线性枚举最坏 $10^6$ 次调用，可以接受但可再降。固定 $x$ 后 $f(x,·)$ 单调，可在 $y$ 上二分定位等于 $z$ 的位置。 对每个 $x$ 二分 $y$，命中则记录。单调性把内层从线性变成对数。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是 z 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
     */
    public static class Method1 {
        /*
         * // This is the custom function interface.
         * // You should not implement it, or speculate about its implementation
         * class CustomFunction {
         *     // Returns f(x, y) for any given positive integers x and y.
         *     // Note that f(x, y) is increasing with respect to both x and y.
         *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
         *     public int f(int x, int y);
         * };
         */

        public static class Solution {
            public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
                List<List<Integer>> ans = new ArrayList<>();
                for (int x = 1; x <= 1000; ++x) {
                    int l = 1, r = 1000;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        if (customfunction.f(x, mid) >= z) {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    if (customfunction.f(x, l) == z) {
                        ans.add(Arrays.asList(x, l));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 每个 $x$ 各做一次二分，调用次数仍带对数因子。从 $(1,1000)$ 出发：值偏小只能增大 $x$（再减小 $y$ 会更小），值偏大只能减小 $y$。相等则收入并同时移动两端。总调用 $O(z)$ 级，利用了双单调性。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是 z 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
     */
    public static class Method2 {
        /*
         * // This is the custom function interface.
         * // You should not implement it, or speculate about its implementation
         * class CustomFunction {
         *     // Returns f(x, y) for any given positive integers x and y.
         *     // Note that f(x, y) is increasing with respect to both x and y.
         *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
         *     public int f(int x, int y);
         * };
         */

        public static class Solution {
            public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
                List<List<Integer>> ans = new ArrayList<>();
                int x = 1, y = 1000;
                while (x <= 1000 && y > 0) {
                    int t = customfunction.f(x, y);
                    if (t < z) {
                        x++;
                    } else if (t > z) {
                        y--;
                    } else {
                        ans.add(Arrays.asList(x++, y--));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 坐标上限 M=1000。逐行二分最多 O(M log M) 次函数调用；阶梯走法 O(M) 次。除结果外辅助 O(1)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1237.%20Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation
     */
    public static class Method3 {
        public static class Solution {
          public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
            List<List<Integer>> ans = new LinkedList<>();
            int x = 1;
            int y = 1000;

            while (x <= 1000 && y >= 1) {
              int f = customfunction.f(x, y);
              if (f < z)
                ++x;
              else if (f > z)
                --y;
              else
                ans.add(Arrays.asList(x++, y--));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1237, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1237,\"name\":\"findSolution\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,5],\"expected\":[[1,4],[2,3],[3,2],[4,1]]},{\"inputs\":[2,5],\"expected\":[[1,5],[5,1]]}]}";
}
