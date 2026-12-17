package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 543 · 二叉树的直径 / Diameter of Binary Tree · Easy
 * 配套笔记  ../LT_0543_二叉树与多叉树_二叉树的直径.md
 * 向上返回高度，答案使用左右高度之和。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 3
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #94
 * https://leetcode.cn/problems/diameter-of-binary-tree/
 * 枚举 + DFS、枚举所有候选、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0543.Diameter%20of%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-diameter.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/543.%20Diameter%20of%20Binary%20Tree
 */
public class LT0543DiameterOfBinaryTree {
    /**
     * 解法 1 · 枚举 + DFS
     * 直径是任意两点路径的最长边数。枚举所有点对再求路径不现实。任一直径必经过某节点，等于该节点左右子树高度之和。 DFS 返回子树高度，并在回溯时用 $l+r$ 更新全局答案，同时向父节点返回 $1+max(l,r)$。每个节点只访问一次，高度与直径一起算出。 我们可以枚举二叉树的每个节点，以该节点为根节点，计算其左右子树的最大深度 $l$ 和 $r$，则该节点的直径为 $l + r$。取所有节点的直径的最大值即为二叉树的直径。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0543.Diameter%20of%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;

            public int diameterOfBinaryTree(TreeNode root) {
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int l = dfs(root.left);
                int r = dfs(root.right);
                // 3. ans 是滚动维护的历史最大值。新候选 l + r 不能改进时保留原值。
                ans = Math.max(ans, l + r);
                return 1 + Math.max(l, r);
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * For any node in a tree, the longest path that goes through it is: - height of left subtree + height of right subtree So to find the tree’s diameter, we check this value for every node. We also compare it with the best diameter found in the left and right subtrees.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-diameter.md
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
            public int diameterOfBinaryTree(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }

                // 2. 样例 1 中，观察本行执行后 leftHeight 的变化（节选）  2 → 1 → 0 → 0。
                int leftHeight = maxHeight(root.left);
                int rightHeight = maxHeight(root.right);
                int diameter = leftHeight + rightHeight;
                int sub = Math.max(diameterOfBinaryTree(root.left),
                                   diameterOfBinaryTree(root.right));
                return Math.max(diameter, sub);
            }

            public int maxHeight(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                return 1 + Math.max(maxHeight(root.left), maxHeight(root.right));
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/543.%20Diameter%20of%20Binary%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public int diameterOfBinaryTree(TreeNode root) {
            maxDepth(root);
            return ans;
          }

          private int ans = 0;

          int maxDepth(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return 0;

            final int l = maxDepth(root.left);
            final int r = maxDepth(root.right);
            // 2. ans 是滚动维护的历史最大值。新候选 l + r 不能改进时保留原值。
            ans = Math.max(ans, l + r);
            return 1 + Math.max(l, r);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(543, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":543,\"name\":\"diameterOfBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":3},{\"inputs\":[[1,2]],\"expected\":1}]}";
}
