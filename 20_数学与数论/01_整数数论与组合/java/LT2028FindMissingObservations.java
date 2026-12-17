package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 2028 · 找出缺失的观测数据 / Find Missing Observations · Medium
 * 配套笔记  ../LT_2028_数学与数论_找出缺失的观测数据.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,4,3],4,2] → [6,6]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1466
 * https://leetcode.cn/problems/find-missing-observations/
 * 构造
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2028.Find%20Missing%20Observations/README.md
 */
public class LT2028FindMissingObservations {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        return new Method1.Solution().missingRolls(rolls, mean, n);
    }

    /**
     * 解法 1 · 构造
     * 缺失 $n$ 个骰子，每个在 $[1,6]$，且全体平均为 $mean$。总和被唯一确定，故只需判断缺失和 $s$ 是否落在 $[n,6n]$。 $n,m ≤ 10^5$，构造而非搜索。 可行时把 $s$ 尽量均分：先人人 $s//n$，再给前 $s \bmod n$ 个各加一，均不超过 $6$。
     * 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别为缺失的数字个数和已知的数字个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2028.Find%20Missing%20Observations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] missingRolls(int[] rolls, int mean, int n) {
                int m = rolls.length;
                int s = (n + m) * mean;
                for (int v : rolls) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  21 → 19 → 15 → 12。
                    s -= v;
                }
                if (s > n * 6 || s < n) {
                    return new int[0];
                }
                int[] ans = new int[n];
                Arrays.fill(ans, s / n);
                for (int i = 0; i < s % n; ++i) {
                    ++ans[i];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2028, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2028,\"name\":\"missingRolls\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,4,3],4,2],\"expected\":[6,6]},{\"inputs\":[[1,5,6],3,4],\"expected\":[2,3,2,2]},{\"inputs\":[[1,2,3,4],6,4],\"expected\":[]},{\"inputs\":[[1],3,1],\"expected\":[5]}]}";
}
