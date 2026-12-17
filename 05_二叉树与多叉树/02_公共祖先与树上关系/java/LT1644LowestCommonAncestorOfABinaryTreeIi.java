package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 1644 · 二叉树的最近公共祖先 II / Lowest Common Ancestor of a Binary Tree II · Medium
 * 配套笔记  ../LT_1644_二叉树与多叉树_二叉树的最近公共祖先_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,1] → 3
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1517
 * https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-ii/
 * 递归（后序遍历）、Two variables
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1644.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1644.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II
 */
public class LT1644LowestCommonAncestorOfABinaryTreeIi {
    /**
     * 解法 1 · 递归（后序遍历）
     * 与普通 LCA 不同， $p$ 或 $q$ 可能不在树中，必须确认两者都出现才能返回祖先，否则返回空。 后序递归汇报子树是否包含目标：左右都包含，或一侧包含且当前结点本身是另一目标，则当前即为 LCA。 函数返回布尔「子树是否命中」，真正的答案写在外部变量 $ans$，避免把「找到一个点」误当成祖先。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1644.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            private TreeNode ans;

            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                dfs(root, p, q);
                return ans;
            }

            private boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return false;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                boolean l = dfs(root.left, p, q);
                boolean r = dfs(root.right, p, q);
                if (l && r) {
                    ans = root;
                }
                if ((l || r) && (root.val == p.val || root.val == q.val)) {
                    ans = root;
                }
                return l || r || root.val == p.val || root.val == q.val;
            }
        }
    }

    /**
     * 解法 2 · Two variables
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1644.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            TreeNode ans = getLCA(root, p, q);
            if (ans == p) // Search q in the subtree rooted at p.
              return getLCA(p, q, q) == null ? null : ans;
            if (ans == q) // Search p in the subtree rooted at q.
              return getLCA(q, p, p) == null ? null : ans;
            return ans; // (ans != p && ans != q) || ans == null
          }

          private TreeNode getLCA(TreeNode root, TreeNode p, TreeNode q) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null || root == p || root == q)
              return root;
            TreeNode left = getLCA(root.left, p, q);
            TreeNode right = getLCA(root.right, p, q);
            if (left != null && right != null)
              return root;
            return left == null ? right : left;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1644, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1644,\"name\":\"lowestCommonAncestor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,1],\"expected\":3},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,4],\"expected\":5},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,10],\"expected\":null}]}";
}
