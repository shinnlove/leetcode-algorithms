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
 * LeetCode 897 · 递增顺序搜索树 / Increasing Order Search Tree · Easy
 * 配套笔记  ../LT_0897_二叉树与多叉树_递增顺序搜索树.md
 * 手算样例 2（参数列表 → 参考结果）  [[5,1,7]] → [1,null,5,null,7]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1322
 * https://leetcode.cn/problems/increasing-order-search-tree/
 * DFS 中序遍历、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0897.Increasing%20Order%20Search%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/897.%20Increasing%20Order%20Search%20Tree
 */
public class LT0897IncreasingOrderSearchTree {
    /**
     * 解法 1 · DFS 中序遍历
     * 把二叉搜索树展成只有右孩子的递增链。中序恰好是递增序，结点至多 $100$ 个，中序时改指针即可，不必先收集再重建。 哑结点接在链头，访问到一个结点就接到 $prev$ 右侧并清空左孩子，再继续中序。最后返回哑结点的右孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0897.Increasing%20Order%20Search%20Tree/README.md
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
            private TreeNode prev;
            public TreeNode increasingBST(TreeNode root) {
                TreeNode dummy = new TreeNode(0, null, root);
                prev = dummy;
                dfs(root);
                return dummy.right;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                prev.right = root;
                root.left = null;
                prev = root;
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/897.%20Increasing%20Order%20Search%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode increasingBST(TreeNode root) {
            return increasingBST(root, null);
          }

          private TreeNode increasingBST(TreeNode root, TreeNode tail) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return tail;

            // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  树节点(1) → 树节点(1) → 树节点(1) → 树节点(4)。
            TreeNode ans = increasingBST(root.left, root);
            root.left = null;
            root.right = increasingBST(root.right, tail);
            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(897, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":897,\"name\":\"increasingBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,3,6,2,4,null,8,1,null,null,null,7,9]],\"expected\":[1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]},{\"inputs\":[[5,1,7]],\"expected\":[1,null,5,null,7]}]}";
}
