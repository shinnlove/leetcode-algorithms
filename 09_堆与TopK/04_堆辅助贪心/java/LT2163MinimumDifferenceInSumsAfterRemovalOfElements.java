package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;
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
 * LeetCode 2163 · 删除元素后和的最小差值 / Minimum Difference in Sums After Removal of Elements · Hard
 * 配套笔记  ../LT_2163_堆与TopK_删除元素后和的最小差值.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,2]] → -1
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #706
 * https://leetcode.cn/problems/minimum-difference-in-sums-after-removal-of-elements/
 * 优先队列（大小根堆）+ 前后缀和 + 枚举分割点
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2163.Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements/README.md
 */
public class LT2163MinimumDifferenceInSumsAfterRemovalOfElements {
    public long minimumDifference(int[] nums) {
        return new Method1.Solution().minimumDifference(nums);
    }

    /**
     * 解法 1 · 优先队列（大小根堆）+ 前后缀和 + 枚举分割点
     * 删去 $n$ 个元素后，前 $n$ 个之和与后 $n$ 个之和的差要最小。等价于选一个分割点，左边保留最小的 $n$ 个，右边保留最大的 $n$ 个。枚举保留集合为组合数，不可行。 用大根堆维护前缀中最小 $n$ 元的和 $pre[i]$，用小根堆维护后缀中最大 $n$ 元的和 $suf[i]$。分割点 $i\in[n,2n]$ 处差为 $pre[i]-suf[i+1]$。 两边各扫一遍堆，再枚举分割点取最小差。 题目实际上等价于在 $nums$ 中找到一个分割点，将数组分成左右两部分，在前一部分中选取最小的 $n$ 个元素，在后一部分中选取最大的 $n$ 个元素，使得两部分和的差值最小。 我们可以用一个大根堆维护前缀中最小的 $n$ 个元素，用一个小根堆维护后缀中最大的 $n$ 个元素。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2163.Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minimumDifference(int[] nums) {
                // 删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行。 用大根堆维护前缀中最小 n 元的和 pre[i]，用小根堆维护后缀中最大 n 元的和 suf[i]。分割点 i\in[n,2n] 处差为 pre[i]-suf[i+1]。 两边各扫一遍堆，再枚举分割点取最小差。
                int m = nums.length;
                int n = m / 3;
                long s = 0;
                long[] pre = new long[m + 1];
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                for (int i = 1; i <= n * 2; ++i) {
                    int x = nums[i - 1];
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    pq.offer(x);
                    if (pq.size() > n) {
                        s -= pq.poll();
                    }
                    pre[i] = s;
                }
                s = 0;
                long[] suf = new long[m + 1];
                pq = new PriorityQueue<>();
                for (int i = m; i > n; --i) {
                    int x = nums[i - 1];
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  2 → 3。
                    s += x;
                    pq.offer(x);
                    if (pq.size() > n) {
                        s -= pq.poll();
                    }
                    suf[i] = s;
                }
                long ans = 1L << 60;
                for (int i = n; i <= n * 2; ++i) {
                    // 3. ans 是滚动维护的历史最小值。新候选 pre[i] - suf[i + 1] 不能改进时保留原值。
                    ans = Math.min(ans, pre[i] - suf[i + 1]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2163.%20Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements
     */
    public static class Method2 {
        public static class Solution {
          public long minimumDifference(int[] nums) {
            final int n = nums.length / 3;
            long ans = Long.MAX_VALUE;
            long leftSum = 0;
            long rightSum = 0;
            // The left part should be as small as possible.
            Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
            // The right part should be as big as possible.
            Queue<Integer> minHeap = new PriorityQueue<>();
            // minLeftSum[i] := the minimum of the sum of n nums in nums[0..i)
            long[] minLeftSum = new long[nums.length];

            for (int i = 0; i < 2 * n; ++i) {
              // 1. 样例 1 中，观察本行执行后 maxHeap 的变化（节选）  [3] → [3,1]。
              maxHeap.offer(nums[i]);
              leftSum += nums[i];
              if (maxHeap.size() == n + 1)
                leftSum -= maxHeap.poll();
              if (maxHeap.size() == n)
                minLeftSum[i] = leftSum;
            }

            for (int i = nums.length - 1; i >= n; --i) {
              minHeap.offer(nums[i]);
              rightSum += nums[i];
              if (minHeap.size() == n + 1)
                rightSum -= minHeap.poll();
              if (minHeap.size() == n)
                // 2. ans 是滚动维护的历史最小值。新候选 minLeftSum[i - 1] - rightSum 不能改进时保留原值。
                ans = Math.min(ans, minLeftSum[i - 1] - rightSum);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 与首解相比，省去位集合。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2163_minimum_difference_in_sums_after_removal_of_elements/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long minimumDifference(int[] nums) {
                int n = nums.length / 3;
                PriorityQueue<Integer> minHeap = new PriorityQueue<>();
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
                long[] leftMemo = new long[nums.length];
                long[] rightMemo = new long[nums.length];
                long current = 0L;
                for (int i = 0; i <= 2 * n - 1; i++) {
                    // 1. 样例 1 中，观察本行执行后 current 的变化（节选）  3 → 4。
                    current += nums[i];
                    maxHeap.add(nums[i]);
                    if (maxHeap.size() > n) {
                        int removed = maxHeap.poll();
                        current -= removed;
                        leftMemo[i] = current;
                    }
                    if (maxHeap.size() == n) {
                        leftMemo[i] = current;
                    }
                }
                current = 0;
                for (int i = nums.length - 1; i >= n; i--) {
                    current += nums[i];
                    minHeap.add(nums[i]);
                    if (minHeap.size() > n) {
                        int removed = minHeap.poll();
                        current -= removed;
                    }
                    if (minHeap.size() == n) {
                        rightMemo[i] = current;
                    }
                }
                long min = Long.MAX_VALUE;
                for (int i = n - 1; i <= 2 * n - 1; i++) {
                    // 2. min 是滚动维护的历史最小值。新候选 leftMemo[i] - rightMemo[i + 1] 不能改进时保留原值。
                    min = Math.min(min, leftMemo[i] - rightMemo[i + 1]);
                }
                return min;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2163, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2163,\"name\":\"minimumDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2]],\"expected\":-1},{\"inputs\":[[7,9,5,8,1,3]],\"expected\":1}]}";
}
