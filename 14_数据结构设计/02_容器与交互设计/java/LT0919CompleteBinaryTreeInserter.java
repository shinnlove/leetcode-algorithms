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
 * LeetCode 919 · 完全二叉树插入器 / Complete Binary Tree Inserter · Medium
 * 配套笔记  ../LT_0919_数据结构设计_完全二叉树插入器.md
 * 手算样例 1（参数列表 → 参考结果）  [["CBTInserter","insert","insert","get_root"],[[[1,2]],[3],[4],[]]] → [null,1,2,[1,2,3,4]]
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1283
 * https://leetcode.cn/problems/complete-binary-tree-inserter/
 * BFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
 */
public class LT0919CompleteBinaryTreeInserter {
    /**
     * 解法 1 · BFS
     * 完全二叉树插入总是填最左空位。每次从根层序寻找空位，插入次数较多时会重复遍历已满的节点。层序把节点存进数组后，下标满足堆性质：新节点的父节点在 $(sz-1)//2$，插入与取根均为常数时间。
     * 时间复杂度方面，初始化时需要 O(n) 的时间，插入节点和获取根节点的时间复杂度均为 O(1)。空间复杂度为 O(n)。其中 n 为树中节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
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
        public static class CBTInserter {
            private List<TreeNode> tree = new ArrayList<>();

            public CBTInserter(TreeNode root) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    for (int i = q.size(); i > 0; --i) {
                        TreeNode node = q.poll();
                        // 样例 1 中，观察本行执行后 tree 的变化（节选）  [树节点(1)] → [树节点(1),树节点(2)]。
                        tree.add(node);
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                }
            }

            public int insert(int val) {
                TreeNode p = tree.get((tree.size() - 1) / 2);
                TreeNode node = new TreeNode(val);
                tree.add(node);
                if (p.left == null) {
                    p.left = node;
                } else {
                    p.right = node;
                }
                return p.val;
            }

            public TreeNode get_root() {
                return tree.get(0);
            }
        }

        /**
         * Your CBTInserter object will be instantiated and called as such:
         * CBTInserter obj = new CBTInserter(root);
         * int param_1 = obj.insert(val);
         * TreeNode param_2 = obj.get_root();
         */
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 Constructor: O(n) insert(v: int) get_root(): O(1)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
     */
    public static class Method2 {
        public static class CBTInserter {
          public CBTInserter(TreeNode root) {
            tree.add(root);
            for (int i = 0; i < tree.size(); ++i) {
              // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(2)。
              TreeNode node = tree.get(i);
              if (node.left != null)
                tree.add(node.left);
              if (node.right != null)
                tree.add(node.right);
            }
          }

          public int insert(int v) {
            final int n = tree.size();
            TreeNode node = new TreeNode(v);
            TreeNode parent = tree.get((n - 1) / 2);
            tree.add(node);
            if (n % 2 == 1)
              parent.left = node;
            else
              parent.right = node;
            return parent.val;
          }

          public TreeNode get_root() {
            return tree.get(0);
          }

          private List<TreeNode> tree = new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(919, new Class<?>[]{Method1.CBTInserter.class, Method2.CBTInserter.class}, CASES);
    }

    private static final String CASES = "{\"id\":919,\"name\":\"CBTInserter\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"CBTInserter\",\"insert\",\"insert\",\"get_root\"],[[[1,2]],[3],[4],[]]],\"expected\":[null,1,2,[1,2,3,4]]}]}";
}
