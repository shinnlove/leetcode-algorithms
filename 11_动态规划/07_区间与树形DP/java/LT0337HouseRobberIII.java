package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 337 · 打家劫舍 III / House Robber III · Medium
 * 配套笔记  ../LT_0337_动态规划_打家劫舍_III.md
 * 每个节点同时返回选与不选两个状态。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,3,null,3,null,1]] → 7
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #327
 * https://leetcode.cn/problems/house-robber-iii/
 * 树形 DP、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0337.House%20Robber%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-iii.md
 */
public class LT0337HouseRobberIII {
    /**
     * 解法 1 · 树形 DP
     * 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。 后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。 我们定义一个函数 $dfs(root)$，表示偷取以 $root$ 为根的二叉树的最大金额。该函数返回一个二元组 $(a, b)$，其中 $a$ 表示偷取 $root$ 节点时能得到的最大金额，而 $b$ 表示不偷取 $root$ 节点时能得到的最大金额。 函数 $dfs(root)$ 的计算过程如下： 如果 $root$ 为空，那么显然有 $dfs(root) = (0, 0)$。 否则，我们首先计算出左右子节点的结果，即 $dfs(root.left)$ 和 $dfs(root.right)$，这样就得到了两对值 $(l_a, l_b)$ 以及 $(r_a, r_b)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0337.House%20Robber%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rob(TreeNode root) {
                // 树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。 后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。
                int[] ans = dfs(root);
                return Math.max(ans[0], ans[1]);
            }

            private int[] dfs(TreeNode root) {
                if (root == null) {
                    return new int[2];
                }
                int[] l = dfs(root.left);
                int[] r = dfs(root.right);
                return new int[] {root.val + l[1] + r[1], Math.max(l[0], l[1]) + Math.max(r[0], r[1])};
            }
        }
    }

    /**
     * 解法 2 · 递归
     * This is a tree version of the classic house robber problem. At each node, we have two choices: rob it or skip it. If we rob the current node, we cannot rob its immediate children, so we must skip to the grandchildren. If we skip the current node, we can consider robbing its children. We take the maximum of these two options.
     * 时间: O(2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-iii.md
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
            public int rob(TreeNode root) {
                if (root == null) {
                    return 0;
                }

                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 3 → 1 → 2。
                int res = root.val;
                if (root.left != null) {
                    res += rob(root.left.left) + rob(root.left.right);
                }
                if (root.right != null) {
                    res += rob(root.right.left) + rob(root.right.right);
                }

                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, rob(root.left) + rob(root.right));
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(337, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":337,\"name\":\"rob\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3,null,3,null,1]],\"expected\":7},{\"inputs\":[[3,4,5,1,3,null,1]],\"expected\":9}]}";
}
