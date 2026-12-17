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
 * LeetCode 110 · 平衡二叉树 / Balanced Binary Tree · Easy
 * 配套笔记  ../LT_0110_二叉树与多叉树_平衡二叉树.md
 * 后序同时返回高度和失衡信号。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #276
 * https://leetcode.cn/problems/balanced-binary-tree/
 * 自底向上的递归、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0110.Balanced%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
 */
public class LT0110BalancedBinaryTree {
    /**
     * 解法 1 · 自底向上的递归
     * 若对每个节点单独再算一遍左右高度，同一子树会被重复访问，最坏 $O(n^2)$； $n ≤ 5000$ 偏紧。 平衡性可以由高度顺便判定：自底向上返回高度，若某棵子树已不平衡则向上传递失败标记。一次后序遍历即可同时得到高度与是否平衡。 定义函数 $height(root)$ 计算二叉树的高度，处理逻辑如下： - 如果二叉树 $root$ 为空，返回 $0$。 - 否则，递归计算左右子树的高度，分别为 $l$ 和 $r$。如果 $l$ 或 $r$ 为 $-1$，或者 $l$ 和 $r$ 的差的绝对值大于 $1$，则返回 $-1$，否则返回 $max(l, r) + 1$。 那么，如果函数 $height(root)$ 返回的是 $-1$，则说明二叉树 $root$ 不是平衡二叉树，否则是平衡二叉树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0110.Balanced%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isBalanced(TreeNode root) {
                return height(root) >= 0;
            }

            private int height(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 0 → 1。
                int l = height(root.left);
                int r = height(root.right);
                if (l == -1 || r == -1 || Math.abs(l - r) > 1) {
                    return -1;
                }
                return 1 + Math.max(l, r);
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * The brute-force solution wastes time by repeatedly recomputing subtree heights. We fix this by doing one DFS that returns two things at once for every node: 1. Is the subtree balanced? (`True`/`False`) 2. What is its height? This way, each subtree is processed only once. If at any node the height difference > 1, we mark it as unbalanced and stop worrying about deeper levels.
     * 时间: O(n) 空间: O(h)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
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

            public boolean isBalanced(TreeNode root) {
                return dfs(root)[0] == 1;
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[]{1, 0};
                }

                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int[] left = dfs(root.left);
                int[] right = dfs(root.right);

                boolean balanced = (left[0] == 1 && right[0] == 1) &&
                                    (Math.abs(left[1] - right[1]) <= 1);
                // 3. 样例 1 中，观察本行执行后 height 的变化（节选）  1 → 1 → 1 → 2。
                int height = 1 + Math.max(left[1], right[1]);

                return new int[]{balanced ? 1 : 0, height};
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * The recursive DFS solution computes height and balance in one postorder traversal. This iterative version does the same thing, but simulates recursion using a stack. The idea: - We must visit each node after its children (postorder). - Once both children of a node are processed, we already know their heights. - Then we: 1. Check if the height difference ≤ `1` 2. Save the node's height (`1 + max(left, right)`) If any node is…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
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
            public boolean isBalanced(TreeNode root) {
                Stack<TreeNode> stack = new Stack<>();
                TreeNode node = root, last = null;
                Map<TreeNode, Integer> depths = new HashMap<>();

                while (!stack.isEmpty() || node != null) {
                    if (node != null) {
                        // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [树节点(3)] → [树节点(3),树节点(9)] → [树节点(3),树节点(20)] → [树节点(3),树节点(20),树节点(15)]。
                        stack.push(node);
                        node = node.left;
                    } else {
                        node = stack.peek();
                        if (node.right == null || last == node.right) {
                            stack.pop();
                            // 2. 查 depths 时，键 node.left 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                            int left = depths.getOrDefault(node.left, 0);
                            int right = depths.getOrDefault(node.right, 0);
                            if (Math.abs(left - right) > 1) return false;
                            depths.put(node, 1 + Math.max(left, right));
                            last = node;
                            node = null;
                        } else {
                            node = node.right;
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(110, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":110,\"name\":\"isBalanced\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":true},{\"inputs\":[[1,2,2,3,3,null,null,4,4]],\"expected\":false},{\"inputs\":[[]],\"expected\":true},{\"inputs\":[[]],\"expected\":true},{\"inputs\":[[1]],\"expected\":true},{\"inputs\":[[1,2,null,3]],\"expected\":false},{\"inputs\":[[1,2,3]],\"expected\":true}]}";
}
