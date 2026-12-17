package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;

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
 * LeetCode 669 · 修剪二叉搜索树 / Trim a Binary Search Tree · Medium
 * 配套笔记  ../LT_0669_二叉树与多叉树_修剪二叉搜索树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,2],1,2] → [1,null,2]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1200
 * https://leetcode.cn/problems/trim-a-binary-search-tree/
 * 递归、迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0669.Trim%20a%20Binary%20Search%20Tree/README.md
 */
public class LT0669TrimABinarySearchTree {
    /**
     * 解法 1 · 递归
     * BST 中删掉不在 $[low,high]$ 的节点并保持 BST。因有序，整棵左/右子树可一次性丢弃。 根偏大则答案全在左子树，偏小则全在右；落在区间内则递归修剪左右并接回。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0669.Trim%20a%20Binary%20Search%20Tree/README.md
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
            public TreeNode trimBST(TreeNode root, int low, int high) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return root;
                }
                if (root.val > high) {
                    return trimBST(root.left, low, high);
                }
                if (root.val < low) {
                    return trimBST(root.right, low, high);
                }
                root.left = trimBST(root.left, low, high);
                root.right = trimBST(root.right, low, high);
                return root;
            }
        }
    }

    /**
     * 解法 2 · 迭代
     * 递归最坏线性栈。先把根沿 BST 滑到区间内，再分别沿左右链：过小的左孩子用其右子替换，过大的右孩子用其左子替换，额外空间为常数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0669.Trim%20a%20Binary%20Search%20Tree/README.md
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
            public TreeNode trimBST(TreeNode root, int low, int high) {
                while (root != null && (root.val < low || root.val > high)) {
                    root = root.val < low ? root.right : root.left;
                }
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                TreeNode node = root;
                while (node.left != null) {
                    if (node.left.val < low) {
                        node.left = node.left.right;
                    } else {
                        node = node.left;
                    }
                }
                node = root;
                while (node.right != null) {
                    if (node.right.val > high) {
                        node.right = node.right.left;
                    } else {
                        node = node.right;
                    }
                }
                return root;
            }
        }
    }


    /**
     * 解法 3 · 迭代 深度优先搜索
     * We can avoid recursion by using a stack. The idea remains the same: nodes outside the range need to be replaced by their valid children. We first find a valid root, then process the tree using the stack, fixing any out-of-range children by replacing them with their appropriate grandchildren.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/trim-a-binary-search-tree.md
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
            public TreeNode trimBST(TreeNode root, int low, int high) {
                while (root != null && (root.val < low || root.val > high)) {
                    root = (root.val < low) ? root.right : root.left;
                }

                Stack<TreeNode> stack = new Stack<>();
                stack.push(root);

                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();
                    // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                    if (node == null) continue;

                    // 2. 样例 1 中，观察本行执行后 leftOut 的变化（节选）  true → false → false。
                    boolean leftOut = (node.left != null && node.left.val < low);
                    boolean rightOut = (node.right != null && node.right.val > high);

                    if (leftOut) node.left = node.left.right;
                    if (rightOut) node.right = node.right.left;

                    if (leftOut || rightOut) {
                        stack.push(node);
                    } else {
                        if (node.left != null) stack.push(node.left);
                        if (node.right != null) stack.push(node.right);
                    }
                }

                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(669, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":669,\"name\":\"trimBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,2],1,2],\"expected\":[1,null,2]},{\"inputs\":[[3,0,4,null,2,null,null,1],1,3],\"expected\":[3,2,null,1]}]}";
}
