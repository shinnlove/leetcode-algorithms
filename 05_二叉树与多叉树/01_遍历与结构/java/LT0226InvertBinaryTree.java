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
 * LeetCode 226 · 翻转二叉树 / Invert Binary Tree · Easy
 * 配套笔记  ../LT_0226_二叉树与多叉树_翻转二叉树.md
 * 递归交换左右子树。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,7,1,3,6,9]] → [4,7,2,9,6,3,1]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #120
 * https://leetcode.cn/problems/invert-binary-tree/
 * 递归、广度优先搜索、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0226.Invert%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/invert-a-binary-tree.md
 */
public class LT0226InvertBinaryTree {
    /**
     * 解法 1 · 递归
     * 翻转整棵树即交换每个结点的左右孩子，并对其子树做同样操作。树规模允许一次递归遍历。 先递归翻转左右子树，再交换两棵子树的根指针。 我们首先判断 $root$ 是否为空，若为空则直接返回 $null$。然后递归地对树的左右子树进行翻转，将翻转后的右子树作为新的左子树，将翻转后的左子树作为新的右子树，返回 $root$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0226.Invert%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode invertTree(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  null → 树节点(1) → null → 树节点(2)。
                TreeNode l = invertTree(root.left);
                TreeNode r = invertTree(root.right);
                root.left = r;
                root.right = l;
                return root;
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/invert-a-binary-tree.md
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
            public TreeNode invertTree(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                Queue<TreeNode> queue = new LinkedList<>();
                queue.offer(root);
                while (!queue.isEmpty()) {
                    TreeNode node = queue.poll();
                    TreeNode temp = node.left;
                    node.left = node.right;
                    node.right = temp;
                    if (node.left != null) {
                        // 2. 样例 1 中，观察本行执行后 queue 的变化（节选）  [树节点(7)] → [树节点(2),树节点(9)] → [树节点(9),树节点(6),树节点(3)]。
                        queue.offer(node.left);
                    }
                    if (node.right != null) {
                        queue.offer(node.right);
                    }
                }
                return root;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/invert-a-binary-tree.md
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
            public TreeNode invertTree(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return null;

                TreeNode temp = root.left;
                root.left = root.right;
                root.right = temp;

                invertTree(root.left);
                invertTree(root.right);

                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(226, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":226,\"name\":\"invertTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,7,1,3,6,9]],\"expected\":[4,7,2,9,6,3,1]},{\"inputs\":[[2,1,3]],\"expected\":[2,3,1]},{\"inputs\":[[]],\"expected\":[]}]}";
}
