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
 * LeetCode 783 · 二叉搜索树节点最小距离 / Minimum Distance Between BST Nodes · Easy
 * 配套笔记  ../LT_0783_二叉树与多叉树_二叉搜索树节点最小距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,6,1,3]] → 1
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #624
 * https://leetcode.cn/problems/minimum-distance-between-bst-nodes/
 * 中序遍历、Morris Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0783.Minimum%20Distance%20Between%20BST%20Nodes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-distance-between-bst-nodes.md
 */
public class LT0783MinimumDistanceBetweenBSTNodes {
    /**
     * 解法 1 · 中序遍历
     * 求 BST 中任意两节点差的最小值。节点很少，但任意两点比较没有必要：中序是递增序列，最小差只可能出现在相邻中序值之间。 递归中序，记下前驱 $pre$，用当前值减它更新答案。 题目需要我们求任意两个节点值之间的最小差值，而二叉搜索树的中序遍历是一个递增序列，因此我们只需要求中序遍历中相邻两个节点值之间的最小差值即可。 我们可以使用递归的方法来实现中序遍历，过程中用一个变量 $pre$ 来保存前一个节点的值，这样我们就可以在遍历的过程中求出相邻两个节点值之间的最小差值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0783.Minimum%20Distance%20Between%20BST%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int inf = 1 << 30;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int ans = inf;
            private int pre = -inf;

            public int minDiffInBST(TreeNode root) {
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                ans = Math.min(ans, root.val - pre);
                // 4. 样例 1 中，观察本行执行后 pre 的变化（节选）  1 → 2 → 3 → 4。
                pre = root.val;
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · Morris Traversal
     * Morris traversal allows us to perform inorder traversal without using a stack or recursion, achieving O(1) extra space. The idea is to temporarily modify the tree by creating links from predecessor nodes back to their successors, allowing us to navigate the tree without additional memory. We traverse the tree, comparing consecutive values as before.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-distance-between-bst-nodes.md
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
            public int minDiffInBST(TreeNode root) {
                int prevVal = Integer.MAX_VALUE, res = Integer.MAX_VALUE;
                TreeNode cur = root;

                while (cur != null) {
                    if (cur.left == null) {
                        if (prevVal != Integer.MAX_VALUE) {
                            // 1. res 是滚动维护的历史最小值。新候选 cur.val - prevVal 不能改进时保留原值。
                            res = Math.min(res, cur.val - prevVal);
                        }
                        prevVal = cur.val;
                        cur = cur.right;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 prev 的变化（节选）  树节点(2) → 树节点(1) → 树节点(1) → 树节点(2)。
                        TreeNode prev = cur.left;
                        while (prev.right != null && prev.right != cur) {
                            prev = prev.right;
                        }

                        if (prev.right == null) {
                            prev.right = cur;
                            cur = cur.left;
                        } else {
                            prev.right = null;
                            if (prevVal != Integer.MAX_VALUE) {
                                res = Math.min(res, cur.val - prevVal);
                            }
                            prevVal = cur.val;
                            cur = cur.right;
                        }
                    }
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 枚举所有候选 (深度优先搜索)
     * The most straightforward approach is to compare every pair of nodes in the tree. For each node, we traverse the entire tree to find the minimum absolute difference between this node's value and any other node's value. While simple to understand, this approach doesn't leverage the BST property and results in redundant comparisons.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-distance-between-bst-nodes.md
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
            public int minDiffInBST(TreeNode root) {
                return dfs(root, root);
            }

            private int dfs(TreeNode root, TreeNode node) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return Integer.MAX_VALUE;
                }
                int res = dfs1(root, node);
                // 2. res 是滚动维护的历史最小值。新候选 dfs(root, node.left) 不能改进时保留原值。
                res = Math.min(res, dfs(root, node.left));
                res = Math.min(res, dfs(root, node.right));
                return res;
            }

            private int dfs1(TreeNode root, TreeNode node) {
                // 3. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return Integer.MAX_VALUE;
                }
                int res = Integer.MAX_VALUE;
                if (root != node) {
                    // 4. 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 3 → 1 → 2。
                    res = Math.abs(root.val - node.val);
                }
                res = Math.min(res, dfs1(root.left, node));
                res = Math.min(res, dfs1(root.right, node));
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(783, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":783,\"name\":\"minDiffInBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,6,1,3]],\"expected\":1},{\"inputs\":[[1,0,48,null,null,12,49]],\"expected\":1}]}";
}
