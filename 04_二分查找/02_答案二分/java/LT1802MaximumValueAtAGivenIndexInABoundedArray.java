package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 1802 · 有界数组中指定下标处的最大值 / Maximum Value at a Given Index in a Bounded Array · Medium
 * 配套笔记  ../LT_1802_二分查找_有界数组中指定下标处的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [4,2,6] → 2
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1140
 * https://leetcode.cn/problems/maximum-value-at-a-given-index-in-a-bounded-array/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
 */
public class LT1802MaximumValueAtAGivenIndexInABoundedArray {
    public int maxValue(int n, int index, int maxSum) {
        return new Method1.Solution().maxValue(n, index, maxSum);
    }

    /**
     * 解法 1 · 二分查找
     * 在相邻差至多为 $1$、总和不超过 $maxSum$ 的约束下，要使 $nums[index]$ 尽可能大。若从大到小枚举该位置的取值再构造全数组，单次校验已是 $O(n)$，而取值上界为 $maxSum$，无法承受。 一旦确定 $nums[index]=x$，为使总和最小，两侧应尽量按 $x-1,x-2,\ldots$ 递减，触到 $1$ 后保持为 $1$。该最小和随 $x$ 单调递增，因此可对 $x$ 二分，并用闭式求和判断是否不超过 $maxSum$。函数 $sum(x,cnt)$ 按 $x$ 是否够填满 $cnt$ 个位置分两种情形计算。
     * 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M=maxSum。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxValue(int n, int index, int maxSum) {
                int left = 1, right = maxSum;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right + 1) >>> 1;
                    if (sum(mid - 1, index) + sum(mid, n - index) <= maxSum) {
                        left = mid;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 right 的变化（节选）  3 → 2。
                        right = mid - 1;
                    }
                }
                return left;
            }

            private long sum(long x, int cnt) {
                return x >= cnt ? (x + x - cnt + 1) * cnt / 2 : (x + 1) * x / 2 + cnt - x;
            }
        }
    }


    /**
     * 解法 2 · 双指针
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1801_1900/s1802_maximum_value_at_a_given_index_in_a_bounded_array/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private boolean isPossible(int n, int index, int maxSum, int value) {
                int leftValue = Math.max(value - index, 0);
                // 1. 样例 1 中，观察本行执行后 rightValue 的变化（节选）  0 → 1。
                int rightValue = Math.max(value - ((n - 1) - index), 0);
                long sumBefore = (long) (value + leftValue) * (value - leftValue + 1) / 2;
                long sumAfter = (long) (value + rightValue) * (value - rightValue + 1) / 2;
                return sumBefore + sumAfter - value <= maxSum;
            }

            public int maxValue(int n, int index, int maxSum) {
                int left = 0;
                int right = maxSum - n;
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int middle = (left + right + 1) / 2;
                    if (isPossible(n, index, maxSum - n, middle)) {
                        left = middle;
                    } else {
                        right = middle - 1;
                    }
                }
                return left + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1802, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1802,\"name\":\"maxValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,2,6],\"expected\":2},{\"inputs\":[6,1,10],\"expected\":3}]}";
}
