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
 * LeetCode 307 · 区域和检索 - 数组可修改 / Range Sum Query - Mutable · Medium
 * 配套笔记  ../LT_0307_高级查询数据结构_区域和检索_-_数组可修改.md
 * 手算样例 1（参数列表 → 参考结果）  [["NumArray","sumRange","update","sumRange"],[[[1,3,5]],[0,2],[1,2],[0,2]]] → [null,9,null,8]
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #961
 * https://leetcode.cn/problems/range-sum-query-mutable/
 * 树状数组、线段树、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-mutable.md
 */
public class LT0307RangeSumQueryMutable {
    /**
     * 解法 1 · 树状数组
     * 相对 303 题，本题需在单点修改后仍能快速求区间和。若每次修改后重建前缀和，或每次询问线性扫描，均无法同时把两类操作压到对数级。 树状数组用低位差分维护前缀和： $update$ 沿 $x+=x\&-x$ 向上加增量， $query$ 沿 $x-=x\&-x$ 向下取前缀。区间和写成两个前缀之差；修改时先读出旧值再写入差值。构造按位插入即可。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 $update(x, delta)$： 把序列 $x$ 位置的数加上一个值 $delta$； 1. 前缀和查询 $query(x)$：查询序列 $[1,...x]$ 区间的区间和，即位置 $x$ 的前缀和。 树状数组最基本的功能就是求比某点 $x$ 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。
     * 这两个操作的时间复杂度均为 O(log n)。 对于本题，我们在构造函数中，先创建一个树状数组，然后遍历数组中每个元素的下标 i（从 1 开始）和对应的值 v，调用 update(i, v)，即可完成树状数组的初始化。时间复杂度为 O(n log n)。 对于 sumRange(left, right)，我们可以通过 query(right + 1) - query(left) 得到区间和。时间复杂度为 O(log n)。 对于 update(index, val)，我们可以先通过 sumRange(index, index) 得到原来的值 prev，然后调用 update(index, val - prev)，即可完成更新。时间复杂度为 O(log n)。 空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int delta) {
                // 相对 303 题，本题需在单点修改后仍能快速求区间和。若每次修改后重建前缀和，或每次询问线性扫描，均无法同时把两类操作压到对数级。 树状数组用低位差分维护前缀和： update 沿 x+=x\&-x 向上加增量， query 沿 x-=x\&-x 向下取前缀。区间和写成两个前缀之差；修改时先读出旧值再写入差值。构造按位插入即可。
                while (x <= n) {
                    c[x] += delta;
                    // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                    x += x & -x;
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= x & -x;
                }
                return s;
            }
        }

        public static class NumArray {
            private BinaryIndexedTree tree;

            public NumArray(int[] nums) {
                int n = nums.length;
                tree = new BinaryIndexedTree(n);
                for (int i = 0; i < n; ++i) {
                    tree.update(i + 1, nums[i]);
                }
            }

            public void update(int index, int val) {
                int prev = sumRange(index, index);
                tree.update(index + 1, val - prev);
            }

            public int sumRange(int left, int right) {
                return tree.query(right + 1) - tree.query(left);
            }
        }
    }

    /**
     * 解法 2 · 线段树
     * 树状数组擅长前缀和，对更一般的区间信息不够直观。线段树按中点递归划分 $[l,r]$，每个内部结点保存子区间和，单点修改只沿根到叶的 $O(log n)$ 条链更新。 询问时把 $[left,right]$ 拆成 $O(log n)$ 个结点区间相加。时间与方法一同阶，实现改为显式左右儿子，便于扩展到最值等运算。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。
     * 对于本题，构造函数的时间复杂度为 O(n log n)，其他操作的时间复杂度为 O(log n)。空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
     */
    public static class Method2 {
        public static class Node {
            int l;
            int r;
            int v;
        }

        public static class SegmentTree {
            private Node[] tr;
            private int[] nums;

            public SegmentTree(int[] nums) {
                this.nums = nums;
                int n = nums.length;
                tr = new Node[n << 2];
                for (int i = 0; i < tr.length; ++i) {
                    tr[i] = new Node();
                }
                build(1, 1, n);
            }

            public void build(int u, int l, int r) {
                // 树状数组擅长前缀和，对更一般的区间信息不够直观。线段树按中点递归划分 [l,r]，每个内部结点保存子区间和，单点修改只沿根到叶的 O(\log n) 条链更新。 询问时把 [left,right] 拆成 O(\log n) 个结点区间相加。时间与方法一同阶，实现改为显式左右儿子，便于扩展到最值等运算。
                tr[u].l = l;
                tr[u].r = r;
                if (l == r) {
                    tr[u].v = nums[l - 1];
                    return;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
                pushup(u);
            }

            public void modify(int u, int x, int v) {
                if (tr[u].l == x && tr[u].r == x) {
                    tr[u].v = v;
                    return;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                // 2. 边界自测  令 x 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (x <= mid) {
                    modify(u << 1, x, v);
                } else {
                    modify(u << 1 | 1, x, v);
                }
                pushup(u);
            }

            public int query(int u, int l, int r) {
                if (tr[u].l >= l && tr[u].r <= r) {
                    return tr[u].v;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                int v = 0;
                if (l <= mid) {
                    v += query(u << 1, l, r);
                }
                if (r > mid) {
                    v += query(u << 1 | 1, l, r);
                }
                return v;
            }

            public void pushup(int u) {
                tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
            }
        }

        public static class NumArray {
            private SegmentTree tree;

            public NumArray(int[] nums) {
                tree = new SegmentTree(nums);
            }

            public void update(int index, int val) {
                tree.modify(1, index + 1, val);
            }

            public int sumRange(int left, int right) {
                return tree.query(1, left + 1, right + 1);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach stores the array directly. Updates are instant since we just modify a single element. For range sum queries, we iterate through the range and accumulate the total. This is efficient for updates but slow for frequent queries over large ranges.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-mutable.md
     */
    public static class Method3 {
        public static class NumArray {
            private int[] nums;

            public NumArray(int[] nums) {
                this.nums = nums;
            }

            public void update(int index, int val) {
                nums[index] = val;
            }

            public int sumRange(int left, int right) {
                int res = 0;
                for (int i = left; i <= right; i++) {
                    // 本轮对 res 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += nums[i];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(307, new Class<?>[]{Method1.NumArray.class, Method2.NumArray.class, Method3.NumArray.class}, CASES);
    }

    private static final String CASES = "{\"id\":307,\"name\":\"NumArray\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"NumArray\",\"sumRange\",\"update\",\"sumRange\"],[[[1,3,5]],[0,2],[1,2],[0,2]]],\"expected\":[null,9,null,8]}]}";
}
