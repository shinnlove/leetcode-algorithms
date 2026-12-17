package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 3721 · 最长平衡子数组 II / Longest Balanced Subarray II · Hard
 * 配套笔记  ../LT_3721_高级查询数据结构_最长平衡子数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,4,3]] → 4
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1315
 * https://leetcode.cn/problems/longest-balanced-subarray-ii/
 * 线段树 + 前缀和 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
 */
public class LT3721LongestBalancedSubarrayIi {
    public int longestBalanced(int[] nums) {
        return new Method1.Solution().longestBalanced(nums);
    }

    /**
     * 解法 1 · 线段树 + 前缀和 + 哈希表
     * 上一题的平方枚举在更长数组上不够。把奇数记 $+1$、偶数记 $-1$，平衡即某段贡献和为 $0$；同一值再次出现时须撤销旧贡献。贡献是区间加减，查询最早出现的前缀和，线段树同时维护区间最值与懒标记即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。每次修改和查询线段树操作的时间复杂度为 O(log n)，枚举右端点共 n 次。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
     */
    public static class Method1 {
        /**
         *
         * Idea:
         * - Treat each distinct odd number as +1, and each distinct even number as -1
         * - Maintain prefix sums representing the balance
         * - When a number appears again, remove its previous contribution
         * - Use a segment tree to maintain min/max prefix sums with range add
         * - Binary search on the segment tree to find the earliest equal prefix sum
         */
        public static class Solution {

            /**
             * Segment tree node
             */
            static class Node {
                int l, r; // segment range
                int mn, mx; // minimum / maximum prefix sum
                int lazy; // lazy propagation (range add)
            }

            /**
             * Segment tree supporting:
             * - range add
             * - find the smallest index with a given prefix sum
             */
            static class SegmentTree {
                Node[] tr;

                SegmentTree(int n) {
                    tr = new Node[n << 2];
                    for (int i = 0; i < tr.length; i++) {
                        tr[i] = new Node();
                    }
                    build(1, 0, n);
                }

                // Build an empty tree with all prefix sums = 0
                void build(int u, int l, int r) {
                    tr[u].l = l;
                    tr[u].r = r;
                    tr[u].mn = tr[u].mx = 0;
                    tr[u].lazy = 0;
                    if (l == r) return;
                    // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1 → 0 → 3。
                    int mid = (l + r) >> 1;
                    build(u << 1, l, mid);
                    build(u << 1 | 1, mid + 1, r);
                }

                // Add value v to all prefix sums in [l, r]
                void modify(int u, int l, int r, int v) {
                    if (tr[u].l >= l && tr[u].r <= r) {
                        apply(u, v);
                        return;
                    }
                    pushdown(u);
                    int mid = (tr[u].l + tr[u].r) >> 1;
                    if (l <= mid) modify(u << 1, l, r, v);
                    if (r > mid) modify(u << 1 | 1, l, r, v);
                    pushup(u);
                }

                // Binary search on the segment tree
                // Find the smallest index where prefix sum == target
                int query(int u, int target) {
                    if (tr[u].l == tr[u].r) {
                        return tr[u].l;
                    }
                    pushdown(u);
                    int left = u << 1;
                    int right = u << 1 | 1;
                    if (tr[left].mn <= target && target <= tr[left].mx) {
                        return query(left, target);
                    }
                    return query(right, target);
                }

                // Apply range add
                void apply(int u, int v) {
                    tr[u].mn += v;
                    tr[u].mx += v;
                    tr[u].lazy += v;
                }

                // Update from children
                void pushup(int u) {
                    tr[u].mn = Math.min(tr[u << 1].mn, tr[u << 1 | 1].mn);
                    tr[u].mx = Math.max(tr[u << 1].mx, tr[u << 1 | 1].mx);
                }

                // Push lazy tag down
                void pushdown(int u) {
                    if (tr[u].lazy != 0) {
                        apply(u << 1, tr[u].lazy);
                        apply(u << 1 | 1, tr[u].lazy);
                        tr[u].lazy = 0;
                    }
                }
            }

