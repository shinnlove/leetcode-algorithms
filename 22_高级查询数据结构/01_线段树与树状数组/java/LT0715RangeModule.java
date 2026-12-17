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
 * LeetCode 715 · Range 模块 / Range Module · Hard
 * 配套笔记  ../LT_0715_高级查询数据结构_Range_模块.md
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #686
 * https://leetcode.cn/problems/range-module/
 * 线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0715.Range%20Module/README.md
 */
public class LT0715RangeModule {
    /**
     * 解法 1 · 线段树
     * 要维护实数轴上半开区间的添加、删除与覆盖查询，端点可达 $10^9$，操作约 $10^4$ 次。若每次把区间拆成列表再线性合并，单次可能扫过大量片段。 覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。值域太大不能预先建满整棵树，需要动态开点，并用懒标记把整段赋值下推。 节点记录该段是否被完全覆盖。修改时若当前段被询问区间包住，打上添加或删除标记；查询则在完全覆盖时直接返回 $v$，否则下推后左右与起来。单次 $O(log n)$。 根据题目描述，我们需要维护一个区间集合，支持区间的添加、删除和查询操作。对于区间的添加和删除操作，我们可以使用线段树来维护区间集合。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。区间修改时，需要使用懒标记保证效率。
     * 时间复杂度方面，每次操作的时间复杂度为 O(log n)。空间复杂度为 O(m log n)。其中 m 为操作次数，而 n 为数据范围。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0715.Range%20Module/README.md
     */
    public static class Method1 {
        public static class Node {
            Node left;
            Node right;
            int add;
            boolean v;
        }

        public static class SegmentTree {
            private Node root = new Node();

            public SegmentTree() {
            }

            public void modify(int left, int right, int v) {
                // 要维护实数轴上半开区间的添加、删除与覆盖查询，端点可达 10^9，操作约 10^4 次。若每次把区间拆成列表再线性合并，单次可能扫过大量片段。 覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。值域太大不能预先建满整棵树，需要动态开点，并用懒标记把整段赋值下推。 节点记录该段是否被完全覆盖。修改时若当前段被询问区间包住，打上添加或删除标记；查询则在完全覆盖时直接返回 v，否则下推后左右与起来。单次 O(\log n)。
                modify(left, right, v, 1, (int) 1e9, root);
            }

            public void modify(int left, int right, int v, int l, int r, Node node) {
                if (l >= left && r <= right) {
                    node.v = v == 1;
                    node.add = v;
                    return;
                }
                pushdown(node);
                int mid = (l + r) >> 1;
                // 1. 边界自测  令 left 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (left <= mid) {
                    modify(left, right, v, l, mid, node.left);
                }
                if (right > mid) {
                    modify(left, right, v, mid + 1, r, node.right);
                }
                pushup(node);
            }

            public boolean query(int left, int right) {
                return query(left, right, 1, (int) 1e9, root);
            }

            public boolean query(int left, int right, int l, int r, Node node) {
                if (l >= left && r <= right) {
                    return node.v;
                }
                pushdown(node);
                // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  500000000 → 250000000 → 125000000 → 62500000。
                int mid = (l + r) >> 1;
                boolean v = true;
                if (left <= mid) {
                    v = v && query(left, right, l, mid, node.left);
                }
                if (right > mid) {
                    v = v && query(left, right, mid + 1, r, node.right);
                }
                return v;
            }

            public void pushup(Node node) {
                node.v = node.left != null && node.left.v && node.right != null && node.right.v;
            }

            public void pushdown(Node node) {
                if (node.left == null) {
                    node.left = new Node();
                }
                if (node.right == null) {
                    node.right = new Node();
                }
                if (node.add != 0) {
                    node.left.add = node.add;
                    node.right.add = node.add;
                    node.left.v = node.add == 1;
                    node.right.v = node.add == 1;
                    node.add = 0;
                }
            }
        }

        public static class RangeModule {
            private SegmentTree tree = new SegmentTree();

            public RangeModule() {
            }

            public void addRange(int left, int right) {
                tree.modify(left, right - 1, 1);
            }

            public boolean queryRange(int left, int right) {
                return tree.query(left, right - 1);
            }

            public void removeRange(int left, int right) {
                tree.modify(left, right - 1, -1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(715, new Class<?>[]{Method1.RangeModule.class}, CASES);
    }

    private static final String CASES = "{\"id\":715,\"name\":\"RangeModule\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"RangeModule\",\"addRange\",\"removeRange\",\"queryRange\",\"queryRange\",\"queryRange\"],[[],[10,20],[14,16],[10,14],[13,15],[16,17]]],\"expected\":[null,null,null,true,false,true]}]}";
}
