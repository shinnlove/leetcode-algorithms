package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 457 · 环形数组是否存在循环 / Circular Array Loop · Medium
 * 配套笔记  ../LT_0457_双指针_环形数组是否存在循环.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,-1,1,2,2]] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1184
 * https://leetcode.cn/problems/circular-array-loop/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
 */
public class LT0457CircularArrayLoop {
    public boolean circularArrayLoop(int[] nums) {
        return new Method1.Solution().circularArrayLoop(nums);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 在环形数组上按步长跳，求是否存在长度大于 $1$ 的同向环。记录整条路径集合需要额外空间，且 $n$ 不大但要排除自环与变向。 对每个起点快慢指针同向追逐：符号乘积为正保证同向。相遇后若下一步不是自身则找到环。沿途走过的位置置 $0$，之后不再作为起点。 置 $0$ 相当于染色，避免在无环链上反复出发；自环用 $slow\ne next(slow)$ 排除。
     * 快慢指针沿同向边判环。标记已结算路径总 O(n)，辅助 O(1)；若不作消除标记，不同起点重走可达 O(n²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[] nums;

            public boolean circularArrayLoop(int[] nums) {
                n = nums.length;
                this.nums = nums;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] == 0) {
                        continue;
                    }
                    int slow = i, fast = next(i);
                    while (nums[slow] * nums[fast] > 0 && nums[slow] * nums[next(fast)] > 0) {
                        if (slow == fast) {
                            if (slow != next(slow)) {
                                return true;
                            }
                            break;
                        }
                        // 样例 1 中，观察本行执行后 slow 的变化（节选）  2 → 3。
                        slow = next(slow);
                        fast = next(next(fast));
                    }
                    int j = i;
                    while (nums[j] * nums[next(j)] > 0) {
                        nums[j] = 0;
                        j = next(j);
                    }
                }
                return false;
            }

            private int next(int i) {
                return (i + nums[i] % n + n) % n;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0457_circular_array_loop/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean circularArrayLoop(int[] arr) {
                int n = arr.length;
                Map<Integer, Integer> map = new HashMap<>();
                // arr[i]%n==0 (cycle)
                for (int start = 0; start < n; start++) {
                    if (map.containsKey(start)) {
                        // check if already visited
                        continue;
                    }
                    int curr = start;
                    // Check if the current index is valid
                    while (isValidCycle(start, curr, arr)) {
                        // marking current index visited and set value as start of loop
                        map.put(curr, start);
                        // steps to jump;
                        // 样例 1 中，观察本行执行后 jump 的变化（节选）  2 → 1 → 2。
                        int jump = arr[curr] % n;
                        // Jumping x steps backwards is same as jumping (n-x) steps forward
                        // going to next index;
                        curr = (curr + jump + n) % n;
                        if (map.containsKey(curr)) {
                            // value already processed
                            if (map.get(curr) == start) {
                                // If equal to start then we have found a loop
                                return true;
                            }
                            // Else we can break since this has already been visited hence we will get the
                            // same result as before
                            break;
                        }
                    }
                }
                return false;
            }

            private boolean isValidCycle(int start, int curr, int[] arr) {
                return (arr[start] <= 0 || arr[curr] >= 0)
                        && (arr[start] >= 0 || arr[curr] <= 0)
                        && (arr[curr] % arr.length != 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(457, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":457,\"name\":\"circularArrayLoop\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,-1,1,2,2]],\"expected\":true},{\"inputs\":[[-1,-2,-3,-4,-5,6]],\"expected\":false},{\"inputs\":[[1,-1,5,1,4]],\"expected\":true}]}";
}
