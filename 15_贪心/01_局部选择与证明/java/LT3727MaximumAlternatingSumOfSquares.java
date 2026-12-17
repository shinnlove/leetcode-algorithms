package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 3727 · 最大交替平方和 / Maximum Alternating Sum of Squares · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #989
 * https://leetcode.cn/problems/maximum-alternating-sum-of-squares/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3727.Maximum%20Alternating%20Sum%20of%20Squares/README.md
 */
public class LT3727MaximumAlternatingSumOfSquares {
    public long maxAlternatingSum(int[] nums) {
        return new Method1.Solution().maxAlternatingSum(nums);
    }

    /**
     * 解法 1 · 排序
     * 交替得分只依赖平方值的奇偶下标，符号与原数正负无关。平方大的应放在正号位置、小的放在负号位置；按平方排序后，后一半之和减去前一半之和即为最优。 我们可以将数组中的元素按其平方值进行排序，然后将平方值较大的元素放在偶数下标位置，平方值较小的元素放在奇数下标位置。 最终的交替得分即为平方值较大的元素之和减去平方值较小的元素之和，即数组 $nums$ 排序后的后半部分元素平方和减去前半部分元素平方和。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3727.Maximum%20Alternating%20Sum%20of%20Squares/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums) {
                // 交替得分只依赖平方值的奇偶下标，符号与原数正负无关。平方大的应放在正号位置、小的放在负号位置；按平方排序后，后一半之和减去前一半之和即为最优。
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    nums[i] *= nums[i];
                }
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                long ans = 0;
                int m = n >> 1;
                for (int i = 0; i < n; ++i) {
                    ans += i < m ? -nums[i] : nums[i];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 滚动状态、计数表
     * 完整实现位于本题的 Java 文件。返回处 `return total - 2 * small` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3727_maximum_alternating_sum_of_squares/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums) {
                int n = nums.length;
                int need = n / 2;
                int maxa = 40000;
                int[] freq = new int[maxa + 1];
                long total = 0;
                for (int x : nums) {
                    int a = Math.abs(x);
                    freq[a]++;
                    total += 1L * a * a;
                }
                long small = 0;
                for (int a = 0; a <= maxa && need > 0; a++) {
                    int take = Math.min(freq[a], need);
                    if (take > 0) {
                        small += 1L * a * a * take;
                        need -= take;
                    }
                }
                return total - 2 * small;
            }
        }
    }

    /**
     * 解法 3 · 优先队列、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3727.java
     */
    public static class Method3 {
        public static class Solution {
        public long maxAlternatingSum(int[] nums) {
            PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> a * a - b * b);
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b * b - a * a);
            for (int num : nums) {
                minHeap.add(num);
                maxHeap.add(num);
            }
            long sum = 0;
            int count = nums.length;
            while (count-- > 0) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                Integer max = maxHeap.poll();
                sum += max * max;
                if (count-- > 0) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    Integer min = minHeap.poll();
                    sum -= min * min;
                }
            }
            return sum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3727, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3727,\"name\":\"maxAlternatingSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":12},{\"inputs\":[[1,-1,2,-2,3,-3]],\"expected\":16}]}";
}
