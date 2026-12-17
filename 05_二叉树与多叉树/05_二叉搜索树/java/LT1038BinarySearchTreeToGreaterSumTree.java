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
 * LeetCode 1038 · 从二叉搜索树到更大和树 / Binary Search Tree to Greater Sum Tree · Medium
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1092
 * https://leetcode.cn/problems/binary-search-tree-to-greater-sum-tree/
 * 递归、Morris 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
 */
public class LT1038BinarySearchTreeToGreaterSumTree {
    /**
     * 解法 1 · 递归
     * 每个节点应换成不小于它的所有键之和。BST 的反序中序（右、根、左）恰按键从大到小访问，沿途累加即可就地改写。 $n≤ 100$，递归深度可接受。 先递归右子树，把当前值加入总和 $s$ 并写回，再递归左子树。 一遍遍历完成转换。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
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
            private int s;

            public TreeNode bstToGst(TreeNode root) {
                dfs(root);
                return root;
            }

            private void dfs(TreeNode root) {
                if (root == null) {
                    return;
                }
                dfs(root.right);
                s += root.val;
                root.val = s;
                dfs(root.left);
            }
        }
    }

    /**
     * 解法 2 · Morris 遍历
     * 递归栈随树高增长，进阶希望额外空间 $O(1)$。Morris 遍历用空的右子树最左指针暂存后继，可在不使用栈的情况下完成同一「右根左」顺序。 当前节点无右子则结算并走向左；有右子则找到后继：尚未穿线则先穿到自己再向右，已穿线则结算、拆线并走向左。累加规则与方法一相同。
     * Morris 遍历无需使用栈，时间复杂度 O(n)，空间复杂度为 O(1)。核心思想是：
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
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
            public TreeNode bstToGst(TreeNode root) {
                int s = 0;
                TreeNode node = root;
                while (root != null) {
                    if (root.right == null) {
                        s += root.val;
                        root.val = s;
                        root = root.left;
                    } else {
                        TreeNode next = root.right;
                        while (next.left != null && next.left != root) {
                            next = next.left;
                        }
                        if (next.left == null) {
                            next.left = root;
                            root = root.right;
                        } else {
                            s += root.val;
                            root.val = s;
                            next.left = null;
                            root = root.left;
                        }
                    }
                }
                return node;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1038, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1038,\"name\":\"bstToGst\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]],\"expected\":[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]},{\"inputs\":[[0,null,1]],\"expected\":[1,null,1]}]}";
}
