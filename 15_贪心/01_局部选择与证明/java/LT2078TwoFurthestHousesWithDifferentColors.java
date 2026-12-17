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
 * LeetCode 2078 · 两栋颜色不同且距离最远的房子 / Two Furthest Houses With Different Colors · Easy
 * 配套笔记  ../LT_2078_贪心_两栋颜色不同且距离最远的房子.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,6,1,1,1]] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #904
 * https://leetcode.cn/problems/two-furthest-houses-with-different-colors/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2078.Two%20Furthest%20Houses%20With%20Different%20Colors/README.md
 */
public class LT2078TwoFurthestHousesWithDifferentColors {
    public int maxDistance(int[] colors) {
        return new Method1.Solution().maxDistance(colors);
    }

    /**
     * 解法 1 · 贪心
     * $n ≤ 100$，枚举所有异色对可行，但最优解必有一端在数组端点：若两端同色，则与该色不同的最左、最右房子分别与另一端组成候选。 先比较 $colors[0]$ 与 $colors[-1]$；相同则向内找到第一个异色下标，取较大跨度。 我们可以发现，如果第一栋房子和最后一栋房子颜色不同，那么它们之间的距离就是最大的距离，即 $n - 1$。 如果第一栋房子和最后一栋房子颜色相同，那么我们可以从左向右找到第一栋颜色不同的房子，记为 $i$，从右向左找到第一栋颜色不同的房子，记为 $j$，那么最大的距离就是 $max(n - i - 1, j)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是房子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2078.Two%20Furthest%20Houses%20With%20Different%20Colors/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDistance(int[] colors) {
                int n = colors.length;
                if (colors[0] != colors[n - 1]) {
                    return n - 1;
                }
                int i = 1, j = n - 2;
                while (colors[i] == colors[0]) {
                    ++i;
                }
                while (colors[j] == colors[0]) {
                    --j;
                }
                return Math.max(n - i - 1, j);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2078, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2078,\"name\":\"maxDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,6,1,1,1]],\"expected\":3},{\"inputs\":[[1,8,3,8,3]],\"expected\":4},{\"inputs\":[[0,1]],\"expected\":1}]}";
}
