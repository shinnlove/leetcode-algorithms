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
 * LeetCode 617 · 合并二叉树 / Merge Two Binary Trees · Easy
 * 配套笔记  ../LT_0617_二叉树与多叉树_合并二叉树.md
 * 递归：对应节点相加，缺的一侧整棵保留。结构与递归定义一致。   一侧为空则返回另一侧；否则新建节点，值为两节点之和，再递归合并左右子树。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,5],[2,1,3,null,4,null,7]] → [3,4,5,5,4,null,7]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #555
 * https://leetcode.cn/problems/merge-two-binary-trees/
 * 递归、深度优先搜索 (Creating New Tree)、深度优先搜索 (In Place)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0617.Merge%20Two%20Binary%20Trees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-two-binary-trees.md
 */
public class LT0617MergeTwoBinaryTrees {
    /**
     * 解法 1 · 递归
     * 对应节点相加，缺的一侧整棵保留。结构与递归定义一致。 一侧为空则返回另一侧；否则新建节点，值为两节点之和，再递归合并左右子树。 递归合并两棵树的节点。 - 如果其中一棵树的当前节点为空，则返回另一棵树的当前节点作为合并后节点。 - 如果两棵树的当前节点都不为空，则将它们的值相加作为合并后节点的新值，然后递归合并它们的左右子节点。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是两棵树的节点数的最小值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0617.Merge%20Two%20Binary%20Trees/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
                // 1. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root1 == null) {
                    return root2;
                }
                // 2. 处理 root2 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root2 == null) {
                    return root1;
                }
                // 3. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(4) → 树节点(5)。
                TreeNode node = new TreeNode(root1.val + root2.val);
                node.left = mergeTrees(root1.left, root2.left);
                node.right = mergeTrees(root1.right, root2.right);
                return node;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索 (Creating New Tree)
     * To merge two trees, we traverse both trees simultaneously. At each position, if both trees have a node, we create a new node with the sum of their values. If only one tree has a node at a position, we use that node's value. We recursively build the left and right subtrees the same way. This approach creates an entirely new tree without modifying the inputs.
     * 时间: O(m + n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-two-binary-trees.md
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
            public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
                // 1. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root1 == null && root2 == null) {
                    return null;
                }

                // 2. 样例 1 中，观察本行执行后 v1 的变化（节选）  1 → 3 → 5 → 0。
                int v1 = (root1 != null) ? root1.val : 0;
                int v2 = (root2 != null) ? root2.val : 0;
                TreeNode root = new TreeNode(v1 + v2);

                root.left = mergeTrees(
                    (root1 != null) ? root1.left : null, (root2 != null) ? root2.left : null
                );
                root.right = mergeTrees(
                    (root1 != null) ? root1.right : null, (root2 != null) ? root2.right : null
                );

                return root;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索 (In Place)
     * Instead of creating new nodes, we can modify the first tree in place. If one tree is missing at a position, we simply return the other tree's subtree. If both exist, we add the second tree's value to the first tree's node and recursively merge the children. This saves memory by reusing existing nodes.
     * 时间: O(min(m, n)) 空间: O(min(m, n)) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-two-binary-trees.md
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
            public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
                // 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root1 == null) return root2;
                if (root2 == null) return root1;

                root1.val += root2.val;
                root1.left = mergeTrees(root1.left, root2.left);
                root1.right = mergeTrees(root1.right, root2.right);
                return root1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(617, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":617,\"name\":\"mergeTrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,5],[2,1,3,null,4,null,7]],\"expected\":[3,4,5,5,4,null,7]},{\"inputs\":[[1],[1,2]],\"expected\":[2,2]}]}";
}
