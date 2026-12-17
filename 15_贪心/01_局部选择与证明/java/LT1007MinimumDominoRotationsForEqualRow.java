package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1007 · 行相等的最少多米诺旋转 / Minimum Domino Rotations For Equal Row · Medium
 * 配套笔记  ../LT_1007_贪心_行相等的最少多米诺旋转.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,2,4,2,2],[5,2,6,2,3,2]] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #806
 * https://leetcode.cn/problems/minimum-domino-rotations-for-equal-row/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1007.Minimum%20Domino%20Rotations%20For%20Equal%20Row/README.md
 */
public class LT1007MinimumDominoRotationsForEqualRow {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        return new Method1.Solution().minDominoRotations(tops, bottoms);
    }

    /**
     * 解法 1 · 贪心
     * 点数只有 $1$ 到 $6$，对每个候选值检查能否通过旋转铺满一行即可，长度为 $2× 10^4$ 时线性扫描足够。六个候选里多数会因某一列上下都不是该值而失败。 若存在一种统一的点数，它必须出现在第一列的 $tops[0]$ 或 $bottoms[0]$ 上，否则该列无法变成这个值。 因此只需对这两个候选计算 $f(x)$：任一列都不含 $x$ 则不可能；否则旋转次数为 $n$ 减去该值在上或下出现次数的较大者，取两次结果的较小值。 根据题目描述，我们知道，要使得 $tops$ 中所有值或者 $bottoms$ 中所有值都相同，那么这个值必须是 $tops[0]$ 或者 $bottoms[0]$ 中的一个。 因此，我们设计一个函数 $f(x)$，表示将所有的值都变成 $x$ 的最小旋转次数，那么答案就是 $min\{f(tops[0]), f(bottoms[0])\}$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1007.Minimum%20Domino%20Rotations%20For%20Equal%20Row/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[] tops;
            private int[] bottoms;

            public int minDominoRotations(int[] tops, int[] bottoms) {
                // 点数只有 1 到 6，对每个候选值检查能否通过旋转铺满一行即可，长度为 2\times 10^4 时线性扫描足够。六个候选里多数会因某一列上下都不是该值而失败。 若存在一种统一的点数，它必须出现在第一列的 tops[0] 或 bottoms[0] 上，否则该列无法变成这个值。 因此只需对这两个候选计算 f(x)：任一列都不含 x 则不可能；否则旋转次数为 n 减去该值在上或下出现次数的较大者，取两次结果的较小值。
                n = tops.length;
                this.tops = tops;
                this.bottoms = bottoms;
                int ans = Math.min(f(tops[0]), f(bottoms[0]));
                return ans > n ? -1 : ans;
            }

            private int f(int x) {
                int cnt1 = 0, cnt2 = 0;
                for (int i = 0; i < n; ++i) {
                    if (tops[i] != x && bottoms[i] != x) {
                        return n + 1;
                    }
                    // 样例 1 中，观察本行执行后 cnt1 的变化（节选）  1 → 1 → 2 → 2。
                    cnt1 += tops[i] == x ? 1 : 0;
                    cnt2 += bottoms[i] == x ? 1 : 0;
                }
                return n - Math.max(cnt1, cnt2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1007, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1007,\"name\":\"minDominoRotations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,2,4,2,2],[5,2,6,2,3,2]],\"expected\":2},{\"inputs\":[[3,5,1,2,3],[3,6,3,3,4]],\"expected\":-1}]}";
}
