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
 * LeetCode 315 · 计算右侧小于当前元素的个数 / Count of Smaller Numbers After Self · Hard
 * 配套笔记  ../LT_0315_排序与分治_计算右侧小于当前元素的个数.md
 * 归并或树状数组统计右侧更小元素。
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,6,1]] → [2,1,1,0]
 * 自测  先画出左右两段，拆开计算段内与跨段贡献，避免在归并后又统计一遍段内贡献。
 * 21_排序与分治 / 02_归并与分治计数 · 全局 #419
 * https://leetcode.cn/problems/count-of-smaller-numbers-after-self/
 * 树状数组、线段树、Fenwick 树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/315.%20Count%20of%20Smaller%20Numbers%20After%20Self
 */
public class LT0315CountOfSmallerNumbersAfterSelf {
    public List<Integer> countSmaller(int[] nums) {
        return new Method1.Solution().countSmaller(nums);
    }

    public List<Integer> countSmallerV2(int[] nums) {
        return new Method2.Solution().countSmaller(nums);
    }

    public List<Integer> countSmallerV3(int[] nums) {
        return new Method3.Solution().countSmaller(nums);
    }

    /**
     * 解法 1 · 树状数组
     * 对每个位置统计右侧更小元素个数。若对每个 $i$ 再扫一遍右侧，为 $O(n^2)$。该计数等价于动态维护已出现值的前缀频次。 自右向左遍历：离散化后把当前值插入树状数组，再查询秩小于它的个数。先插入再查 $x-1$ 仍只统计严格更小者。最后将答案翻转回原序。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 `update(x, delta)`： 把序列 x 位置的数加上一个值 delta； 1. 前缀和查询 `query(x)`：查询序列 `[1,...x]` 区间的区间和，即位置 x 的前缀和。 树状数组最基本的功能就是求比某点 x 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。 比如给定数组 `a[5] = {2, 5, 3, 4, 1}`，求 `b[i] = 位置 i 左边小于等于 a[i] 的数的个数`。
     * 这两个操作的时间复杂度均为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> countSmaller(int[] nums) {
                // 对每个位置统计右侧更小元素个数。若对每个 i 再扫一遍右侧，为 O(n^2)。该计数等价于动态维护已出现值的前缀频次。 自右向左遍历：离散化后把当前值插入树状数组，再查询秩小于它的个数。先插入再查 x-1 仍只统计严格更小者。最后将答案翻转回原序。
                Set<Integer> s = new HashSet<>();
                for (int v : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [5] → [2,5] → [2,5,6] → [1,2,5,6]。
                    s.add(v);
                }
                List<Integer> alls = new ArrayList<>(s);
                alls.sort(Comparator.comparingInt(a -> a));
                int n = alls.size();
                Map<Integer, Integer> m = new HashMap<>(n);
                for (int i = 0; i < n; ++i) {
                    m.put(alls.get(i), i + 1);
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(n);
                LinkedList<Integer> ans = new LinkedList<>();
                for (int i = nums.length - 1; i >= 0; --i) {
                    int x = m.get(nums[i]);
                    tree.update(x, 1);
                    ans.addFirst(tree.query(x - 1));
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
                    // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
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
     * 解法 2 · 线段树
     * 树状数组维护的是值域前缀和。线段树按值域划分，单点加一、查询 $[1,x-1]$ 同样在 $O(log n)$ 内完成，语义与方法一相同，结点改为显式区间和。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 `log(width)`。更新某个元素的值，只需要更新 `log(width)` 个区间，并且这些区间都包含在一个包含该元素的大区间内。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 `[1, N]`； - 线段树的每个叶子节点代表一个长度为 1 的元区间 `[x, x]`； - 对于每个内部节点 `[l, r]`，它的左儿子是 `[l, mid]`，右儿子是 `[mid + 1, r]`, 其中 `mid = ⌊(l + r) / 2⌋` (即向下取整)。
     * 时间 O(n log n)，辅助空间 O(n)，包含排序离散化及树状数组/线段树；这是整题复杂度，单次查询更新为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> countSmaller(int[] nums) {
                // 树状数组维护的是值域前缀和。线段树按值域划分，单点加一、查询 [1,x-1] 同样在 O(\log n) 内完成，语义与方法一相同，结点改为显式区间和。
                Set<Integer> s = new HashSet<>();
                for (int v : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [5] → [2,5] → [2,5,6] → [1,2,5,6]。
                    s.add(v);
                }
                List<Integer> alls = new ArrayList<>(s);
                alls.sort(Comparator.comparingInt(a -> a));
                int n = alls.size();
                Map<Integer, Integer> m = new HashMap<>(n);
                for (int i = 0; i < n; ++i) {
                    m.put(alls.get(i), i + 1);
                }
                SegmentTree tree = new SegmentTree(n);
                LinkedList<Integer> ans = new LinkedList<>();
                for (int i = nums.length - 1; i >= 0; --i) {
                    int x = m.get(nums[i]);
                    tree.modify(1, x, 1);
                    ans.addFirst(tree.query(1, 1, x - 1));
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

    /**
     * 解法 3 · Fenwick 树
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/315.%20Count%20of%20Smaller%20Numbers%20After%20Self
     */
    public static class Method3 {
        public static class Solution {
          public List<Integer> countSmaller(int[] nums) {
            final int n = nums.length;
            int[] ans = new int[n];
            Item[] items = new Item[n];

            for (int i = 0; i < n; ++i)
              items[i] = new Item(nums[i], i);

            mergeSort(items, 0, n - 1, ans);
            return Arrays.stream(ans).boxed().collect(Collectors.toList());
          }

          private record Item(int num, int index) {}

          private void mergeSort(Item[] items, int l, int r, int[] ans) {
            // 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (l >= r)
              return;

            final int m = (l + r) / 2;
            mergeSort(items, l, m, ans);
            mergeSort(items, m + 1, r, ans);
            merge(items, l, m, r, ans);
          }

          private void merge(Item[] items, int l, int m, int r, int[] ans) {
            Item[] sorted = new Item[r - l + 1];
            int k = 0;          // sorted's index
            int i = l;          // left's index
            int j = m + 1;      // right's index
            int rightCount = 0; // the number of `nums` < items[i].num

            while (i <= m && j <= r)
              if (items[i].num > items[j].num) {
                ++rightCount;
                sorted[k++] = items[j++];
              } else {
                ans[items[i].index] += rightCount;
                sorted[k++] = items[i++];
              }

            // Put the possible remaining left part into the sorted array.
            while (i <= m) {
              ans[items[i].index] += rightCount;
              sorted[k++] = items[i++];
            }

            // Put the possible remaining right part into the sorted array.
            while (j <= r)
              sorted[k++] = items[j++];

            System.arraycopy(sorted, 0, items, l, sorted.length);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(315, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":315,\"name\":\"countSmaller\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,6,1]],\"expected\":[2,1,1,0]},{\"inputs\":[[-1]],\"expected\":[0]},{\"inputs\":[[-1,-1]],\"expected\":[0,0]}]}";
}
