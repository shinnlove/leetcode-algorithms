package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 1014 · 最佳观光组合 / Best Sightseeing Pair · Medium
 * 配套笔记  ../LT_1014_动态规划_最佳观光组合.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,1,5,2,6]] → 11
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #708
 * https://leetcode.cn/problems/best-sightseeing-pair/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1014.Best%20Sightseeing%20Pair/README.md
 */
public class LT1014BestSightseeingPair {
    public int maxScoreSightseeingPair(int[] values) {
        return new Method1.Solution().maxScoreSightseeingPair(values);
    }

    /**
     * 解法 1 · 枚举
     * 枚举所有 $i<j$ 计算 $values[i]+values[j]+i-j$ 为平方级。把式子拆成 $(values[i]+i)+(values[j]-j)$ 后，对固定的 $j$ 只需知道左侧 $values[i]+i$ 的最大值。 从左到右扫 $j$，用一个变量维护截至 $j-1$ 的 $values[i]+i$，即可在常数时间得到当前位置的最优配对，再把 $values[j]+j$ 纳入维护。 这样每个景点只作为右端点看一次、作为左端候选更新一次，线性即可。 我们可以从左到右枚举 $j$，同时维护 $j$ 左侧元素中 $values[i] + i$ 的最大值 $mx$，这样对于每个 $j$，最大得分为 $mx + values[j] - j$。我们取所有位置的最大得分的最大值即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 values 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1014.Best%20Sightseeing%20Pair/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxScoreSightseeingPair(int[] values) {
                // 枚举所有 i<j 计算 values[i]+values[j]+i-j 为平方级。把式子拆成 (values[i]+i)+(values[j]-j) 后，对固定的 j 只需知道左侧 values[i]+i 的最大值。 从左到右扫 j，用一个变量维护截至 j-1 的 values[i]+i，即可在常数时间得到当前位置的最优配对，再把 values[j]+j 纳入维护。 这样每个景点只作为右端点看一次、作为左端候选更新一次，线性即可。
                int ans = 0, mx = 0;
                for (int j = 0; j < values.length; ++j) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, mx + values[j] - j);
                    mx = Math.max(mx, values[j] + j);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1014, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1014,\"name\":\"maxScoreSightseeingPair\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,1,5,2,6]],\"expected\":11},{\"inputs\":[[1,2]],\"expected\":2}]}";
}
