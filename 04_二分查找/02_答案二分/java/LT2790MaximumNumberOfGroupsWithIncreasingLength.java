package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.Arrays;
import java.util.List;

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
 * LeetCode 2790 · 长度递增组的最大数目 / Maximum Number of Groups With Increasing Length · Hard
 * 配套笔记  ../LT_2790_二分查找_长度递增组的最大数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,5]] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1769
 * https://leetcode.cn/problems/maximum-number-of-groups-with-increasing-length/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
 */
public class LT2790MaximumNumberOfGroupsWithIncreasingLength {
    public int maxIncreasingGroups(List<Integer> usageLimits) {
        return new Method1.Solution().maxIncreasingGroups(usageLimits);
    }

    /**
     * 解法 1 · 贪心
     * 第 $k$ 组需要 $k$ 个两两不同的数，且每个数 $i$ 至多用 $usageLimits[i]$ 次，求最多组数。直接枚举组数再分配额度需要匹配。 限额升序后从左消耗：累计剩余额度一旦够开第 $k+1$ 组就开一组并扣掉 $k+1$，余量滚入下一个限额。贪心保证先用掉较小配额，组数尽量多。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxIncreasingGroups(List<Integer> usageLimits) {
                Collections.sort(usageLimits);
                int k = 0;
                long s = 0;
                for (int x : usageLimits) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    if (s > k) {
                        ++k;
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  0 → 0 → 2。
                        s -= k;
                    }
                }
                return k;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2701_2800/s2790_maximum_number_of_groups_with_increasing_length/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxIncreasingGroups(List<Integer> usageLimits) {
                int n = usageLimits.size();
                long total = 0;
                long k = 0;
                int[] count = new int[n + 1];
                Arrays.fill(count, 0);
                for (int a : usageLimits) {
                    // 1. 样例 1 中，观察本行执行后 localA 的变化（节选）  1 → 2 → 3。
                    int localA = (int) Math.min(a, (double) n);
                    count[localA]++;
                }
                for (int i = 0; i <= n; i++) {
                    for (int j = 0; j < count[i]; j++) {
                        // 2. 本轮对 total 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                        total += i;
                        if (total >= (k + 1) * (k + 2) / 2) {
                            k++;
                        }
                    }
                }
                return (int) k;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2790, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2790,\"name\":\"maxIncreasingGroups\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,5]],\"expected\":3},{\"inputs\":[[2,1,2]],\"expected\":2},{\"inputs\":[[1,1]],\"expected\":1}]}";
}
