package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3572 · 选择不同 X 值三元组使 Y 值之和最大 / Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values · Medium
 * 配套笔记  ../LT_3572_数组与哈希_选择不同_X_值三元组使_Y_值之和最大.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,3,2],[5,3,4,6,2]] → 14
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1607
 * https://leetcode.cn/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/
 * 排序 + 贪心 + 哈希表、哈希表 + Min-堆、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3572.Maximize%20Y%E2%80%91Sum%20by%20Picking%20a%20Triplet%20of%20Distinct%20X%E2%80%91Values/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/a/README.md
 */
public class LT3572MaximizeYsumByPickingATripletOfDistinctXvalues {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        return new Method1.Solution().maxSumDistinctTriplet(x, y);
    }

    public int maxSumDistinctTripletV2(int[] x, int[] y) {
        return new Method2.Solution().maxSumDistinctTriplet(x, y);
    }

    public int maxSumDistinctTripletV3(int[] x, int[] y) {
        return new Method3.Solution().maxSumDistinctTriplet(x, y);
    }

    /**
     * 解法 1 · 排序 + 贪心 + 哈希表
     * 三个下标的 $x$ 必须互异，目标和是对应 $y$ 之和，应选各 $x$ 下最大的 $y$。按 $y$ 降序扫描，用集合记下用过的 $x$，取前三个不同 $x$ 的 $y$ 相加。 不足三个不同 $x$ 则返回 $-1$。排序加一次扫描即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 x 和 y 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3572.Maximize%20Y%E2%80%91Sum%20by%20Picking%20a%20Triplet%20of%20Distinct%20X%E2%80%91Values/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSumDistinctTriplet(int[] x, int[] y) {
                int n = x.length;
                int[][] arr = new int[n][0];
                for (int i = 0; i < n; i++) {
                    arr[i] = new int[] {x[i], y[i]};
                }
                Arrays.sort(arr, (a, b) -> b[1] - a[1]);
                int ans = 0;
                Set<Integer> vis = new HashSet<>();
                for (int i = 0; i < n; ++i) {
                    int a = arr[i][0], b = arr[i][1];
                    if (vis.add(a)) {
                        // 本轮对 ans 的贡献是 b。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += b;
                        if (vis.size() == 3) {
                            return ans;
                        }
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + Min-堆
     * Instead of sorting all values to find the top `3`, we can use a min-heap of size `3`. As we iterate through the distinct y-values, we maintain only the three largest seen so far. This avoids the overhead of sorting the entire collection. Whenever the heap exceeds size `3`, we remove the smallest element. After processing all values, the heap contains exactly the three largest y-values (if at least `3` exist).
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxSumDistinctTriplet(int[] x, int[] y) {
                Map<Integer,Integer> mp = new HashMap<>();
                for (int i = 0; i < x.length; i++) {
                    // 1. 查 mp 时，键 x[i] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    mp.put(x[i], Math.max(mp.getOrDefault(x[i], 0), y[i]));
                }
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                for (int val : mp.values()) {
                    // 2. 样例 1 中，观察本行执行后 pq 的变化（节选）  [5] → [3,5] → [3,5,6]。
                    pq.offer(val);
                    if (pq.size() > 3) {
                        pq.poll();
                    }
                }

                if (pq.size() < 3) {
                    return -1;
                }
                int sum = 0;
                while (!pq.isEmpty()) {
                    // 3. 本轮对 sum 的贡献是 pq.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += pq.poll();
                }
                return sum;
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 对于相同的 $x[i]$，在这些 $x[i]$ 对应的 $y[i]$ 中，至多选一个。 看示例 1： - $x[0]=x[2]=1$，对应的 $y[0]=5$ 和 $y[2]=4$，这两个数至多选一个。 - $x[1]=x[4]=2$，对应的 $y[1]=3$ 和 $y[4]=2$，这两个数至多选一个。 - $x[3]=3$，对应的 $y[3]=6$，至多选一个。 也就是说，把相同 $x[i]$ 对应的 $y[i]$ 放到同一组，每组至多选一个数。 贪心地，每组选最大的。所有最大值取前 $3$ 大。
     * 时间复杂度：O(nlog n) 或 O(n)，其中 n 是 x 的长度。用快速选择，或者堆维护前三大可以做到 O(n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxSumDistinctTriplet(int[] x, int[] y) {
                Map<Integer, Integer> mx = new HashMap<>();
                for (int i = 0; i < x.length; i++) {
                    // 样例 1 中，观察本行执行后 mx 的变化（节选）  {1:5} → {1:5,2:3} → {1:5,2:3} → {1:5,2:3,3:6}。
                    mx.merge(x[i], y[i], Math::max);
                }
                if (mx.size() < 3) {
                    return -1;
                }
                List<Integer> a = new ArrayList<>(mx.values());
                a.sort((p, q) -> q - p);
                return a.get(0) + a.get(1) + a.get(2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3572, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3572,\"name\":\"maxSumDistinctTriplet\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,3,2],[5,3,4,6,2]],\"expected\":14},{\"inputs\":[[1,2,1,2],[4,5,6,7]],\"expected\":-1}]}";
}
