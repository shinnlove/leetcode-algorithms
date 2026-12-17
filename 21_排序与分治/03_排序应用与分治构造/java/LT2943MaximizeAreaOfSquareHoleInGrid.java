package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 2943 · 最大化网格图中正方形空洞的面积 / Maximize Area of Square Hole in Grid · Medium
 * 配套笔记  ../LT_2943_排序与分治_最大化网格图中正方形空洞的面积.md
 * 手算样例 1（参数列表 → 参考结果）  [2,1,[2,3],[2]] → 4
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1058
 * https://leetcode.cn/problems/maximize-area-of-square-hole-in-grid/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
 */
public class LT2943MaximizeAreaOfSquareHoleInGrid {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        return new Method1.Solution().maximizeSquareHoleArea(n, m, hBars, vBars);
    }

    /**
     * 解法 1 · 排序
     * 正方形空洞的边长受「连续可拆横栏」与「连续可拆纵栏」共同限制，边长为两者最长连续段长度加一后的较小值。 $n,m$ 本身可达 $10^9$，不能按网格模拟；可拆栏数 $≤ 100$。 对 $hBars$、 $vBars$ 分别排序，扫描相邻差为 $1$ 的最长段，再加 $1$ 得到可形成的空隙格数。取二者最小后平方。 题目实际上要我们找出数组中最长的连续递增子序列的长度，然后再加上 $1$。 我们定义一个函数 $f(nums)$，表示数组 $nums$ 中最长的连续递增子序列的长度。 对于数组 $nums$，我们先对其进行排序，然后遍历数组，如果当前元素 $nums[i]$ 等于前一个元素 $nums[i - 1]$ 加 $1$，则说明当前元素可以加入到连续递增子序列中，否则，说明当前元素不能加入到连续递增子序列中，我们需要重新开始计算连续递增子序列的长度。最后，我们返回连续递增子序列的长度加 $1$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 hBars 或 vBars 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
                // 正方形空洞的边长受「连续可拆横栏」与「连续可拆纵栏」共同限制，边长为两者最长连续段长度加一后的较小值。 n,m 本身可达 10^9，不能按网格模拟；可拆栏数 \le 100。 对 hBars、 vBars 分别排序，扫描相邻差为 1 的最长段，再加 1 得到可形成的空隙格数。取二者最小后平方。
                int x = Math.min(f(hBars), f(vBars));
                return x * x;
            }

            private int f(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int ans = 1, cnt = 1;
                for (int i = 1; i < nums.length; ++i) {
                    if (nums[i] == nums[i - 1] + 1) {
                        // 2. ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                        ans = Math.max(ans, ++cnt);
                    } else {
                        cnt = 1;
                    }
                }
                return ans + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2943, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2943,\"name\":\"maximizeSquareHoleArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,1,[2,3],[2]],\"expected\":4},{\"inputs\":[1,1,[2],[2]],\"expected\":4},{\"inputs\":[2,3,[2,3],[2,4]],\"expected\":4}]}";
}
