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
 * LeetCode 2916 · 子数组不同元素数目的平方和 II / Subarrays Distinct Element Sum of Squares II · Hard
 * 配套笔记  ../LT_2916_高级查询数据结构_子数组不同元素数目的平方和_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 15
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1390
 * https://leetcode.cn/problems/subarrays-distinct-element-sum-of-squares-ii/
 * 线段树 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2916.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20II/README.md
 */
public class LT2916SubarraysDistinctElementSumOfSquaresIi {
    public int sumCounts(int[] nums) {
        return new Method1.Solution().sumCounts(nums);
    }

    /**
     * 解法 1 · 线段树 + 哈希表
     * 直接枚举每个子数组，统计不同元素后再平方累加，在 $n ≤ 10^5$ 时会超时。即使固定右端点 $r$ 再向左扩展，每个子数组仍被单独计算，时间仍是 $O(n^2)$。 令 $f(l, r)$ 表示 $nums[l..r]$ 的不同元素个数。若 $nums[r]$ 上一次出现在 $p$（首次出现则 $p = -1$），则只有 $l > p$ 时 $f(l, r) = f(l, r - 1) + 1$。由 $(x + 1)^2 = x^2 + 2x + 1$，对这段左端点做一次区间加一，平方和可以同步更新。 $f(·, r)$ 的变化因此只是一段区间加，而答案需要全体左端点的平方和。线段树在每个节点保存区间和与平方和，并用懒标记推迟加一。从左到右处理 $r$，更新 $[p + 1, r]$ 后读取根节点，即得到以 $r$ 结尾的贡献。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2916.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = 1000000007;

            static class Node {
                int l, r;
                long sum, sumSq;
                int lazy;
            }

            static class SegmentTree {
                Node[] tr;

                SegmentTree(int n) {
                    tr = new Node[n << 2];
                    for (int i = 0; i < tr.length; i++) {
                        tr[i] = new Node();
                    }
                    build(1, 0, n - 1);
                }

                void build(int u, int l, int r) {
                    tr[u].l = l;
                    tr[u].r = r;
                    if (l == r) {
                        return;
                    }
                    // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 0。
                    int mid = (l + r) >> 1;
                    build(u << 1, l, mid);
                    build(u << 1 | 1, mid + 1, r);
                }

                void apply(int u, int v) {
                    long len = tr[u].r - tr[u].l + 1L;
                    long add = v;
                    tr[u].sumSq += 2 * add * tr[u].sum + add * add * len;
                    tr[u].sum += add * len;
                    tr[u].lazy += v;
                }

                void pushdown(int u) {
                    if (tr[u].lazy != 0) {
                        apply(u << 1, tr[u].lazy);
                        apply(u << 1 | 1, tr[u].lazy);
                        tr[u].lazy = 0;
                    }
                }

                void pushup(int u) {
                    tr[u].sum = tr[u << 1].sum + tr[u << 1 | 1].sum;
                    tr[u].sumSq = tr[u << 1].sumSq + tr[u << 1 | 1].sumSq;
                }

                void modify(int u, int l, int r, int v) {
                    if (tr[u].l >= l && tr[u].r <= r) {
                        apply(u, v);
                        return;
                    }
                    pushdown(u);
                    int mid = (tr[u].l + tr[u].r) >> 1;
                    if (l <= mid) {
                        modify(u << 1, l, r, v);
                    }
                    if (r > mid) {
                        modify(u << 1 | 1, l, r, v);
                    }
                    pushup(u);
                }
            }

            public int sumCounts(int[] nums) {
                int n = nums.length;
                SegmentTree st = new SegmentTree(n);
                Map<Integer, Integer> last = new HashMap<>();
                long ans = 0;
                for (int i = 0; i < n; i++) {
                    // 2. 查 last 时，键 nums[i] 不存在就按 -1 处理。仅读取默认值不会向表里插入新键。
                    int p = last.getOrDefault(nums[i], -1);
                    st.modify(1, p + 1, i, 1);
                    last.put(nums[i], i);
                    ans = (ans + st.tr[1].sumSq) % MOD;
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 树状数组
     * 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2916_subarrays_distinct_element_sum_of_squares_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = (int) (1e9) + 7;
            private int n;
            private long[] tree1;
            private long[] tree2;

            public int sumCounts(int[] nums) {
                n = nums.length;
                tree1 = new long[n + 1];
                tree2 = new long[n + 1];
                int max = 0;
                for (int x : nums) {
                    if (x > max) {
                        // 1. 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 2。
                        max = x;
                    }
                }
                int[] last = new int[max + 1];
                long ans = 0;
                long cur = 0;
                for (int i = 1; i <= n; i++) {
                    int x = nums[i - 1];
                    int j = last[x];
                    cur += 2 * (query(i) - query(j)) + (i - j);
                    // 2. 本轮对 ans 的贡献是 cur。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += cur;
                    update(j + 1, 1);
                    update(i + 1, -1);
                    last[x] = i;
                }
                return (int) (ans % MOD);
            }

            int lowbit(int index) {
                return index & (-index);
            }

            void update(int index, int x) {
                int v = index * x;
                while (index <= n) {
                    tree1[index] += x;
                    tree2[index] += v;
                    index += lowbit(index);
                }
            }

            long query(int index) {
                long res = 0;
                int p = index + 1;
                while (index > 0) {
                    res += p * tree1[index] - tree2[index];
                    index -= lowbit(index);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2916, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2916,\"name\":\"sumCounts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1]],\"expected\":15},{\"inputs\":[[2,2]],\"expected\":3}]}";
}
