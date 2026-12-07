package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3000 · 对角线最长的矩形的面积 / Maximum Area of Longest Diagonal Rectangle · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1248
 * https://leetcode.cn/problems/maximum-area-of-longest-diagonal-rectangle/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3000.Maximum%20Area%20of%20Longest%20Diagonal%20Rectangle/README.md
 */
public class LT3000MaximumAreaOfLongestDiagonalRectangle {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        return new Method1.Solution().areaOfMaxDiagonal(dimensions);
    }

    /**
     * 解法 1 · 数学
     * 矩形数量不超过 $100$，枚举所有矩形并比较对角线与面积均可在线性时间内完成。直接对对角线开方再比较，会引入浮点误差。 对角线长短只取决于 $l^2+w^2$，面积则是 $l × w$。若某矩形的平方和更大，则它独占最长对角线；若平方和相同，则应在这些矩形中取面积最大者。 为此只需一遍扫描，维护当前最大平方和 $mx$ 以及对应面积 $ans$。平方和更新时改写面积，相等时对面积取最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是矩形的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3000.Maximum%20Area%20of%20Longest%20Diagonal%20Rectangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int areaOfMaxDiagonal(int[][] dimensions) {
                int ans = 0, mx = 0;
                for (var d : dimensions) {
                    int l = d[0], w = d[1];
                    int t = l * l + w * w;
                    if (mx < t) {
                        mx = t;
                        ans = l * w;
                    } else if (mx == t) {
                        ans = Math.max(ans, l * w);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3000, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3000,\"name\":\"areaOfMaxDiagonal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[9,3],[8,6]]],\"expected\":48},{\"inputs\":[[[3,4],[4,3]]],\"expected\":12}]}";
}
