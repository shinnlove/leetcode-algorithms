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
 * 配套笔记  ../LT_1237_二分查找_找出给定方程的正整数解.md
 * 手算样例 1（参数列表 → 参考结果）  [1,5] → [[1,4],[2,3],[3,2],[4,1]]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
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
                        // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (l + r) >> 1;
                        if (customfunction.f(x, mid) >= z) {
                            // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            r = mid;
                        } else {
                            // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                            l = mid + 1;
                        }
                    }
                    if (customfunction.f(x, l) == z) {
                        // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,4]] → [[1,4],[2,3]] → [[1,4],[2,3],[3,2]] → [[1,4],[2,3],[3,2],[4,1]]。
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
                    // 1. 边界自测  令 t 恰好等于 z，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (t < z) {
                        x++;
                    } else if (t > z) {
                        y--;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,4]] → [[1,4],[2,3]] → [[1,4],[2,3],[3,2]] → [[1,4],[2,3],[3,2],[4,1]]。
                        ans.add(Arrays.asList(x++, y--));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 位运算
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
              // 边界自测  令 f 恰好等于 z，不会进入这一分支。若改变比较符号，最小反例是什么？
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
