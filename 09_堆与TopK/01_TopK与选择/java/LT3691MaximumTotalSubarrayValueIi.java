package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 3691 · 最大子数组总值 II / Maximum Total Subarray Value II · Hard
 * 配套笔记  ../LT_3691_堆与TopK_最大子数组总值_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2],2] → 4
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1745
 * https://leetcode.cn/problems/maximum-total-subarray-value-ii/
 * ST 表 + 优先队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3691.Maximum%20Total%20Subarray%20Value%20II/README.md
 */
public class LT3691MaximumTotalSubarrayValueIi {
    public long maxTotalValue(int[] nums, int k) {
        return new Method1.Solution().maxTotalValue(nums, k);
    }

    /**
     * 解法 1 · ST 表 + 优先队列
     * 与 I 不同，这里选出的 $k$ 个子数组必须互不相同，不能反复取同一段。固定左端 $l$ 后，值随右端增大而单调不减。 于是有 $n$ 条单调序列，要求它们之中前 $k$ 大之和。每条序列的最大项是 $[l,n-1]$，放入最大堆；弹出后若还能缩短右端，则把次大项入堆。 任意区间最值用 ST 表 $O(1)$ 查询。一共弹出 $k$ 次，每次 $O(log n)$。
     * 时间复杂度 O(n log n + k log n)，空间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3691.Maximum%20Total%20Subarray%20Value%20II/README.md
     */
    public static class Method1 {
        public static class SparseTableRMQ {
            int n;
            int maxLog;
            int[][] fMax;
            int[][] fMin;
            int[] lg;

            public SparseTableRMQ(int[] data) {
                this.n = data.length;
                this.maxLog = 32 - Integer.numberOfLeadingZeros(n) + 1;
                this.fMax = new int[n][maxLog];
                this.fMin = new int[n][maxLog];
                this.lg = new int[n + 1];

                for (int i = 2; i <= n; i++) {
                    this.lg[i] = this.lg[i >> 1] + 1;
                }

                for (int i = 0; i < n; i++) {
                    this.fMax[i][0] = data[i];
                    this.fMin[i][0] = data[i];
                }

                for (int j = 1; j < maxLog; j++) {
                    for (int i = 0; i <= n - (1 << j); i++) {
                        this.fMax[i][j]
                            = Math.max(this.fMax[i][j - 1], this.fMax[i + (1 << (j - 1))][j - 1]);
                        this.fMin[i][j]
                            = Math.min(this.fMin[i][j - 1], this.fMin[i + (1 << (j - 1))][j - 1]);
                    }
                }
            }

            public int queryMax(int l, int r) {
                int k = lg[r - l + 1];
                return Math.max(fMax[l][k], fMax[r - (1 << k) + 1][k]);
            }

            public int queryMin(int l, int r) {
                int k = lg[r - l + 1];
                return Math.min(fMin[l][k], fMin[r - (1 << k) + 1][k]);
            }
        }

        public static class Solution {
            public long maxTotalValue(int[] nums, int k) {
                int n = nums.length;
                SparseTableRMQ st = new SparseTableRMQ(nums);
                PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0]));

                for (int l = 0; l < n; l++) {
                    // 1. 样例 1 中，观察本行执行后 val 的变化（节选）  2 → 1 → 0。
                    long val = st.queryMax(l, n - 1) - st.queryMin(l, n - 1);
                    pq.offer(new long[] {val, l, n - 1});
                }

                long ans = 0;
                for (int i = 0; i < k; i++) {
                    long[] curr = pq.poll();
                    long val = curr[0];
                    int l = (int) curr[1];
                    int r = (int) curr[2];
                    // 2. 本轮对 ans 的贡献是 val。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += val;
                    if (r > l) {
                        long nextVal = st.queryMax(l, r - 1) - st.queryMin(l, r - 1);
                        pq.offer(new long[] {nextVal, l, r - 1});
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3691, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3691,\"name\":\"maxTotalValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2],2],\"expected\":4},{\"inputs\":[[4,2,5,1],3],\"expected\":12}]}";
}
