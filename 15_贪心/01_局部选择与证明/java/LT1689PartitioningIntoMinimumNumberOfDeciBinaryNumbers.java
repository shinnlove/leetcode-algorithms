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
 * LeetCode 1689 · 十-二进制数的最少数目 / Partitioning Into Minimum Number Of Deci-Binary Numbers · Medium
 * 配套笔记  ../LT_1689_贪心_十-二进制数的最少数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["32"] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1773
 * https://leetcode.cn/problems/partitioning-into-minimum-number-of-deci-binary-numbers/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
 */
public class LT1689PartitioningIntoMinimumNumberOfDeciBinaryNumbers {
    public int minPartitions(String n) {
        return new Method1.Solution().minPartitions(n);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 十进制二进制数每位只能是 $0$ 或 $1$，把它们相加得到 $n$ 时，某一位为 $d$ 至少需要 $d$ 个数在该位为 $1$。因此答案就是 $n$ 各位数字的最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minPartitions(String n) {
                int ans = 0;
                for (int i = 0; i < n.length(); ++i) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, n.charAt(i) - '0');
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1689, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1689,\"name\":\"minPartitions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"32\"],\"expected\":3},{\"inputs\":[\"82734\"],\"expected\":8},{\"inputs\":[\"27346209830709182346\"],\"expected\":9}]}";
}
