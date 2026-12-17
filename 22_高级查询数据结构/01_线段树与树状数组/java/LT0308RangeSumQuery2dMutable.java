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
 * LeetCode 308 · 二维区域和检索 - 矩阵可修改 / Range Sum Query 2D - Mutable · Medium
 * 配套笔记  ../LT_0308_高级查询数据结构_二维区域和检索_-_矩阵可修改.md
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #962
 * https://leetcode.cn/problems/range-sum-query-2d-mutable/
 * 树状数组、线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0308.Range%20Sum%20Query%202D%20-%20Mutable/README.md
 */
public class LT0308RangeSumQuery2dMutable {
    /**
     * 解法 1 · 树状数组
     * 二维矩阵既要改单格，又要求子矩形和。对每次询问现场累加，或每次修改后重建二维前缀，都无法同时压低两类操作。 代码为每一行建一棵树状数组，行内用前缀和差得到 $[col1,col2]$，再对 $row1\ldots row2$ 的行求和。修改只触及对应行。行数通常不大，故实现比真正的二维树状数组更直接。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 `update(x, delta)`： 把序列 x 位置的数加上一个值 delta； 1. 前缀和查询 `query(x)`：查询序列 `[1,...x]` 区间的区间和，即位置 x 的前缀和。 对于本题，可以构建二维树状数组。
     * 这两个操作的时间复杂度均为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0308.Range%20Sum%20Query%202D%20-%20Mutable/README.md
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
                // 二维矩阵既要改单格，又要求子矩形和。对每次询问现场累加，或每次修改后重建二维前缀，都无法同时压低两类操作。 代码为每一行建一棵树状数组，行内用前缀和差得到 [col1,col2]，再对 row1\ldots row2 的行求和。修改只触及对应行。行数通常不大，故实现比真正的二维树状数组更直接。
                while (x <= n) {
                    c[x] += delta;
                    x += lowbit(x);
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    // 1. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= lowbit(x);
                }
                return s;
            }

            public static int lowbit(int x) {
                // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                return x & -x;
            }
        }

        public static class NumMatrix {
            private BinaryIndexedTree[] trees;

            public NumMatrix(int[][] matrix) {
                int m = matrix.length;
                int n = matrix[0].length;
                trees = new BinaryIndexedTree[m];
                for (int i = 0; i < m; ++i) {
                    BinaryIndexedTree tree = new BinaryIndexedTree(n);
                    for (int j = 0; j < n; ++j) {
                        tree.update(j + 1, matrix[i][j]);
                    }
                    trees[i] = tree;
                }
            }

            public void update(int row, int col, int val) {
                BinaryIndexedTree tree = trees[row];
                int prev = tree.query(col + 1) - tree.query(col);
                tree.update(col + 1, val - prev);
            }

            public int sumRegion(int row1, int col1, int row2, int col2) {
                int s = 0;
                for (int i = row1; i <= row2; ++i) {
                    BinaryIndexedTree tree = trees[i];
                    // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  3 → 5 → 8 → 3。
                    s += tree.query(col2 + 1) - tree.query(col1);
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 线段树
     * 方法一对每行独立维护前缀和，矩形询问需扫过涉及的每一行。改为每行一棵线段树后，单点修改与行内区间和同样是 $O(log n)$，语义不变。 子矩形仍按行累加各自行内区间和。结构换成显式区间结点，便于理解「一段列范围」的聚合。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 `log(width)`。更新某个元素的值，只需要更新 `log(width)` 个区间，并且这些区间都包含在一个包含该元素的大区间内。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 `[1, N]`； - 线段树的每个叶子节点代表一个长度为 1 的元区间 `[x, x]`； - 对于每个内部节点 `[l, r]`，它的左儿子是 `[l, mid]`，右儿子是 `[mid + 1, r]`, 其中 `mid = ⌊(l + r) / 2⌋` (即向下取整)。
     * 这两个操作的时间复杂度均为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0308.Range%20Sum%20Query%202D%20-%20Mutable/README.md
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
                int n = nums.length;
                tr = new Node[n << 2];
                this.nums = nums;
                for (int i = 0; i < tr.length; ++i) {
                    tr[i] = new Node();
                }
                build(1, 1, n);
            }

            public void build(int u, int l, int r) {
                // 方法一对每行独立维护前缀和，矩形询问需扫过涉及的每一行。改为每行一棵线段树后，单点修改与行内区间和同样是 O(\log n)，语义不变。 子矩形仍按行累加各自行内区间和。结构换成显式区间结点，便于理解「一段列范围」的聚合。
                tr[u].l = l;
                tr[u].r = r;
                if (l == r) {
                    tr[u].v = nums[l - 1];
                    return;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 2 → 1 → 4。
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

            public void pushup(int u) {
                tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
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
        }

        public static class NumMatrix {
            private SegmentTree[] trees;

            public NumMatrix(int[][] matrix) {
                int m = matrix.length;
                trees = new SegmentTree[m];
                for (int i = 0; i < m; ++i) {
                    trees[i] = new SegmentTree(matrix[i]);
                }
            }

            public void update(int row, int col, int val) {
                SegmentTree tree = trees[row];
                tree.modify(1, col + 1, val);
            }

            public int sumRegion(int row1, int col1, int row2, int col2) {
                int s = 0;
                for (int row = row1; row <= row2; ++row) {
                    SegmentTree tree = trees[row];
                    s += tree.query(1, col1 + 1, col2 + 1);
                }
                return s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(308, new Class<?>[]{Method1.NumMatrix.class, Method2.NumMatrix.class}, CASES);
    }

    private static final String CASES = "{\"id\":308,\"name\":\"update\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"NumMatrix\",\"sumRegion\",\"update\",\"sumRegion\"],[[[[3,0,1,4,2],[5,6,3,2,1],[1,2,0,1,5],[4,1,0,1,7],[1,0,3,0,5]]],[2,1,4,3],[3,2,2],[2,1,4,3]]],\"expected\":[null,8,null,10]}]}";
}
