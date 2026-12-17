package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.Queue;
import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;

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
 * LeetCode 2415 · 反转二叉树的奇数层 / Reverse Odd Levels of Binary Tree · Medium
 * 配套笔记  ../LT_2415_二叉树与多叉树_反转二叉树的奇数层.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,8,13,21,34]] → [2,5,3,8,13,21,34]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1897
 * https://leetcode.cn/problems/reverse-odd-levels-of-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
 */
public class LT2415ReverseOddLevelsOfBinaryTree {
    /**
     * 解法 1 · BFS
     * 完美二叉树层内节点连续，反转奇数层只需交换该层从两端向中间的节点值。层序遍历自然按层给出节点序列，不必改指针。 用队列 BFS：层号为奇数时在队列两端交换 $val$，再把下一层子女入队。时间与节点数线性。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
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
            public TreeNode reverseOddLevels(TreeNode root) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                for (int i = 0; !q.isEmpty(); ++i) {
                    List<TreeNode> t = new ArrayList<>();
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        var node = q.poll();
                        if (i % 2 == 1) {
                            t.add(node);
                        }
                        if (node.left != null) {
                            // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(3)] → [树节点(5),树节点(8)] → [树节点(8),树节点(13),树节点(21)]。
                            q.offer(node.left);
                            q.offer(node.right);
                        }
                    }
                    for (int l = 0, r = t.size() - 1; l < r; ++l, --r) {
                        var x = t.get(l).val;
                        t.get(l).val = t.get(r).val;
                        t.get(r).val = x;
                    }
                }
                return root;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode reverseOddLevels(TreeNode root) {
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, root.right, true);
            return root;
          }

          private void dfs(TreeNode left, TreeNode right, boolean isOddLevel) {
            // 2. 处理 left 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (left == null)
              return;
            if (isOddLevel) {
              final int val = left.val;
              left.val = right.val;
              right.val = val;
            }
            dfs(left.left, right.right, !isOddLevel);
            dfs(left.right, right.left, !isOddLevel);
          }
        }
    }


    /**
     * 解法 3 · 队列
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2415_reverse_odd_levels_of_binary_tree/Solution.java
     */
    public static class Method3 {
        /*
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
            private List<Integer> list = new ArrayList<>();

            public TreeNode reverseOddLevels(TreeNode root) {
                solve(root);
                return enrich(list, 0);
            }

            private TreeNode enrich(List<Integer> list, int i) {
                TreeNode root = null;
                // 1. 边界自测  令 i 恰好等于 list.size()，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i < list.size()) {
                    root = new TreeNode(list.get(i));
                    root.left = enrich(list, 2 * i + 1);
                    root.right = enrich(list, 2 * i + 2);
                }
                return root;
            }

            private void solve(TreeNode root) {
                Queue<TreeNode> q = new LinkedList<>();
                q.add(root);
                int level = 0;
                while (!q.isEmpty()) {
                    // 2. 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2 → 4。
                    int size = q.size();
                    List<Integer> res = new ArrayList<>();
                    for (int i = 0; i < size; i++) {
                        TreeNode cur = q.remove();
                        res.add(cur.val);
                        if (cur.left != null) {
                            q.add(cur.left);
                        }
                        if (cur.right != null) {
                            q.add(cur.right);
                        }
                    }
                    if (level % 2 != 0) {
                        for (int i = res.size() - 1; i >= 0; i--) {
                            list.add(res.get(i));
                        }
                    } else {
                        list.addAll(res);
                    }
                    level++;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2415, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2415,\"name\":\"reverseOddLevels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,8,13,21,34]],\"expected\":[2,5,3,8,13,21,34]},{\"inputs\":[[7,13,11]],\"expected\":[7,11,13]},{\"inputs\":[[0,1,2,0,0,0,0,1,1,1,1,2,2,2,2]],\"expected\":[0,2,1,0,0,0,0,2,2,2,2,1,1,1,1]}]}";
}
