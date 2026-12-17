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
 * LeetCode 2333 · 最小差值平方和 / Minimum Sum of Squared Difference · Medium
 * 配套笔记  ../LT_2333_二分查找_最小差值平方和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,10,20,19],0,0] → 579
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #602
 * https://leetcode.cn/problems/minimum-sum-of-squared-difference/
 * 贪心 + 计数、贪心 + Max-堆 (Amortized)、贪心 + Max-堆 (Grouped by Count)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
 */
public class LT2333MinimumSumOfSquaredDifference {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        return new Method1.Solution().minSumSquareDiff(nums1, nums2, k1, k2);
    }

    public long minSumSquareDiffV2(int[] nums1, int[] nums2, int k1, int k2) {
        return new Method2.Solution().minSumSquareDiff(nums1, nums2, k1, k2);
    }

    public long minSumSquareDiffV3(int[] nums1, int[] nums2, int k1, int k2) {
        return new Method3.Solution().minSumSquareDiff(nums1, nums2, k1, k2);
    }

    /**
     * 解法 1 · 贪心 + 计数
     * 对任一位置做一次 $\pm 1$，无论改的是 $nums1$ 还是 $nums2$，都只是把该位置的绝对差值减一，因此 $k_1$ 与 $k_2$ 可以合成总预算 $k$。 $n ≤ 10^5$，预算最高到 $2 × 10^9$，按次模拟或用堆维护当前最大值都会超时。 平方严格凸，同一次操作减在更大的差值上，平方和下降更多，所以应当总是削当前最大的差值。差值本身不超过 $10^5$，相等的差值可以整层下移。 统计每个差值的出现次数后从大到小扫描：预算够覆盖整层，就把这一层全部并入下一层；否则用完剩余预算并停止。所有差值之和不超过 $k$ 时，答案为 $0$。 我们令 $k = k_1 + k_2$，并计算每个位置的差值 $d_i = |nums1_i - nums2_i|$。若这些差值之和不超过 $k$，则可以把它们全部降为 $0$，答案为 $0$。 否则用数组 $cnt$ 记录每个差值出现的次数，记最大差值为 $m$。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组长度， M 是差值的最大值，本题中 M ≤ 10^5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
                // 对任一位置做一次 \pm 1，无论改的是 nums1 还是 nums2，都只是把该位置的绝对差值减一，因此 k_1 与 k_2 可以合成总预算 k。 n \le 10^5，预算最高到 2 \times 10^9，按次模拟或用堆维护当前最大值都会超时。 平方严格凸，同一次操作减在更大的差值上，平方和下降更多，所以应当总是削当前最大的差值。差值本身不超过 10^5，相等的差值可以整层下移。 统计每个差值的出现次数后从大到小扫描：预算够覆盖整层，就把这一层全部并入下一层；否则用完剩余预算并停止。所有差值之和不超过 k 时，答案为 0。
                int k = k1 + k2;
                long s = 0;
                int mx = 0;
                int[] cnt = new int[100001];
                for (int i = 0; i < nums1.length; ++i) {
                    int v = Math.abs(nums1[i] - nums2[i]);
                    ++cnt[v];
                    // 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                    mx = Math.max(mx, v);
                }
                if (s <= k) {
                    return 0;
                }
                for (int v = mx; v > 0 && k > 0; --v) {
                    if (cnt[v] == 0) {
                        continue;
                    }
                    int take = Math.min(cnt[v], k);
                    k -= take;
                    cnt[v] -= take;
                    cnt[v - 1] += take;
                }
                long ans = 0;
                for (int v = 0; v <= mx; ++v) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 1 → 1。
                    ans += (long) v * v * cnt[v];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 贪心 + Max-堆 (Amortized)
     * 时间: O(n log V log n) (amortized) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
     */
    public static class Method2 {
        public static class Solution {
            public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
                int n = nums1.length;
                long K = (long) k1 + k2;
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
                long total = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 8 → 17 → 15。
                    int d = Math.abs(nums1[i] - nums2[i]);
                    maxHeap.add(d);
                    // 2. 本轮对 total 的贡献是 d。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += d;
                }
                if (K > total) return 0;

                while (K > 0) {
                    int curr = maxHeap.poll();
                    long cycleGap = Math.max(K / n, 1);
                    maxHeap.add((int) (curr - cycleGap));
                    K -= cycleGap;
                }

                long res = 0;
                for (int d : maxHeap) res += (long) d * d;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 贪心 + Max-堆 (Grouped by Count)
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
     */
    public static class Method3 {
        public static class Solution {
            public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
                int n = nums1.length;
                int[] diffs = new int[n];
                long sumSq = 0;
                for (int i = 0; i < n; i++) {
                    diffs[i] = Math.abs(nums1[i] - nums2[i]);
                    // 1. 样例 1 中，观察本行执行后 sumSq 的变化（节选）  1 → 65 → 354 → 579。
                    sumSq += (long) diffs[i] * diffs[i];
                }

                long k = (long) k1 + k2;
                if (sumSq <= k) return 0;

                Map<Integer, Integer> count = new HashMap<>();
                // 2. count 用 d 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                for (int d : diffs) count.merge(d, 1, Integer::sum);

                PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                for (Map.Entry<Integer, Integer> e : count.entrySet()) {
                    maxHeap.add(new int[]{e.getKey(), e.getValue()});
                }

                while (k > 0 && !maxHeap.isEmpty()) {
                    int[] top = maxHeap.poll();
                    int val = top[0], cnt = top[1];
                    int nxt = maxHeap.isEmpty() ? 0 : maxHeap.peek()[0];

                    long reducible = (long) cnt * (val - nxt);
                    if (k >= reducible) {
                        k -= reducible;
                        if (!maxHeap.isEmpty() && maxHeap.peek()[0] == nxt) {
                            int[] nxtGroup = maxHeap.poll();
                            maxHeap.add(new int[]{nxt, nxtGroup[1] + cnt});
                        } else if (nxt > 0) {
                            maxHeap.add(new int[]{nxt, cnt});
                        }
                    } else {
                        long q = k / cnt, r = k % cnt;
                        int newVal = (int) (val - q);
                        if (r > 0) maxHeap.add(new int[]{newVal - 1, (int) r});
                        if (cnt - r > 0) maxHeap.add(new int[]{newVal, (int) (cnt - r)});
                        k = 0;
                    }
                }

                long res = 0;
                for (int[] group : maxHeap) res += (long) group[0] * group[0] * group[1];
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2333, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2333,\"name\":\"minSumSquareDiff\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],[2,10,20,19],0,0],\"expected\":579},{\"inputs\":[[1,4,10,12],[5,8,6,9],1,1],\"expected\":43}]}";
}
