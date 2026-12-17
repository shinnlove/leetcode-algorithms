package com.shinnlove.springall.algorithm.leetcode.sorting_21.merge;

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
 * LeetCode 493 · 翻转对 / Reverse Pairs · Hard
 * 配套笔记  ../LT_0493_排序与分治_翻转对.md
 * 归并时统计跨半区的翻转对，比较用 long。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,3,1]] → 2
 * 自测  先画出左右两段，拆开计算段内与跨段贡献，避免在归并后又统计一遍段内贡献。
 * 21_排序与分治 / 02_归并与分治计数 · 全局 #220
 * https://leetcode.cn/problems/reverse-pairs/
 * 归并排序、树状数组、线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
 */
public class LT0493ReversePairs {
    public int reversePairs(int[] nums) {
        return new Method1.Solution().reversePairs(nums);
    }

    public int reversePairsV2(int[] nums) {
        return new Method2.Solution().reversePairs(nums);
    }

    public int reversePairsV3(int[] nums) {
        return new Method3.Solution().reversePairs(nums);
    }

    /**
     * 解法 1 · 归并排序
     * 重要翻转对满足 $i<j$ 且 $nums[i]>2\,nums[j]$。双重循环是 $O(n^2)$。归并时左右两半已有序，可以在合并前数跨半对。 先递归左右，再对右半每个 $nums[j]$ 推进左指针直到 $nums[i]>2\,nums[j]$，剩下的左半都构成翻转对。然后再按值归并。 计数与归并分开：计数用 $2\,nums[j]$ 比较，归并用原值，两者条件不同。 归并排序的过程中，如果左边的数大于右边的数，则右边的数与左边的数之后的数都构成逆序对。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private int[] t;

            public int reversePairs(int[] nums) {
                // 重要翻转对满足 i<j 且 nums[i]>2\,nums[j]。双重循环是 O(n^2)。归并时左右两半已有序，可以在合并前数跨半对。 先递归左右，再对右半每个 nums[j] 推进左指针直到 nums[i]>2\,nums[j]，剩下的左半都构成翻转对。然后再按值归并。 计数与归并分开：计数用 2\,nums[j] 比较，归并用原值，两者条件不同。
                this.nums = nums;
                int n = nums.length;
                this.t = new int[n];
                return mergeSort(0, n - 1);
            }

            private int mergeSort(int l, int r) {
                if (l >= r) {
                    return 0;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1 → 0 → 3。
                int mid = (l + r) >> 1;
                int ans = mergeSort(l, mid) + mergeSort(mid + 1, r);
                int i = l, j = mid + 1, k = 0;
                while (i <= mid && j <= r) {
                    if (nums[i] <= nums[j] * 2L) {
                        ++i;
                    } else {
                        // 2. 本轮对 ans 的贡献是 mid - i + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += mid - i + 1;
                        ++j;
                    }
                }
                i = l;
                j = mid + 1;
                while (i <= mid && j <= r) {
                    if (nums[i] <= nums[j]) {
                        t[k++] = nums[i++];
                    } else {
                        t[k++] = nums[j++];
                    }
                }
                while (i <= mid) {
                    t[k++] = nums[i++];
                }
                while (j <= r) {
                    t[k++] = nums[j++];
                }
                for (i = l; i <= r; ++i) {
                    nums[i] = t[i - l];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 树状数组
     * 方法一改写数组。离散化 $nums$ 与 $2\,nums$ 后，从右向左把 $2\,nums[j]$ 插入树状数组，查询小于 $nums[i]$ 的个数，即右侧有多少 $j$ 满足条件。 不破坏原数组相对位置的语义之外的结构，动态维护「已扫过的 $2\,nums$」。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 `update(x, delta)`： 把序列 x 位置的数加上一个值 delta； 1. 前缀和查询 `query(x)`：查询序列 `[1,...x]` 区间的区间和，即位置 x 的前缀和。 树状数组最基本的功能就是求比某点 x 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。
     * 这两个操作的时间复杂度均为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int reversePairs(int[] nums) {
                // 方法一改写数组。离散化 nums 与 2\,nums 后，从右向左把 2\,nums[j] 插入树状数组，查询小于 nums[i] 的个数，即右侧有多少 j 满足条件。 不破坏原数组相对位置的语义之外的结构，动态维护「已扫过的 2\,nums」。
                TreeSet<Long> ts = new TreeSet<>();
                for (int num : nums) {
                    // 1. 样例 1 中，观察本行执行后 ts 的变化（节选）  [1] → [1,2,3] → [1,2,3,6] → [1,2,3,4,6]。
                    ts.add((long) num);
                    ts.add((long) num * 2);
                }
                Map<Long, Integer> m = new HashMap<>();
                int idx = 0;
                for (long num : ts) {
                    m.put(num, ++idx);
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m.size());
                int ans = 0;
                for (int i = nums.length - 1; i >= 0; --i) {
                    int x = m.get((long) nums[i]);
                    // 2. 本轮对 ans 的贡献是 tree.query(x - 1)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += tree.query(x - 1);
                    tree.update(m.get((long) nums[i] * 2), 1);
                }
                return ans;
            }
        }

        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int delta) {
                while (x <= n) {
                    c[x] += delta;
                    x += lowbit(x);
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    // 3. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= lowbit(x);
                }
                return s;
            }

            public static int lowbit(int x) {
                return x & -x;
            }
        }
    }

    /**
     * 解法 3 · 线段树
     * 树状数组换成线段树，仍是离散化后从右插入 $2\,nums$、查询小于 $nums[i]$ 的点数。功能相同，结点显式表示区间。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 `log(width)`。更新某个元素的值，只需要更新 `log(width)` 个区间，并且这些区间都包含在一个包含该元素的大区间内。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 `[1, N]`； - 线段树的每个叶子节点代表一个长度为 1 的元区间 `[x, x]`； - 对于每个内部节点 `[l, r]`，它的左儿子是 `[l, mid]`，右儿子是 `[mid + 1, r]`, 其中 `mid = ⌊(l + r) / 2⌋` (即向下取整)。
     * 时间 O(n log n)，辅助空间 O(n)，包含排序离散化及树状数组/线段树；这是整题复杂度，单次查询更新为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int reversePairs(int[] nums) {
                // 树状数组换成线段树，仍是离散化后从右插入 2\,nums、查询小于 nums[i] 的点数。功能相同，结点显式表示区间。
                TreeSet<Long> ts = new TreeSet<>();
                for (int num : nums) {
                    // 1. 样例 1 中，观察本行执行后 ts 的变化（节选）  [1] → [1,2,3] → [1,2,3,6] → [1,2,3,4,6]。
                    ts.add((long) num);
                    ts.add((long) num * 2);
                }
                Map<Long, Integer> m = new HashMap<>();
                int idx = 0;
                for (long num : ts) {
                    m.put(num, ++idx);
                }
                SegmentTree tree = new SegmentTree(m.size());
                int ans = 0;
                for (int i = nums.length - 1; i >= 0; --i) {
                    int x = m.get((long) nums[i]);
                    ans += tree.query(1, 1, x - 1);
                    tree.modify(1, m.get((long) nums[i] * 2), 1);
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
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
            }

            public void modify(int u, int x, int v) {
                if (tr[u].l == x && tr[u].r == x) {
                    tr[u].v += v;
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
    }

    public static void main(String[] args) {
        ExampleRunner.run(493, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":493,\"name\":\"reversePairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,3,1]],\"expected\":2},{\"inputs\":[[2,4,3,5,1]],\"expected\":3}]}";
}
