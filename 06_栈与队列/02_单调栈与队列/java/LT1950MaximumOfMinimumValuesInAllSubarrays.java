package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 1950 · 所有子数组最小值中的最大值 / Maximum of Minimum Values in All Subarrays · Medium
 * 配套笔记  ../LT_1950_栈与队列_所有子数组最小值中的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,4]] → [4,2,1,0]
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1718
 * https://leetcode.cn/problems/maximum-of-minimum-values-in-all-subarrays/
 * 单调栈、滑动窗口 (Monotonic Deque)、并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
 */
public class LT1950MaximumOfMinimumValuesInAllSubarrays {
    public int[] findMaximums(int[] nums) {
        return new Method1.Solution().findMaximums(nums);
    }

    public int[] findMaximumsV2(int[] nums) {
        return new Method2.Solution().findMaximums(nums);
    }

    public int[] findMaximumsV3(int[] nums) {
        return new Method3.Solution().findMaximums(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 对每个长度 $k$ 求所有窗口最小值的最大值。滑动窗口最值再取 $max$ 为 $O(n)$ 每个 $k$，总 $O(n^2)$。 以 $nums[i]$ 为最小值的最长区间由其左右严格更小的位置决定，该区间长度 $m$ 意味着 $nums[i]$ 可充当所有 $≤ m$ 的答案候选。 单调栈求左右边界，写入 $ans[m-1]$，再从大到小用 $ans[i+1]$ 更新 $ans[i]$，因为更长窗口的最优值也可用于更短窗口。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findMaximums(int[] nums) {
                int n = nums.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0] → [2,1,0] → [3,2,1,0]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    int m = right[i] - left[i] - 1;
                    ans[m - 1] = Math.max(ans[m - 1], nums[i]);
                }
                for (int i = n - 2; i >= 0; --i) {
                    ans[i] = Math.max(ans[i], ans[i + 1]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口 (Monotonic Deque)
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findMaximums(int[] nums) {
                int n = nums.length;
                int[] res = new int[n];
                for (int k = 1; k <= n; k++) {
                    Deque<Integer> q = new ArrayDeque<>();
                    for (int r = 0; r < n; r++) {
                        while (!q.isEmpty() && nums[q.peekLast()] >= nums[r]) {
                            q.pollLast();
                        }
                        q.addLast(r);
                        if (q.peekFirst() <= r - k) {
                            q.pollFirst();
                        }
                        if (r >= k - 1) {
                            res[k - 1] = Math.max(res[k - 1], nums[q.peekFirst()]);
                        }
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 并查集
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
     */
    public static class Method3 {
        public static class DSU {
            int[] parent;
            int[] size;

            public DSU(int n) {
                parent = new int[n];
                size = new int[n];
                for (int i = 0; i < n; i++) {
                    parent[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int node) {
                // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  3 → 2 → 3 → 2。
                int cur = node;
                while (cur != parent[cur]) {
                    parent[cur] = parent[parent[cur]];
                    cur = parent[cur];
                }
                return cur;
            }

            public boolean union(int u, int v) {
                int pu = find(u);
                int pv = find(v);
                if (pu == pv) {
                    return false;
                }
                if (size[pv] > size[pu]) {
                    int temp = pu;
                    pu = pv;
                    pv = temp;
                }
                parent[pv] = pu;
                size[pu] += size[pv];
                return true;
            }

            public int getSize(int node) {
                return size[find(node)];
            }
        }

        public static class Solution {
            public int[] findMaximums(int[] nums) {
                int n = nums.length;
                Integer[] order = new Integer[n];
                for (int i = 0; i < n; i++) {
                    order[i] = i;
                }
                Arrays.sort(order, (a, b) -> Integer.compare(nums[b], nums[a]));

                DSU dsu = new DSU(n);
                boolean[] active = new boolean[n];
                int[] res = new int[n];
                int filled = 0;
                for (int i : order) {
                    active[i] = true;
                    if (i > 0 && active[i - 1]) {
                        dsu.union(i, i - 1);
                    }
                    if (i < n - 1 && active[i + 1]) {
                        dsu.union(i, i + 1);
                    }
                    int size = dsu.getSize(i);
                    // 2. 边界自测  令 filled 恰好等于 size，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (filled < size) {
                        res[filled] = nums[i];
                        filled++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1950, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1950,\"name\":\"findMaximums\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,4]],\"expected\":[4,2,1,0]},{\"inputs\":[[10,20,50,10]],\"expected\":[50,20,10,10]}]}";
}
