package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
import java.util.PriorityQueue;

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
 * LeetCode 3781 · 二进制交换后的最大分数 / Maximum Score After Binary Swaps · Medium
 * 配套笔记  ../LT_3781_堆与TopK_二进制交换后的最大分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,5,2,3],"01010"] → 7
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1726
 * https://leetcode.cn/problems/maximum-score-after-binary-swaps/
 * 优先队列（大根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
 */
public class LT3781MaximumScoreAfterBinarySwaps {
    public long maximumScore(int[] nums, String s) {
        return new Method1.Solution().maximumScore(nums, s);
    }

    /**
     * 解法 1 · 优先队列（大根堆）
     * `1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumScore(int[] nums, String s) {
                long ans = 0;
                PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
                for (int i = 0; i < nums.length; i++) {
                    int x = nums[i];
                    char c = s.charAt(i);
                    // 1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,1] → [5,1] → [5,1,2]。
                    pq.offer(x);
                    if (c == '1') {
                        // 2. 本轮对 ans 的贡献是 pq.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += pq.poll();
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3781_maximum_score_after_binary_swaps/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maximumScore(int[] nums, String s) {
                long sum = 0;
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
                for (int i = 0; i < nums.length; i++) {
                    if (s.charAt(i) == '1') {
                        if (pq.isEmpty() || pq.peek() <= nums[i]) {
                            // 1. 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                            sum += nums[i];
                        } else {
                            // 2. 本轮对 sum 的贡献是 pq.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                            sum += pq.poll();
                            pq.add(nums[i]);
                        }
                    } else {
                        // 3. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [5,1] → [3,1,2]。
                        pq.add(nums[i]);
                    }
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3781, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3781,\"name\":\"maximumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,5,2,3],\"01010\"],\"expected\":7},{\"inputs\":[[4,7,2,9],\"0000\"],\"expected\":0}]}";
}
