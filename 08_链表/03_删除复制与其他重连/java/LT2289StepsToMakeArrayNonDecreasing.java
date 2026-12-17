package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.relink;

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
 * LeetCode 2289 · 使数组按非递减顺序排列 / Steps to Make Array Non-decreasing · Medium
 * 配套笔记  ../LT_2289_链表_使数组按非递减顺序排列.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,3,4,4,7,3,6,11,8,5,11]] → 3
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1663
 * https://leetcode.cn/problems/steps-to-make-array-non-decreasing/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
 */
public class LT2289StepsToMakeArrayNonDecreasing {
    public int totalSteps(int[] nums) {
        return new Method1.Solution().totalSteps(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 每一轮同时删掉所有「左边相邻且严格更大」的元素，问多少轮后数组非递减。 $n ≤ 10^5$，不能真的一轮轮模拟。一个元素被删掉的时刻，取决于它右边连续上升段被左侧更大值「吃掉」需要的步数。 从右往左维护单调栈：栈中是尚未被当前值消灭的下标。弹出时， $dp[i] = max(dp[i]+1, dp[stk.top])$，表示 $i$ 要多一轮才能轮到更远的那个。答案是 $dp$ 的最大值。
     * 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalSteps(int[] nums) {
                Deque<Integer> stk = new ArrayDeque<>();
                int ans = 0;
                int n = nums.length;
                int[] dp = new int[n];
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && nums[i] > nums[stk.peek()]) {
                        // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[i] = Math.max(dp[i] + 1, dp[stk.pop()]);
                        ans = Math.max(ans, dp[i]);
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [10] → [9,10] → [8,10] → [7,10]。
                    stk.push(i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2289_steps_to_make_array_non_decreasing/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int totalSteps(int[] nums) {
                int max = 0;
                int[] pos = new int[nums.length + 1];
                int[] steps = new int[nums.length + 1];
                int top = -1;
                for (int i = 0; i <= nums.length; i++) {
                    // 1. 样例 1 中，观察本行执行后 val 的变化（节选）  5 → 3 → 4 → 4。
                    int val = i == nums.length ? Integer.MAX_VALUE : nums[i];
                    while (top >= 0 && nums[pos[top]] <= val) {
                        if (top == 0) {
                            // 2. max 是滚动维护的历史最大值。新候选 steps[pos[top--]] 不能改进时保留原值。
                            max = Math.max(max, steps[pos[top--]]);
                        } else {
                            steps[pos[--top]] = Math.max(steps[pos[top]] + 1, steps[pos[top + 1]]);
                        }
                    }
                    pos[++top] = i;
                }
                return max;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2289, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2289,\"name\":\"totalSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,3,4,4,7,3,6,11,8,5,11]],\"expected\":3},{\"inputs\":[[4,5,7,7,13]],\"expected\":0}]}";
}
