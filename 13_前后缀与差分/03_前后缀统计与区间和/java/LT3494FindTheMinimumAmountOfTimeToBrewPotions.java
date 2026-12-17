package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 3494 · 酿造药水需要的最少总时间 / Find the Minimum Amount of Time to Brew Potions · Medium
 * 配套笔记  ../LT_3494_前后缀与差分_酿造药水需要的最少总时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,2,4],[5,1,4,2]] → 110
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #828
 * https://leetcode.cn/problems/find-the-minimum-amount-of-time-to-brew-potions/
 * 递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
 */
public class LT3494FindTheMinimumAmountOfTimeToBrewPotions {
    public long minTime(int[] skill, int[] mana) {
        return new Method1.Solution().minTime(skill, mana);
    }

    /**
     * 解法 1 · 递推
     * 巫师流水线酿药水，药水必须连续传下去，下一名立刻开工。 $n,m≤ 5000$，状态是「上一瓶各巫师的完成时刻」。 当前瓶的开始时刻不能早于本人做完上一瓶，也不能早于上一名刚做完本瓶。正向扫一遍得到本瓶总完成时间。 由于中间不能等待，各巫师的完成时刻可由最后一名倒推： $f[i]=f[i+1]-skill[i+1]· x$。处理完所有瓶后 $f[n-1]$ 即答案。 我们定义 $f[i]$ 表示巫师 $i$ 完成上一瓶药水的时间。 对于当前的药水 $x$，我们需要计算每个巫师完成该药水的时间。定义 $tot$ 表示当前药水完成的时间，初始时 $tot = 0$。 对于每个巫师 $i$，他开始处理当前药水的时间为 $max(tot, f[i])$，处理该药水需要的时间为 $skill[i] × mana[x]$，因此他完成该药水的时间为 $max(tot, f[i]) + skill[i] × mana[x]$。我们更新 $tot$ 为该值。
     * 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别为巫师和药水的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minTime(int[] skill, int[] mana) {
                // 巫师流水线酿药水，药水必须连续传下去，下一名立刻开工。 n,m\le 5000，状态是「上一瓶各巫师的完成时刻」。 当前瓶的开始时刻不能早于本人做完上一瓶，也不能早于上一名刚做完本瓶。正向扫一遍得到本瓶总完成时间。 由于中间不能等待，各巫师的完成时刻可由最后一名倒推： f[i]=f[i+1]-skill[i+1]\cdot x。处理完所有瓶后 f[n-1] 即答案。
                int n = skill.length;
                long[] f = new long[n];
                for (int x : mana) {
                    long tot = 0;
                    for (int i = 0; i < n; ++i) {
                        // 样例 1 中，观察本行执行后 tot 的变化（节选）  5 → 30 → 40 → 60。
                        tot = Math.max(tot, f[i]) + skill[i] * x;
                    }
                    f[n - 1] = tot;
                    for (int i = n - 2; i >= 0; --i) {
                        f[i] = f[i + 1] - skill[i + 1] * x;
                    }
                }
                return f[n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3494, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3494,\"name\":\"minTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,2,4],[5,1,4,2]],\"expected\":110},{\"inputs\":[[1,1,1],[1,1,1]],\"expected\":5},{\"inputs\":[[1,2,3,4],[1,2]],\"expected\":21}]}";
}
