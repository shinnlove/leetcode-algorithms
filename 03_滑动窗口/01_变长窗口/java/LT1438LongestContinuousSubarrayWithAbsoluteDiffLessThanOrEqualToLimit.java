package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1438 · 绝对差不超过限制的最长连续子数组 / Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit · Medium
 * 配套笔记  ../LT_1438_滑动窗口_绝对差不超过限制的最长连续子数组.md
 * 双单调队列维护窗口最大最小值。
 * 手算样例 1（参数列表 → 参考结果）  [[8,2,4,7],4] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #496
 * https://leetcode.cn/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/
 * 有序集合 + 滑动窗口、二分查找 + 滑动窗口、滑动窗口 + 双向队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1438.Longest%20Continuous%20Subarray%20With%20Absolute%20Diff%20Less%20Than%20or%20Equal%20to%20Limit/README.md
 */
public class LT1438LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit {
    public int longestSubarray(int[] nums, int limit) {
        return new Method1.Solution().longestSubarray(nums, limit);
    }

    public int longestSubarrayV2(int[] nums, int limit) {
        return new Method2.Solution().longestSubarray(nums, limit);
    }

    public int longestSubarrayV3(int[] nums, int limit) {
        return new Method3.Solution().longestSubarray(nums, limit);
    }

    /**
     * 解法 1 · 有序集合 + 滑动窗口
     * 子数组的最大最小之差随窗口变长而不减。 $n≤ 10^5$，枚举所有区间是 $O(n^2)$。固定右端点，左端只需右移到窗口极值差不超过 $limit$。 有序集合同时给出当前窗口的最小、最大值，超限则删除左端元素。最长合法窗口即答案。 我们可以枚举每个位置作为子数组的右端点，找到其对应的最靠左的左端点，满足区间内中最大值与最小值的差值不超过 $limit$。过程中，我们用有序集合维护窗口内的最大值和最小值。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1438.Longest%20Continuous%20Subarray%20With%20Absolute%20Diff%20Less%20Than%20or%20Equal%20to%20Limit/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestSubarray(int[] nums, int limit) {
                // 子数组的最大最小之差随窗口变长而不减。 n\le 10^5，枚举所有区间是 O(n^2)。固定右端点，左端只需右移到窗口极值差不超过 limit。 有序集合同时给出当前窗口的最小、最大值，超限则删除左端元素。最长合法窗口即答案。
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                int ans = 0;
                for (int i = 0, j = 0; i < nums.length; ++i) {
                    // 1. tm 用 nums[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    tm.merge(nums[i], 1, Integer::sum);
                    for (; tm.lastKey() - tm.firstKey() > limit; ++j) {
                        if (tm.merge(nums[j], -1, Integer::sum) == 0) {
                            // 2. 样例 1 中，观察本行执行后 tm 的变化（节选）  {2:1} → {4:1,7:1}。
                            tm.remove(nums[j]);
                        }
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, i - j + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找 + 滑动窗口
     * 方法一对每个右端点动态收缩，长度本身具有单调性：若存在长为 $mid$ 的合法段，则更短的也存在。可二分长度，再用两个单调队列检查是否有窗口满足差值约束。 时间仍为 $O(n log n)$，把「求最长」改成了判定问题。 我们注意到，如果一个长度为 $k$ 的子数组满足条件，那么长度 $k' < k$ 的子数组也满足条件，这存在着单调性，因此，我们可以使用二分查找，找到最长的满足条件的子数组。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n$。对于每个 $mid = \frac{l + r + 1}{2}$，我们检查是否存在一个长度为 $mid$ 的子数组满足条件。如果存在，我们更新 $l = mid$，否则更新 $r = mid - 1$。那么问题转换为数组中是否存在一个长度为 $mid$ 的子数组满足条件，这其实是求滑动窗口中的最大值和最小值的差值不超过 $limit$。我们可以用两个单调队列分别维护窗口内的最大值和最小值。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1438.Longest%20Continuous%20Subarray%20With%20Absolute%20Diff%20Less%20Than%20or%20Equal%20to%20Limit/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] nums;
            private int limit;

            public int longestSubarray(int[] nums, int limit) {
                // 方法一对每个右端点动态收缩，长度本身具有单调性：若存在长为 mid 的合法段，则更短的也存在。可二分长度，再用两个单调队列检查是否有窗口满足差值约束。 时间仍为 O(n \log n)，把「求最长」改成了判定问题。
                this.nums = nums;
                this.limit = limit;
                int l = 1, r = nums.length;
                // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private boolean check(int k) {
                Deque<Integer> minQ = new ArrayDeque<>();
                Deque<Integer> maxQ = new ArrayDeque<>();
                for (int i = 0; i < nums.length; ++i) {
                    if (!minQ.isEmpty() && i - minQ.peekFirst() + 1 > k) {
                        minQ.pollFirst();
                    }
                    if (!maxQ.isEmpty() && i - maxQ.peekFirst() + 1 > k) {
                        maxQ.pollFirst();
                    }
                    while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[i]) {
                        minQ.pollLast();
                    }
                    while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[i]) {
                        maxQ.pollLast();
                    }
                    // 2. 样例 1 中，观察本行执行后 minQ 的变化（节选）  [0] → [1] → [1,2] → [1,2,3]。
                    minQ.offer(i);
                    maxQ.offer(i);
                    if (i >= k - 1 && nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] <= limit) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 + 双向队列
     * 方法一、二都带对数因子。窗口最大、最小本身可用两个单调双端队列在摊还 $O(1)$ 内维护，右端扩张、左端在差值超限时收缩，总体线性。 我们可以使用双向队列维护窗口内的最大值和最小值。我们维护两个双向队列，分别存储窗口内的最大值和最小值的下标。定义两个指针 $l$ 和 $r$ 分别指向窗口的左边界和右边界。 每次向右移动右边界 $r$，判断最大值队列的队尾下标对应的元素是否小于当前元素，如果小于，则将队尾元素出队，直到最大值队列的队尾元素对应的元素不小于当前元素。同理，判断最小值队列的队尾下标对应的元素是否大于当前元素，如果大于，则将队尾元素出队，直到最小值队列的队尾元素对应的元素不大于当前元素。然后，将当前元素的下标入队。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1438.Longest%20Continuous%20Subarray%20With%20Absolute%20Diff%20Less%20Than%20or%20Equal%20to%20Limit/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestSubarray(int[] nums, int limit) {
                // 方法一、二都带对数因子。窗口最大、最小本身可用两个单调双端队列在摊还 O(1) 内维护，右端扩张、左端在差值超限时收缩，总体线性。
                Deque<Integer> maxQ = new ArrayDeque<>();
                Deque<Integer> minQ = new ArrayDeque<>();
                int n = nums.length;
                int l = 0;
                for (int r = 0; r < n; ++r) {
                    // 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while (!maxQ.isEmpty() && nums[maxQ.peekLast()] < nums[r]) {
                        maxQ.pollLast();
                    }
                    while (!minQ.isEmpty() && nums[minQ.peekLast()] > nums[r]) {
                        minQ.pollLast();
                    }
                    maxQ.offerLast(r);
                    minQ.offerLast(r);
                    if (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > limit) {
                        ++l;
                        if (maxQ.peekFirst() < l) {
                            maxQ.pollFirst();
                        }
                        if (minQ.peekFirst() < l) {
                            minQ.pollFirst();
                        }
                    }
                }
                return n - l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1438, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1438,\"name\":\"longestSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,2,4,7],4],\"expected\":2},{\"inputs\":[[10,1,2,4,7,2],5],\"expected\":4},{\"inputs\":[[4,2,2,2,4,4,2,2],0],\"expected\":3}]}";
}
