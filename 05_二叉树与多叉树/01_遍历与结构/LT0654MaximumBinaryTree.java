package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 654 · 最大二叉树 / Maximum Binary Tree · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1387
 * https://leetcode.cn/problems/maximum-binary-tree/
 * 递归、线段树、单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
 */
public class LT0654MaximumBinaryTree {
    /**
     * 解法 1 · 递归
     * 根是区间最大值，左右递归同一规则。每次线性找最大值，最坏 $O(n^2)$，但 $n≤ 10^3$ 可通过。 对当前数组取 `max` 与下标，切开左右再递归即可对应定义。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            private int[] nums;

            public TreeNode constructMaximumBinaryTree(int[] nums) {
                this.nums = nums;
                return dfs(0, nums.length - 1);
            }

            private TreeNode dfs(int l, int r) {
                if (l > r) {
                    return null;
                }
                int i = l;
                for (int j = l; j <= r; ++j) {
                    if (nums[i] < nums[j]) {
                        i = j;
                    }
                }
                TreeNode root = new TreeNode(nums[i]);
                root.left = dfs(l, i - 1);
                root.right = dfs(i + 1, r);
                return root;
            }
        }
    }

    /**
     * 解法 2 · 线段树
     * 方法一每次找最大值是线性。线段树把区间最大查询降到 $O(log n)$，再按下标切开递归，总时间 $O(n log n)$。
     * 最多需要查询 n 次，因此，总的时间复杂度为 O(n log n)，空间复杂度 O(n)，其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
     */
    public static class Method2 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            private SegmentTree tree;
            private int[] nums;
            private static int[] d = new int[1010];

            public TreeNode constructMaximumBinaryTree(int[] nums) {
                int n = nums.length;
                this.nums = nums;
                tree = new SegmentTree(nums);
                for (int i = 0; i < n; ++i) {
                    d[nums[i]] = i + 1;
                }
                return dfs(1, n);
            }

            private TreeNode dfs(int l, int r) {
                if (l > r) {
                    return null;
                }
                int val = tree.query(1, l, r);
                TreeNode root = new TreeNode(val);
                root.left = dfs(l, d[val] - 1);
                root.right = dfs(d[val] + 1, r);
                return root;
            }
        }

        public static class Node {
            int l;
            int r;
            int v;
        }

        public static class SegmentTree {
            Node[] tr;
            int[] nums;

            public SegmentTree(int[] nums) {
                int n = nums.length;
                this.nums = nums;
                tr = new Node[n << 2];
                for (int i = 0; i < tr.length; ++i) {
                    tr[i] = new Node();
                }
                build(1, 1, n);
            }

            private void build(int u, int l, int r) {
                tr[u].l = l;
                tr[u].r = r;
                if (l == r) {
                    tr[u].v = nums[l - 1];
                    return;
                }
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
                pushup(u);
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
                    v = Math.max(v, query(u << 1 | 1, l, r));
                }
                return v;
            }

            private void pushup(int u) {
                tr[u].v = Math.max(tr[u << 1].v, tr[u << 1 | 1].v);
            }
        }
    }

    /**
     * 解法 3 · 单调栈
     * 线段树仍要建树。从左到右扫，单调递减栈维护「左侧最近更大元」：弹出的最后节点成为当前左孩子，栈顶则把当前收为右孩子。一次入出栈即建完。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
     */
    public static class Method3 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            public TreeNode constructMaximumBinaryTree(int[] nums) {
                Deque<TreeNode> stk = new ArrayDeque<>();
                for (int v : nums) {
                    TreeNode node = new TreeNode(v);
                    TreeNode last = null;
                    while (!stk.isEmpty() && stk.peek().val < v) {
                        last = stk.pop();
                    }
                    node.left = last;
                    if (!stk.isEmpty()) {
                        stk.peek().right = node;
                    }
                    stk.push(node);
                }
                return stk.getLast();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(654, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":654,\"name\":\"constructMaximumBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1,6,0,5]],\"expected\":[6,3,5,null,2,0,null,null,1]},{\"inputs\":[[3,2,1]],\"expected\":[3,null,2,null,1]}]}";
}
