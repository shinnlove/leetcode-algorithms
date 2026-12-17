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
 * LeetCode 938 · 二叉搜索树的范围和 / Range Sum of BST · Easy
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #462
 * https://leetcode.cn/problems/range-sum-of-bst/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0938.Range%20Sum%20of%20BST/README.md
 */
public class LT0938RangeSumOfBST {
    /**
     * 解法 1 · DFS
     * 求 BST 中落在 $[low,high]$ 的结点值和。中序遍历整棵树可行，但可用有序性剪枝：当前值已 $≤ low$ 则左子树不必看，已 $≥ high$ 则右子树不必看。递归累加落在区间内的结点。 我们设计一个函数 $dfs(root)$，表示求以 $root$ 为根的子树中，值位于范围 $[low, high]$ 之间的所有结点的值的和。那么答案就是 $dfs(root)$。 函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，返回 $0$。 - 如果 $root$ 的值 $x$ 在范围 $[low, high]$ 之间，那么函数 $dfs(root)$ 的初始答案就是 $x$，否则为 $0$。 - 如果 $x > low$，说明 $root$ 的左子树中可能有值在范围 $[low, high]$ 之间的结点，所以我们需要递归调用 $dfs(root.left)$，并将结果加到答案上。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的结点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0938.Range%20Sum%20of%20BST/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rangeSumBST(TreeNode root, int low, int high) {
                return dfs(root, low, high);
            }

            private int dfs(TreeNode root, int low, int high) {
                if (root == null) {
                    return 0;
                }
                int x = root.val;
                int ans = low <= x && x <= high ? x : 0;
                if (x > low) {
                    ans += dfs(root.left, low, high);
                }
                if (x < high) {
                    ans += dfs(root.right, low, high);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 深度优先搜索 (优化)
     * We can leverage the BST property to prune unnecessary branches. If the current node's value is greater than `high`, all values in the right subtree are also too large, so we only need to search left. Similarly, if the current value is less than `low`, we only search right. This eliminates entire subtrees that cannot contribute to the sum.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-of-bst.md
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
            public int rangeSumBST(TreeNode root, int low, int high) {
                if (root == null) return 0;

                if (root.val > high) {
                    return this.rangeSumBST(root.left, low, high);
                }
                if (root.val < low) {
                    return this.rangeSumBST(root.right, low, high);
                }

                return root.val + rangeSumBST(root.left, low, high) +
                                  rangeSumBST(root.right, low, high);
            }
        }
    }

    /**
     * 解法 3 · 迭代 深度优先搜索
     * The recursive solution can be converted to an iterative one using an explicit stack. We maintain the same pruning logic: only push children onto the stack if they might contain values in range. This avoids function call overhead while preserving the efficiency of the optimal approach.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-of-bst.md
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
            public int rangeSumBST(TreeNode root, int low, int high) {
                int res = 0;
                Stack<TreeNode> stack = new Stack<>();
                stack.push(root);

                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();
                    if (node == null) continue;

                    if (low <= node.val && node.val <= high) {
                        res += node.val;
                    }
                    if (node.val > low) {
                        stack.push(node.left);
                    }
                    if (node.val < high) {
                        stack.push(node.right);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(938, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":938,\"name\":\"rangeSumBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,5,15,3,7,null,18],7,15],\"expected\":32},{\"inputs\":[[10,5,15,3,7,13,18,1,null,6],6,10],\"expected\":23}]}";
}