            public int longestBalanced(int[] nums) {
                int n = nums.length;
                SegmentTree st = new SegmentTree(n);

                // last[x] = last position where value x appeared
                Map<Integer, Integer> last = new HashMap<>();

                int now = 0; // current prefix sum
                int ans = 0; // answer

                // Enumerate the right endpoint
                for (int i = 1; i <= n; i++) {
                    int x = nums[i - 1];
                    int det = (x & 1) == 1 ? 1 : -1;

                    // Remove previous contribution if x appeared before
                    if (last.containsKey(x)) {
                        st.modify(1, last.get(x), n, -det);
                        now -= det;
                    }

                    // Add current contribution
                    last.put(x, i);
                    st.modify(1, i, n, det);
                    now += det;

                    // Find earliest position with the same prefix sum
                    int pos = st.query(1, now);
                    // 2. ans 是滚动维护的历史最大值。新候选 i - pos 不能改进时保留原值。
                    ans = Math.max(ans, i - pos);
                }

                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、线段树
     * 把区间分成左右子段，更新后从子段合并回父区间。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3721_longest_balanced_subarray_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final class Segtree {
                int[] minsegtree;
                int[] maxsegtree;
                int[] lazysegtree;

                public Segtree(int n) {
                    minsegtree = new int[4 * n];
                    maxsegtree = new int[4 * n];
                    lazysegtree = new int[4 * n];
                }

                private void applyLazy(int ind, int lo, int hi, int val) {
                    minsegtree[ind] += val;
                    maxsegtree[ind] += val;
                    if (lo != hi) {
                        lazysegtree[2 * ind + 1] += val;
                        lazysegtree[2 * ind + 2] += val;
                    }
                    lazysegtree[ind] = 0;
                }

                public int find(int ind, int lo, int hi, int l, int r) {
                    if (lazysegtree[ind] != 0) {
                        applyLazy(ind, lo, hi, lazysegtree[ind]);
                    }
                    if (hi < l || lo > r) {
                        return -1;
                    }
                    if (minsegtree[ind] > 0 || maxsegtree[ind] < 0) {
                        return -1;
                    }
                    if (lo == hi) {
                        return minsegtree[ind] == 0 ? lo : -1;
                    }
                    int mid = (lo + hi) / 2;
                    int ans1 = find(2 * ind + 1, lo, mid, l, r);
                    if (ans1 != -1) {
                        return ans1;
                    }
                    return find(2 * ind + 2, mid + 1, hi, l, r);
                }

                public void update(int ind, int lo, int hi, int l, int r, int val) {
                    if (lazysegtree[ind] != 0) {
                        applyLazy(ind, lo, hi, lazysegtree[ind]);
                    }
                    if (hi < l || lo > r) {
                        return;
                    }
                    if (lo >= l && hi <= r) {
                        applyLazy(ind, lo, hi, val);
                        return;
                    }
                    int mid = (lo + hi) / 2;
                    update(2 * ind + 1, lo, mid, l, r, val);
                    update(2 * ind + 2, mid + 1, hi, l, r, val);
                    minsegtree[ind] = Math.min(minsegtree[2 * ind + 1], minsegtree[2 * ind + 2]);
                    maxsegtree[ind] = Math.max(maxsegtree[2 * ind + 1], maxsegtree[2 * ind + 2]);
                }
            }

            public int longestBalanced(int[] nums) {
                int n = nums.length;
                Map<Integer, Integer> mp = new HashMap<>();
                Segtree seg = new Segtree(n);
                int ans = 0;
                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    int prev = -1;
                    if (mp.containsKey(x)) {
                        prev = mp.get(x);
                    }
                    // 1. 样例 1 中，观察本行执行后 change 的变化（节选）  -1 → 1 → -1 → 1。
                    int change = x % 2 == 0 ? -1 : 1;
                    seg.update(0, 0, n - 1, prev + 1, i, change);
                    int temp = seg.find(0, 0, n - 1, 0, i);
                    if (temp != -1) {
                        // 2. ans 是滚动维护的历史最大值。新候选 i - temp + 1 不能改进时保留原值。
                        ans = Math.max(ans, i - temp + 1);
                    }
                    mp.put(x, i);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3721, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3721,\"name\":\"longestBalanced\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,4,3]],\"expected\":4},{\"inputs\":[[3,2,2,5,4]],\"expected\":5},{\"inputs\":[[1,2,3,2]],\"expected\":3}]}";
}
