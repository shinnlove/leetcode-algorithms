package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1622 · 奇妙序列 / Fancy Sequence · Hard
 * 配套笔记  ../LT_1622_数据结构设计_奇妙序列.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1698
 * https://leetcode.cn/problems/fancy-sequence/
 * 线段树、数学 + 乘法逆元
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1622.Fancy%20Sequence/README.md
 */
public class LT1622FancySequence {
    /**
     * 解法 1 · 线段树
     * 题目要在序列末尾不断加入新数，还要对当前所有数一起做加法或乘法，再查某一个位置。操作最多 $10^5$ 次，每次把整个序列扫一遍会超时。 加法和乘法都作用在「已经加入的那一段」上，查询又只问一个点，可以用线段树来做区间修改。每个结点记下这段的和，以及还没传给子结点的乘法和加法；真正往下走时再传下去。 序列最长 $10^5$，按 $[1,10^5]$ 动态开点即可。`append` 改一个点，`addAll` 和 `multAll` 改当前前缀，`getIndex` 查一个点，答案对 $10^9+7$ 取模。
     * 时间复杂度 O(m log n)，空间复杂度 O(m log n)。其中 m 为操作次数， n 为序列长度的上界 10^5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1622.Fancy%20Sequence/README.md
     */
    public static class Method1 {
        public static class Node {
            Node left;
            Node right;
            int l, r, mid;
            long v, add, mul = 1;

            Node(int l, int r) {
                this.l = l;
                this.r = r;
                this.mid = (l + r) >> 1;
            }
        }

        public static class SegmentTree {
            private static final int MOD = (int) 1e9 + 7;
            private Node root = new Node(1, (int) 1e5 + 1);

            void modify(int l, int r, int mul, int add) {
                modify(l, r, mul, add, root);
            }

            void modify(int l, int r, int mul, int add, Node node) {
                // 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (l > r) {
                    return;
                }
                if (node.l >= l && node.r <= r) {
                    apply(node, mul, add);
                    return;
                }
                pushdown(node);
                if (l <= node.mid) {
                    modify(l, r, mul, add, node.left);
                }
                if (r > node.mid) {
                    modify(l, r, mul, add, node.right);
                }
                pushup(node);
            }

            int query(int l, int r) {
                return query(l, r, root);
            }

            int query(int l, int r, Node node) {
                if (l > r) {
                    return 0;
                }
                if (node.l >= l && node.r <= r) {
                    return (int) node.v;
                }
                pushdown(node);
                int v = 0;
                if (l <= node.mid) {
                    v = (v + query(l, r, node.left)) % MOD;
                }
                if (r > node.mid) {
                    v = (v + query(l, r, node.right)) % MOD;
                }
                return v;
            }

            void apply(Node node, long mul, long add) {
                node.v = (node.v * mul + (node.r - node.l + 1) * add) % MOD;
                node.add = (node.add * mul + add) % MOD;
                node.mul = node.mul * mul % MOD;
            }

            void pushup(Node node) {
                node.v = (node.left.v + node.right.v) % MOD;
            }

            void pushdown(Node node) {
                if (node.left == null) {
                    node.left = new Node(node.l, node.mid);
                }
                if (node.right == null) {
                    node.right = new Node(node.mid + 1, node.r);
                }
                if (node.add != 0 || node.mul != 1) {
                    apply(node.left, node.mul, node.add);
                    apply(node.right, node.mul, node.add);
                    node.add = 0;
                    node.mul = 1;
                }
            }
        }

        public static class Fancy {
            private int n;
            private SegmentTree tree = new SegmentTree();

            public void append(int val) {
                ++n;
                tree.modify(n, n, 1, val);
            }

            public void addAll(int inc) {
                tree.modify(1, n, 1, inc);
            }

            public void multAll(int m) {
                tree.modify(1, n, m, 0);
            }

            public int getIndex(int idx) {
                return idx >= n ? -1 : tree.query(idx + 1, idx + 1);
            }
        }
    }

    /**
     * 解法 2 · 数学 + 乘法逆元
     * 方法一每次修改还要在线段树上走一层，复杂度是 $O(log n)$。再看操作会发现：`addAll` 和 `multAll` 永远作用在「当前已经有的全部数」上，新 `append` 进来的数并不会被之前的加、乘改到。 也就是说，已经在序列里的数，之后经历的加和乘完全一样。我们不必给每个下标单独记一棵树上的标记，只要用两个全局变量记下「这些数接下来都要乘多少、再加多少」。数组里存的是还没做这些运算之前的值，查询时再乘上、加上即可。模数是质数，除法用费马小定理换成乘逆元。
     * 除 append 中求逆元需要 O(log MOD) 外，其余操作的时间复杂度均为 O(1)。空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1622.Fancy%20Sequence/README.md
     */
    public static class Method2 {
        public static class Fancy {
            private static final int MOD = (int) 1e9 + 7;
            private List<Integer> nums = new ArrayList<>();
            private long a = 1, b;

            public void append(int val) {
                long x = (val - b + MOD) % MOD * qpow(a, MOD - 2) % MOD;
                // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [2] → [2,4] → [2,4,500000004]。
                nums.add((int) x);
            }

            public void addAll(int inc) {
                b = (b + inc) % MOD;
            }

            public void multAll(int m) {
                a = a * m % MOD;
                b = b * m % MOD;
            }

            public int getIndex(int idx) {
                // 2. 边界自测  令 idx 恰好等于 nums.size()，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (idx >= nums.size()) {
                    return -1;
                }
                return (int) ((a * nums.get(idx) + b) % MOD);
            }

            private long qpow(long x, int n) {
                long res = 1;
                while (n > 0) {
                    if ((n & 1) == 1) {
                        res = res * x % MOD;
                    }
                    x = x * x % MOD;
                    n >>= 1;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1622, new Class<?>[]{Method1.Fancy.class, Method2.Fancy.class}, CASES);
    }

    private static final String CASES = "{\"id\":1622,\"name\":\"Fancy\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Fancy\",\"append\",\"addAll\",\"append\",\"multAll\",\"getIndex\",\"addAll\",\"append\",\"multAll\",\"getIndex\",\"getIndex\",\"getIndex\"],[[],[2],[3],[7],[2],[0],[3],[10],[2],[0],[1],[2]]],\"expected\":[null,null,null,null,null,10,null,null,null,26,34,20]}]}";
}
