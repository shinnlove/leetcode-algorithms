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
 * LeetCode 563 · 二叉树的坡度 / Binary Tree Tilt · Easy
 * 配套笔记  ../LT_0563_二叉树与多叉树_二叉树的坡度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1396
 * https://leetcode.cn/problems/binary-tree-tilt/
 * 递归、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
 */
public class LT0563BinaryTreeTilt {
    /**
     * 解法 1 · 递归
     * 坡度是左右子树节点和之差的绝对值，整棵树的坡度是各节点坡度之和。每个节点都需要两棵子树的和，适合后序。 DFS 返回子树节点和，回溯时把 $|l-r|$ 加进答案，并向上返回 $l+r+val$。一次遍历同时求出所有坡度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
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
            private int ans;

            public int findTilt(TreeNode root) {
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int l = dfs(root.left), r = dfs(root.right);
                ans += Math.abs(l - r);
                return l + r + root.val;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
     */
    public static class Method2 {
        public static class Solution {
          public int findTilt(TreeNode root) {
            sum(root);
            return ans;
          }

          private int ans = 0;

          private int sum(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return 0;

            final int l = sum(root.left);
            final int r = sum(root.right);
            // 2. 本轮对 ans 的贡献是 Math.abs(l - r)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += Math.abs(l - r);
            return root.val + l + r;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(563, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":563,\"name\":\"findTilt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":1},{\"inputs\":[[4,2,9,3,5,null,7]],\"expected\":15},{\"inputs\":[[21,7,14,1,1,2,2,3,3]],\"expected\":9}]}";
}
