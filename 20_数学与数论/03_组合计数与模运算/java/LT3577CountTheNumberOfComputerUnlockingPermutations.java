package com.shinnlove.springall.algorithm.leetcode.math_20.combinatorics;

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
 * LeetCode 3577 · 统计计算机解锁顺序排列数 / Count the Number of Computer Unlocking Permutations · Medium
 * 配套笔记  ../LT_3577_数学与数论_统计计算机解锁顺序排列数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 2
 * 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
 * 20_数学与数论 / 03_组合计数与模运算 · 全局 #1258
 * https://leetcode.cn/problems/count-the-number-of-computer-unlocking-permutations/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3577.Count%20the%20Number%20of%20Computer%20Unlocking%20Permutations/README.md
 */
public class LT3577CountTheNumberOfComputerUnlockingPermutations {
    public int countPermutations(int[] complexity) {
        return new Method1.Solution().countPermutations(complexity);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 编号 $0$ 已解锁，其它机器只能被复杂度严格更小且已解锁的机器打开。若存在 $i>0$ 使 $complexity[i] ≤ complexity[0]$，则该机永远无法解锁。 否则 $0$ 能打开其余所有机器，解锁顺序是 $\{1,\ldots,n-1\}$ 的任意排列，共 $(n-1)!$ 种。一边扫描一边累乘即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 complexity 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3577.Count%20the%20Number%20of%20Computer%20Unlocking%20Permutations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPermutations(int[] complexity) {
                final int mod = (int) 1e9 + 7;
                long ans = 1;
                for (int i = 1; i < complexity.length; ++i) {
                    if (complexity[i] <= complexity[0]) {
                        return 0;
                    }
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                    ans = ans * i % mod;
                }
                return (int) ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3577, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3577,\"name\":\"countPermutations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":2},{\"inputs\":[[3,3,3,4,4,4]],\"expected\":0}]}";
}
