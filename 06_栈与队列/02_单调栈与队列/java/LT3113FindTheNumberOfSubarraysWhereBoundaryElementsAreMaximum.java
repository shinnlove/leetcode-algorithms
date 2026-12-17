package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 3113 · 边界元素是最大值的子数组数目 / Find the Number of Subarrays Where Boundary Elements Are Maximum · Hard
 * 配套笔记  ../LT_3113_栈与队列_边界元素是最大值的子数组数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,3,2]] → 6
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1968
 * https://leetcode.cn/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3113.Find%20the%20Number%20of%20Subarrays%20Where%20Boundary%20Elements%20Are%20Maximum/README.md
 */
public class LT3113FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum {
    public long numberOfSubarrays(int[] nums) {
        return new Method1.Solution().numberOfSubarrays(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 合法子数组要求两端相等且为区间最大值。枚举两端再检查中间最大值，时间为 $O(n^2)$，在 $n$ 较大时偏慢。 以当前值 $x$ 为两端时，中间不能出现更大的数。从左扫描时，上一个更大元素会隔断所有以 $x$ 为右端的更长段。 维护单调递减栈，栈中记录值及其连续可延伸次数。弹出所有小于 $x$ 的段后，若栈顶等于 $x$ 则次数加一，否则新开一段。每次把栈顶次数加入答案，即统计了全部以 $x$ 为右边界的合法子数组。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3113.Find%20the%20Number%20of%20Subarrays%20Where%20Boundary%20Elements%20Are%20Maximum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long numberOfSubarrays(int[] nums) {
                Deque<int[]> stk = new ArrayDeque<>();
                long ans = 0;
                for (int x : nums) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && stk.peek()[0] < x) {
                        stk.pop();
                    }
                    if (stk.isEmpty() || stk.peek()[0] > x) {
                        stk.push(new int[] {x, 1});
                    } else {
                        stk.peek()[1]++;
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 5。
                    ans += stk.peek()[1];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3113, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3113,\"name\":\"numberOfSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,3,2]],\"expected\":6},{\"inputs\":[[3,3,3]],\"expected\":6},{\"inputs\":[[1]],\"expected\":1}]}";
}
