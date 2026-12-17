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
 * LeetCode 2600 · K 件物品的最大和 / K Items With the Maximum Sum · Easy
 * 配套笔记  ../LT_2600_贪心_K_件物品的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [3,2,0,2] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1572
 * https://leetcode.cn/problems/k-items-with-the-maximum-sum/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2600.K%20Items%20With%20the%20Maximum%20Sum/README.md
 */
public class LT2600KItemsWithTheMaximumSum {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        return new Method1.Solution().kItemsWithMaximumSum(numOnes, numZeros, numNegOnes, k);
    }

    /**
     * 解法 1 · 贪心
     * 三种标记的取值固定，若枚举取了几件 $1$、几件 $0$、几件 $-1$，组合数随 $k$ 线性增长。题目要求恰好取 $k$ 件且和最大，而 $k$ 与各计数均不超过 $50$，穷举可行，但并无必要。 和由 $1$、 $0$、 $-1$ 线性叠加，多取一件 $1$ 严格优于多取一件 $0$，多取一件 $0$ 又优于多取一件 $-1$。因此最优策略唯一：先取尽 $1$，不足再取 $0$，仍不足才取 $-1$。 比较 $k$ 与 $numOnes$、 $numZeros$ 即可在常数时间内落到上述三段之一，无需真正构造选取方案。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2600.K%20Items%20With%20the%20Maximum%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
                // 边界自测  令 numOnes 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (numOnes >= k) {
                    return k;
                }
                if (numZeros >= k - numOnes) {
                    return numOnes;
                }
                return numOnes - (k - numOnes - numZeros);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2600, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2600,\"name\":\"kItemsWithMaximumSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,2,0,2],\"expected\":2},{\"inputs\":[3,2,0,4],\"expected\":3}]}";
}
