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
 * LeetCode 236 · 二叉树的最近公共祖先 / Lowest Common Ancestor of a Binary Tree · Medium
 * 配套笔记  ../LT_0236_二叉树与多叉树_二叉树的最近公共祖先.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,1] → 3
 * 自测  允许节点成为它自己的祖先。如果一个目标位于另一个目标的子树中，答案就是较高的那个。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #39
 * https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/
 * 后序汇总左右子树的命中节点、建立父指针并比较祖先链、保存根到两个目标的路径
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0236.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
 */
public class LT0236LowestCommonAncestorOfABinaryTree {
    /**
     * 解法 1 · 后序汇总左右子树的命中节点
     * 普通二叉树没有有序性，不能按值决定方向。LCA 是同时覆盖 $p$ 与 $q$ 的最深结点。 后序递归：子树中找到目标则上送该结点；左右都非空则当前根为 LCA，否则上送非空一侧。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0236.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree/README.md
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
            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || root == p || root == q) {
                    return root;
                }
                var left = lowestCommonAncestor(root.left, p, q);
                var right = lowestCommonAncestor(root.right, p, q);
                if (left != null && right != null) {
                    return root;
                }
                return left == null ? right : left;
            }
        }
    }

    /**
     * 解法 2 · 建立父指针并比较祖先链
     * Instead of recursion, we can use BFS to build a parent pointer map for each node. Once we have parent pointers, we trace the path from `p` to the root and store all ancestors. Then we trace from `q` upward until we hit a node that's already in `p`'s ancestor set. That node is the LCA.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
     */
    public static class Method2 {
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
            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return null;
                Map<TreeNode, TreeNode> parent = new HashMap<>();
                Queue<TreeNode> queue = new LinkedList<>();
                parent.put(root, null);
                queue.add(root);
                while (!parent.containsKey(p) || !parent.containsKey(q)) {
                    TreeNode node = queue.poll();
                    if (node.left != null) {
                        parent.put(node.left, node);
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        parent.put(node.right, node);
                        queue.add(node.right);
                    }
                }

                Set<TreeNode> ancestors = new HashSet<>();
                while (p != null) {
                    // 2. 样例 1 中，观察本行执行后 ancestors 的变化（节选）  [树节点(5)] → [树节点(5),树节点(3)]。
                    ancestors.add(p);
                    p = parent.get(p);
                }
                while (!ancestors.contains(q)) {
                    q = parent.get(q);
                }
                return q;
            }
        }
    }

    /**
     * 解法 3 · 保存根到两个目标的路径
     * The lowest common ancestor (LCA) is the deepest node that has both `p` and `q` as descendants. We traverse the tree and track whether each subtree contains `p`, `q`, or both. The first node where we find both targets in its subtree (including itself) is the LCA. Once found, we can stop searching.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
     */
    public static class Method3 {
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
            private TreeNode lca = null;

            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                lca = null;
                dfs(root, p, q);
                return lca;
            }

            private boolean[] dfs(TreeNode node, TreeNode p, TreeNode q) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null || lca != null) {
                    return new boolean[]{false, false};
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                boolean[] left = dfs(node.left, p, q);
                boolean[] right = dfs(node.right, p, q);
                // 3. 样例 1 中，观察本行执行后 foundP 的变化（节选）  false → false → false → false。
                boolean foundP = left[0] || right[0] || node == p;
                boolean foundQ = left[1] || right[1] || node == q;
                if (foundP && foundQ && lca == null) {
                    lca = node;
                }
                return new boolean[]{foundP, foundQ};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(236, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":236,\"name\":\"lowestCommonAncestor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,1],\"expected\":3},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,4],\"expected\":5},{\"inputs\":[[1,2],1,2],\"expected\":1}]}";
}
