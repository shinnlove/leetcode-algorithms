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
 * 配套笔记  ../LT_1038_二叉树与多叉树_从二叉搜索树到更大和树.md
 * 手算样例 2（参数列表 → 参考结果）  [[0,null,1]] → [1,null,1]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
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
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
                s += root.val;
                root.val = s;
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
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
                        // 1. 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += root.val;
                        root.val = s;
                        root = root.left;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 next 的变化（节选）  树节点(6) → 树节点(7) → 树节点(8) → 树节点(8)。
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
