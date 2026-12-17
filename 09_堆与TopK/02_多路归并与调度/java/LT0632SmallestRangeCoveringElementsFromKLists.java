package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Objects;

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
 * LeetCode 632 · 最小区间 / Smallest Range Covering Elements from K Lists · Hard
 * 配套笔记  ../LT_0632_堆与TopK_最小区间.md
 * 手算样例 1（参数列表 → 参考结果）  [[[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]] → [20,24]
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #581
 * https://leetcode.cn/problems/smallest-range-covering-elements-from-k-lists/
 * 排序 + 滑动窗口、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0632.Smallest%20Range%20Covering%20Elements%20from%20K%20Lists/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/632.%20Smallest%20Range%20Covering%20Elements%20from%20K%20Lists
 */
public class LT0632SmallestRangeCoveringElementsFromKLists {
    public int[] smallestRange(List<List<Integer>> nums) {
        return new Method1.Solution().smallestRange(nums);
    }

    public int[] smallestRangeV2(List<List<Integer>> nums) {
        return new Method2.Solution().smallestRange(nums);
    }

    /**
     * 解法 1 · 排序 + 滑动窗口
     * 要从 $k$ 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。 把所有 $(\text{值}, \text{组号})$ 排成一条有序序列后，问题变成最短窗口恰好覆盖 $k$ 个组。右端扩张、左端在组数仍为 $k$ 时收缩，用计数表维护窗口内的组。 我们将每个数字 $x$ 及其所在的组 $i$，构成数据项 $(x, i)$，存放在一个新的数组 $t$ 中，然后对 $t$ 按照数字的大小进行排序（类似于将多个有序数组合并成一个新的有序数组）。 接下来，我们遍历 $t$ 中的每个数据项，只看其中数字所在的组，用哈希表记录滑动窗口内的数字出现的组，如果组数为 $k$，说明当前窗口满足题目要求，此时算出窗口的起始和结束位置，更新答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为所有数组中数字的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0632.Smallest%20Range%20Covering%20Elements%20from%20K%20Lists/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] smallestRange(List<List<Integer>> nums) {
                // 要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。 把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组。
                int n = 0;
                for (List<Integer> v : nums) {
                    n += v.size();
                }
                int[][] t = new int[n][2];
                int k = nums.size();
                for (int i = 0, j = 0; i < k; ++i) {
                    for (int x : nums.get(i)) {
                        t[j++] = new int[] {x, i};
                    }
                }
                Arrays.sort(t, (a, b) -> a[0] - b[0]);
                int j = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                int[] ans = new int[] {-1000000, 1000000};
                for (int[] e : t) {
                    int b = e[0];
                    int v = e[1];
                    // 1. cnt 用 v 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(v, 1, Integer::sum);
                    while (cnt.size() == k) {
                        int a = t[j][0];
                        // 2. 样例 1 中，观察本行执行后 w 的变化（节选）  1 → 0 → 2 → 1。
                        int w = t[j][1];
                        int x = b - a - (ans[1] - ans[0]);
                        if (x < 0 || (x == 0 && a < ans[0])) {
                            ans[0] = a;
                            ans[1] = b;
                        }
                        if (cnt.merge(w, -1, Integer::sum) == 0) {
                            cnt.remove(w);
                        }
                        ++j;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 时间 O(n^2log k), 其中 n = ／nums／，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/632.%20Smallest%20Range%20Covering%20Elements%20from%20K%20Lists
     */
    public static class Method2 {
        public static class Solution {
          public int[] smallestRange(List<List<Integer>> nums) {
            record T(int i, int j, int num) {} // num := nums[i][j]
            Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::num));
            // 1. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;

            for (int i = 0; i < nums.size(); ++i) {
              final int num = nums.get(i).get(0);
              minHeap.offer(new T(i, 0, num));
              // 2. mn 是滚动维护的历史最小值。新候选 num 不能改进时保留原值。
              mn = Math.min(mn, num);
              mx = Math.max(mx, num);
            }

            int minRange = mn;
            int maxRange = mx;

            while (minHeap.size() == nums.size()) {
              final int i = minHeap.peek().i;
              final int j = minHeap.poll().j;
              if (j + 1 < nums.get(i).size()) {
                minHeap.offer(new T(i, j + 1, nums.get(i).get(j + 1)));
                // 3. mx 是滚动维护的历史最大值。新候选 nums.get(i).get(j + 1) 不能改进时保留原值。
                mx = Math.max(mx, nums.get(i).get(j + 1));
                mn = minHeap.peek().num;
              }
              if (mx - mn < maxRange - minRange) {
                minRange = mn;
                maxRange = mx;
              }
            }

            return new int[] {minRange, maxRange};
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(632, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":632,\"name\":\"smallestRange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]],\"expected\":[20,24]},{\"inputs\":[[[1,2,3],[1,2,3],[1,2,3]]],\"expected\":[1,1]}]}";
}
