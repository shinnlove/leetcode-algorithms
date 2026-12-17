package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 2407 · 最长递增子序列 II / Longest Increasing Subsequence II · Hard
 * 配套笔记  ../LT_2407_高级查询数据结构_最长递增子序列_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,1,4,3,4,5,8,15],3] → 5
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1544
 * https://leetcode.cn/problems/longest-increasing-subsequence-ii/
 * 线段树、动态规划 (自底向上)、动态规划 + 线段树 (Coordinate Compression)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2407.Longest%20Increasing%20Subsequence%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
 */
public class LT2407LongestIncreasingSubsequenceIi {
    public int lengthOfLIS(int[] nums, int k) {
        return new Method1.Solution().lengthOfLIS(nums, k);
    }

    public int lengthOfLISV2(int[] nums, int k) {
        return new Method2.Solution().lengthOfLIS(nums, k);
    }

    public int lengthOfLISV3(int[] nums, int k) {
        return new Method3.Solution().lengthOfLIS(nums, k);
    }

    /**
     * 解法 1 · 线段树
     * 经典 LIS 为 $O(n^2)$， $n ≤ 10^5$ 无法通过，且本题还要求相邻差不超过 $k$。以值 $v$ 结尾的最长长度等于区间 $[v-k,v-1]$ 上的最大 $f$ 再加一，需要在值域上做区间最值查询与单点更新。 值域为 $[1,10^5]$，用线段树维护 $f[v]$ 的区间最大值：对每个 $v$ 先查询再更新，即可在 $O(n log V)$ 内完成。
     * 时间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2407.Longest%20Increasing%20Subsequence%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthOfLIS(int[] nums, int k) {
                int mx = nums[0];
                for (int v : nums) {
                    // 1. mx 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    mx = Math.max(mx, v);
                }
                SegmentTree tree = new SegmentTree(mx);
                int ans = 0;
                for (int v : nums) {
                    int t = tree.query(1, v - k, v - 1) + 1;
                    // 2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    ans = Math.max(ans, t);
                    tree.modify(1, v, t);
                }
                return ans;
            }
        }

        public static class Node {
            int l;
            int r;
            int v;
        }

        public static class SegmentTree {
            private Node[] tr;

            public SegmentTree(int n) {
                tr = new Node[4 * n];
                for (int i = 0; i < tr.length; ++i) {
                    tr[i] = new Node();
                }
                build(1, 1, n);
            }

            public void build(int u, int l, int r) {
                tr[u].l = l;
                tr[u].r = r;
                if (l == r) {
                    return;
                }
                // 3. 样例 1 中，观察本行执行后 mid 的变化（节选）  8 → 4 → 2 → 1。
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
            }

            public void modify(int u, int x, int v) {
                if (tr[u].l == x && tr[u].r == x) {
                    tr[u].v = v;
                    return;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                if (x <= mid) {
                    modify(u << 1, x, v);
                } else {
                    modify(u << 1 | 1, x, v);
                }
                pushup(u);
            }

            public void pushup(int u) {
                tr[u].v = Math.max(tr[u << 1].v, tr[u << 1 | 1].v);
            }

            public int query(int u, int l, int r) {
                if (tr[u].l >= l && tr[u].r <= r) {
                    return tr[u].v;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                int v = 0;
                if (l <= mid) {
                    v = query(u << 1, l, r);
                }
                if (r > mid) {
                    // 4. v 是滚动维护的历史最大值。新候选 query(u << 1 | 1, l, r) 不能改进时保留原值。
                    v = Math.max(v, query(u << 1 | 1, l, r));
                }
                return v;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自底向上)
     * This is the optimized version of the brute-force recursion. Instead of recomputing the LIS starting at every index again and again, we build the answer bottom-up. Key idea: - Let `dp[i]` = length of the longest valid increasing subsequence ending at index `i`. - To extend a subsequence ending at `j` to `i`, three things must hold: 1. `j < i` (comes before) 2. `nums[j] < nums[i]` (strictly increasing) 3. `nums[i] - nums[j] <…
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int lengthOfLIS(int[] nums, int k) {
                int n = nums.length, res = 0;
                int[] dp = new int[n];
                Arrays.fill(dp, 1);

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < i; j++) {
                        if (nums[j] >= nums[i]) continue;
                        if (nums[i] - nums[j] <= k) {
                            // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[i] = Math.max(dp[i], 1 + dp[j]);
                        }
                    }
                    // 2. res 是滚动维护的历史最大值。新候选 dp[i] 不能改进时保留原值。
                    res = Math.max(res, dp[i]);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 + 线段树 (Coordinate Compression)
     * The `O(n^2)` `dp` checks every previous index `j` for each `i`. We can speed this up by thinking in terms of values, not indices: Let `best[x]` = the best LIS length of a valid subsequence ending with value `x` (or at some value ≤ x). For a number `num`, the previous value we can come from must be in: - `(num - k) ... (num - 1)` (strictly smaller, and difference ≤ k) So we want: - `curr = 1 + max(best[v])` for all `v ∈ [num…
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
     */
    public static class Method3 {
        public static class SegmentTree {
            private int n;
            private int[] tree;

            public SegmentTree(int N) {
                this.n = N;
                while (Integer.bitCount(n) != 1) {
                    n++;
                }
                tree = new int[2 * n];
            }

            public void update(int i, int val) {
                if (val <= tree[n + i]) return;
                tree[n + i] = val;
                for (int j = (n + i) >> 1; j >= 1; j >>= 1) {
                    tree[j] = Math.max(tree[j << 1], tree[(j << 1) + 1]);
                }
            }

            public int query(int ql, int qh) {
                int l = ql + n, r = qh + n + 1, res = 0;
                while (l < r) {
                    // 1. res 是滚动维护的历史最大值。新候选 tree[l++] 不能改进时保留原值。
                    if ((l & 1) == 1) res = Math.max(res, tree[l++]);
                    if ((r & 1) == 1) res = Math.max(res, tree[--r]);
                    l >>= 1;
                    r >>= 1;
                }
                return res;
            }
        }

        public static class Solution {
            public int lengthOfLIS(int[] nums, int k) {
                int n = nums.length;
                TreeSet<Integer> tmp = new TreeSet<>();
                tmp.add(0);
                for (int num : nums) {
                    if (num - k > 0) tmp.add(num - k);
                    if (num - 1 > 0) tmp.add(num - 1);
                    tmp.add(num);
                }

                Map<Integer, Integer> mp = new HashMap<>();
                int index = 0;
                for (int val : tmp) {
                    // 2. 样例 1 中，观察本行执行后 mp 的变化（节选）  {0:0} → {0:0,1:1} → {0:0,1:1,2:2} → {0:0,1:1,2:2,3:3}。
                    mp.put(val, index++);
                }

                SegmentTree ST = new SegmentTree(index);
                int res = 0;
                for (int num : nums) {
                    // 3. 查 mp 时，键 num - k 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int l = mp.getOrDefault(num - k, 0);
                    int r = mp.getOrDefault(num - 1, 0);
                    int curr = ST.query(l, r) + 1;
                    // 4. res 是滚动维护的历史最大值。新候选 curr 不能改进时保留原值。
                    res = Math.max(res, curr);
                    ST.update(mp.get(num), curr);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2407, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2407,\"name\":\"lengthOfLIS\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,1,4,3,4,5,8,15],3],\"expected\":5},{\"inputs\":[[7,4,5,1,8,12,4,7],5],\"expected\":4},{\"inputs\":[[1,5],1],\"expected\":1}]}";
}
