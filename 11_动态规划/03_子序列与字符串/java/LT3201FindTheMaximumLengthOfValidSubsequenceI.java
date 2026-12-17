package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 3201 · 找出有效子序列的最大长度 I / Find the Maximum Length of Valid Subsequence I · Medium
 * 配套笔记  ../LT_3201_动态规划_找出有效子序列的最大长度_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 4
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #766
 * https://leetcode.cn/problems/find-the-maximum-length-of-valid-subsequence-i/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3201.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20I/README.md
 */
public class LT3201FindTheMaximumLengthOfValidSubsequenceI {
    public int maximumLength(int[] nums) {
        return new Method1.Solution().maximumLength(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[x][y] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 子序列的合法条件只约束相邻两项之和对 $k$ 取模相等。本题 $k=2$，而 $n≤ 2× 10^5$，若枚举子序列或对每个位置再扫一遍前驱，则无法在时限内完成。 由 $(a+b)\equiv(b+c)\pmod 2$ 可得 $a\equiv c\pmod 2$，即奇数位残量相同、偶数位残量相同。合法序列的形态因此被最后两项的残量对 $(x,y)$ 完全刻画。为此维护 $f[x][y]$：以残量 $x$ 结尾、倒数第二项残量为 $y$ 的最长长度。扫到 $x$ 时枚举目标和 $j$，由 $y=(j-x)\bmod 2$ 从 $f[y][x]$ 转移，一次线性扫描即可。 我们令 $k = 2$。 根据题目描述，我们可以得知，对于子序列 $a_1, a_2, a_3, …, a_x$，如果满足 $(a_1 + a_2) \bmod k = (a_2 + a_3) \bmod k$。那么 $a_1 \bmod k = a_3 \bmod k$。
     * 时间复杂度 O(nk)，空间复杂度 O(k^2)。其中 n 为数组 nums 的长度，而 k=2。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3201.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumLength(int[] nums) {
                // 子序列的合法条件只约束相邻两项之和对 k 取模相等。本题 k=2，而 n\le 2\times 10^5，若枚举子序列或对每个位置再扫一遍前驱，则无法在时限内完成。 由 (a+b)\equiv(b+c)\pmod 2 可得 a\equiv c\pmod 2，即奇数位残量相同、偶数位残量相同。合法序列的形态因此被最后两项的残量对 (x,y) 完全刻画。为此维护 f[x][y]：以残量 x 结尾、倒数第二项残量为 y 的最长长度。扫到 x 时枚举目标和 j，由 y=(j-x)\bmod 2 从 f[y][x] 转移，一次线性扫描即可。
                int k = 2;
                int[][] f = new int[k][k];
                int ans = 0;
                for (int x : nums) {
                    x %= k;
                    for (int j = 0; j < k; ++j) {
                        int y = (j - x + k) % k;
                        f[x][y] = f[y][x] + 1;
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, f[x][y]);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3201, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3201,\"name\":\"maximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":4},{\"inputs\":[[1,2,1,1,2,1,2]],\"expected\":6},{\"inputs\":[[1,3]],\"expected\":2}]}";
}
