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
 * LeetCode 1703 · 得到连续 K 个 1 的最少相邻交换次数 / Minimum Adjacent Swaps for K Consecutive Ones · Hard
 * 配套笔记  ../LT_1703_滑动窗口_得到连续_K_个_1_的最少相邻交换次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,0,1,0,1],2] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1261
 * https://leetcode.cn/problems/minimum-adjacent-swaps-for-k-consecutive-ones/
 * 前缀和 + 中位数枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
 */
public class LT1703MinimumAdjacentSwapsForKConsecutiveOnes {
    public int minMoves(int[] nums, int k) {
        return new Method1.Solution().minMoves(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 中位数枚举
     * 相邻交换把 $k$ 个 $1$ 聚到连续区间，等价于把这些 $1$ 的下标搬到长度为 $k$ 的目标区间。若对每个窗口枚举目标位置，复杂度过高， $n≤ 10^5$ 需要线性或近似线性做法。 一次相邻交换只改变下标差 $1$，因此总交换次数等于各 $1$ 下标到目标位置的距离之和。该和在目标取这 $k$ 个下标的中位数时最小。 将 $1$ 的下标记入 $arr$ 并做前缀和。枚举窗口中位数 $arr[i]$，用前缀和在 $O(1)$ 内算出左右两侧收到中位数邻域的代价，取最小值。
     * 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 nums 的长度以及数组 nums 中 1 的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves(int[] nums, int k) {
                List<Integer> arr = new ArrayList<>();
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] != 0) {
                        // 1. 样例 1 中，观察本行执行后 arr 的变化（节选）  [0] → [0,3] → [0,3,5]。
                        arr.add(i);
                    }
                }
                int m = arr.size();
                long[] s = new long[m + 1];
                for (int i = 0; i < m; ++i) {
                    s[i + 1] = s[i] + arr.get(i);
                }
                long ans = 1L << 60;
                int x = (k + 1) / 2;
                int y = k - x;
                for (int i = x - 1; i < m - y; ++i) {
                    int j = arr.get(i);
                    long ls = s[i + 1] - s[i + 1 - x];
                    long rs = s[i + 1 + y] - s[i + 1];
                    long a = (j + j - x + 1L) * x / 2 - ls;
                    long b = rs - (j + 1L + j + y) * y / 2;
                    // 2. ans 是滚动维护的历史最小值。新候选 a + b 不能改进时保留原值。
                    ans = Math.min(ans, a + b);
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 二分定位、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1703_minimum_adjacent_swaps_for_k_consecutive_ones/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minMoves(int[] nums, int k) {
                int len = nums.length;
                int cnt = 0;
                long min = Long.MAX_VALUE;
                for (int num : nums) {
                    if (num == 1) {
                        // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 3。
                        cnt++;
                    }
                }
                int[] arr = new int[cnt];
                int idx = 0;
                long[] sum = new long[cnt + 1];
                for (int i = 0; i < len; i++) {
                    if (nums[i] == 1) {
                        arr[idx++] = i;
                        sum[idx] = sum[idx - 1] + i;
                    }
                }
                for (int i = 0; i + k - 1 < cnt; i++) {
                    // 2. min 是滚动维护的历史最小值。新候选 getSum(arr, i, i + k - 1, sum) 不能改进时保留原值。
                    min = Math.min(min, getSum(arr, i, i + k - 1, sum));
                }
                return (int) min;
            }

            private long getSum(int[] arr, int l, int h, long[] sum) {
                int mid = l + (h - l) / 2;
                int k = h - l + 1;
                int radius = mid - l;
                long res = sum[h + 1] - sum[mid + 1] - (sum[mid] - sum[l]) - (long) (1 + radius) * radius;
                if (k % 2 == 0) {
                    res = res - arr[mid] - (radius + 1);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1703, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1703,\"name\":\"minMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,0,1,0,1],2],\"expected\":1},{\"inputs\":[[1,0,0,0,0,0,1,1],3],\"expected\":5},{\"inputs\":[[1,1,0,1],2],\"expected\":0}]}";
}
