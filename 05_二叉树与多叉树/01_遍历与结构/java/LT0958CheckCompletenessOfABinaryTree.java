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
 * LeetCode 958 · 二叉树的完全性检验 / Check Completeness of a Binary Tree · Medium
 * 配套笔记  ../LT_0958_二叉树与多叉树_二叉树的完全性检验.md
 * 层序遍历与空位标记：完全二叉树在层序序列中只能先出现所有真实节点，再出现空位。一旦见到空节点，后面再遇到真实节点即不合法。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #638
 * https://leetcode.cn/problems/check-completeness-of-a-binary-tree/
 * 题解实现、深度优先搜索 (两次扫描)、深度优先搜索 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0958.Check%20Completeness%20of%20a%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-completeness-of-a-binary-tree.md
 */
public class LT0958CheckCompletenessOfABinaryTree {
    /**
     * 解法 1 · 层序检查空位之后的节点
     * 完全二叉树在层序中空结点之后不能再出现非空结点。层序入队时把空孩子也放入；一旦弹出空结点，队列里剩下的必须全空。结点不超过 $100$，一次 BFS 即可。
     * 时间 O(n)，层次遍历的辅助队列 O(w)，w 为最大层宽。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0958.Check%20Completeness%20of%20a%20Binary%20Tree/README.md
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
            public boolean isCompleteTree(TreeNode root) {
                Deque<TreeNode> q = new LinkedList<>();
                q.offer(root);
                while (q.peek() != null) {
                    TreeNode node = q.poll();
                    q.offer(node.left);
                    q.offer(node.right);
                }
                while (!q.isEmpty() && q.peek() == null) {
                    q.poll();
                }
                return q.isEmpty();
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索 (两次扫描)
     * A complete binary tree with `n` nodes has a specific property: if we number nodes starting from 0 (root) where a node at index `i` has children at 2`i`+1 and 2`i`+2, then every node's index must be less than `n`. First count all nodes, then verify that no node has an index >= `n`.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-completeness-of-a-binary-tree.md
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
            private int countNodes(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return 0;
                return 1 + countNodes(root.left) + countNodes(root.right);
            }

            private boolean dfs(TreeNode node, int index, int n) {
                // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) return true;
                if (index >= n) return false;
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(node.left, 2 * index + 1, n) && dfs(node.right, 2 * index + 2, n);
            }

            public boolean isCompleteTree(TreeNode root) {
                int n = countNodes(root);
                return dfs(root, 0, n);
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索 (优化)
     * We can verify completeness in a single DFS pass by tracking the tree's height and whether we have seen a "short" path (one that ends before the maximum depth). In a complete tree, all paths to null nodes at the deepest level must appear before any paths ending one level higher, when traversing left to right.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-completeness-of-a-binary-tree.md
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
            private int treeHgt = 0;
            private boolean nullSeen = false;

            private boolean dfs(TreeNode node, int hgt) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    if (treeHgt == 0) {
                        treeHgt = hgt;
                    } else if (hgt == treeHgt - 1) {
                        nullSeen = true;
                    } else if (hgt != treeHgt) {
                        return false;
                    }
                    return !(hgt == treeHgt && nullSeen);
                }

                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(node.left, hgt + 1) && dfs(node.right, hgt + 1);
            }

            public boolean isCompleteTree(TreeNode root) {
                return dfs(root, 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(958, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":958,\"name\":\"isCompleteTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6]],\"expected\":true},{\"inputs\":[[1,2,3,4,5,null,7]],\"expected\":false}]}";
}
