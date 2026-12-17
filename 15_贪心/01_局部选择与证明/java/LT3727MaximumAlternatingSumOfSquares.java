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
 * 配套笔记  ../LT_3727_贪心_最大交替平方和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 12
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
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
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                long ans = 0;
                int m = n >> 1;
                for (int i = 0; i < n; ++i) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  -1 → 3 → 12。
                    ans += i < m ? -nums[i] : nums[i];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 滚动状态、计数表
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
                    // 1. freq 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    freq[a]++;
                    total += 1L * a * a;
                }
                long small = 0;
                for (int a = 0; a <= maxa && need > 0; a++) {
                    // 2. 样例 1 中，观察本行执行后 take 的变化（节选）  0 → 1。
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
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3727.java
     */
    public static class Method3 {
        public static class Solution {
        public long maxAlternatingSum(int[] nums) {
            PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> a * a - b * b);
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b * b - a * a);
            for (int num : nums) {
                // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [1] → [1,2] → [1,2,3]。
                minHeap.add(num);
                maxHeap.add(num);
            }
            long sum = 0;
            int count = nums.length;
            while (count-- > 0) {
                Integer max = maxHeap.poll();
                sum += max * max;
                if (count-- > 0) {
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
