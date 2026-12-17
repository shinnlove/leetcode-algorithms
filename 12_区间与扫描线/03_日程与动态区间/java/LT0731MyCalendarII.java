package com.shinnlove.springall.algorithm.leetcode.interval_12.calendar;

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
 * LeetCode 731 · 我的日程安排表 II / My Calendar II · Medium
 * 配套笔记  ../LT_0731_区间与扫描线_我的日程安排表_II.md
 * 自测  试着先加入一个冲突区间，再提交一个合法区间。失败的更新是否会影响下一次决策？
 * 12_区间与扫描线 / 03_日程与动态区间 · 全局 #1065
 * https://leetcode.cn/problems/my-calendar-ii/
 * 差分、线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
 */
public class LT0731MyCalendarII {
    /**
     * 解法 1 · 差分
     * 允许双重预订、禁止三重。端点仍到 $10^9$，调用 $1000$ 次。若维护每个已订区间再两两查重，需要额外记录双重区间，实现较碎。 覆盖次数随时间的变化可用差分数组描述：起点 $+1$、终点 $-1$。扫描有序时间点上的前缀和，一旦超过 $2$ 便拒绝并回滚本次差分。 值域大，用有序字典代替数组即可。每次预订扫描当前关键点，时间 $O(n)$，总 $O(n^2)$，在 $1000$ 次调用下可通过。 我们可以利用差分的思想，将每个时间点的预定情况记录下来，然后遍历所有时间点，统计当前时间点的预定情况，如果预定次数超过 $2$ 次，则返回 $false$。否则，返回 $true$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
     */
    public static class Method1 {
        public static class MyCalendarTwo {
            private final Map<Integer, Integer> tm = new TreeMap<>();

            public MyCalendarTwo() {
            }

            public boolean book(int startTime, int endTime) {
                // 允许双重预订、禁止三重。端点仍到 10^9，调用 1000 次。若维护每个已订区间再两两查重，需要额外记录双重区间，实现较碎。 覆盖次数随时间的变化可用差分数组描述：起点 +1、终点 -1。扫描有序时间点上的前缀和，一旦超过 2 便拒绝并回滚本次差分。 值域大，用有序字典代替数组即可。每次预订扫描当前关键点，时间 O(n)，总 O(n^2)，在 1000 次调用下可通过。
                tm.merge(startTime, 1, Integer::sum);
                // 1. 样例 1 中，观察本行执行后 tm 的变化（节选）  {10:1,20:-1} → {10:1,20:-1,50:1,60:-1}。
                tm.merge(endTime, -1, Integer::sum);
                int s = 0;
                for (int v : tm.values()) {
                    // 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                    if (s > 2) {
                        tm.merge(startTime, -1, Integer::sum);
                        // 3. tm 用 endTime 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        tm.merge(endTime, 1, Integer::sum);
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 线段树
     * 方法一每次要扫完全部关键点。区间加一、查询区间最大覆盖，正是带懒标记的线段树。 值域 $10^9$，动态开点维护区间最大值。先查询 $[start,end)$ 的最大覆盖，若已为 $2$ 则拒绝，否则区间加一。单次 $O(log n)$。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。区间修改时，需要使用懒标记保证效率。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 $[1,N]$； - 线段树的每个叶子节点代表一个长度为 $1$ 的元区间 $[x, x]$； - 对于每个内部节点 $[l,r]$，它的左儿子是 $[l,mid]$，右儿子是 $[mid+1,r]$, 其中 $mid = ⌊(l+r)/2⌋$ (即向下取整)。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
     */
    public static class Method2 {
        public static class Node {
            Node left;
            Node right;
            int l;
            int r;
            int mid;
            int v;
            int add;
            public Node(int l, int r) {
                this.l = l;
                this.r = r;
                this.mid = (l + r) >> 1;
            }
        }

        public static class SegmentTree {
            private Node root = new Node(1, (int) 1e9 + 1);

            public SegmentTree() {
            }

            public void modify(int l, int r, int v) {
                // 方法一每次要扫完全部关键点。区间加一、查询区间最大覆盖，正是带懒标记的线段树。 值域 10^9，动态开点维护区间最大值。先查询 [start,end) 的最大覆盖，若已为 2 则拒绝，否则区间加一。单次 O(\log n)。
                modify(l, r, v, root);
            }

            public void modify(int l, int r, int v, Node node) {
                if (l > r) {
                    return;
                }
                if (node.l >= l && node.r <= r) {
                    node.v += v;
                    node.add += v;
                    return;
                }
                pushdown(node);
                if (l <= node.mid) {
                    modify(l, r, v, node.left);
                }
                if (r > node.mid) {
                    modify(l, r, v, node.right);
                }
                pushup(node);
            }

            public int query(int l, int r) {
                return query(l, r, root);
            }

            public int query(int l, int r, Node node) {
                if (l > r) {
                    return 0;
                }
                if (node.l >= l && node.r <= r) {
                    return node.v;
                }
                pushdown(node);
                int v = 0;
                if (l <= node.mid) {
                    // 1. v 是滚动维护的历史最大值。新候选 query(l, r, node.left) 不能改进时保留原值。
                    v = Math.max(v, query(l, r, node.left));
                }
                if (r > node.mid) {
                    // 2. v 是滚动维护的历史最大值。新候选 query(l, r, node.right) 不能改进时保留原值。
                    v = Math.max(v, query(l, r, node.right));
                }
                return v;
            }

            public void pushup(Node node) {
                node.v = Math.max(node.left.v, node.right.v);
            }

            public void pushdown(Node node) {
                if (node.left == null) {
                    node.left = new Node(node.l, node.mid);
                }
                if (node.right == null) {
                    node.right = new Node(node.mid + 1, node.r);
                }
                if (node.add != 0) {
                    Node left = node.left, right = node.right;
                    left.add += node.add;
                    right.add += node.add;
                    left.v += node.add;
                    right.v += node.add;
                    node.add = 0;
                }
            }
        }

        public static class MyCalendarTwo {
            private SegmentTree tree = new SegmentTree();

            public MyCalendarTwo() {
            }

            public boolean book(int startTime, int endTime) {
                if (tree.query(startTime + 1, endTime) >= 2) {
                    return false;
                }
                tree.modify(startTime + 1, endTime, 1);
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(731, new Class<?>[]{Method1.MyCalendarTwo.class, Method2.MyCalendarTwo.class}, CASES);
    }

    private static final String CASES = "{\"id\":731,\"name\":\"MyCalendarTwo\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyCalendarTwo\",\"book\",\"book\",\"book\",\"book\",\"book\",\"book\"],[[],[10,20],[50,60],[10,40],[5,15],[5,10],[25,55]]],\"expected\":[null,true,true,true,false,true,true]}]}";
}
