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
 * LeetCode 333 · 最大二叉搜索子树 / Largest BST Subtree · Medium
 * 配套笔记  ../LT_0333_二叉树与多叉树_最大二叉搜索子树.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,5,15,1,8,null,7]] → 3
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1756
 * https://leetcode.cn/problems/largest-bst-subtree/
 * 题解实现、Pre-Order Traversal、Pre-Order Traversal Optimized
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0333.Largest%20BST%20Subtree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-bst-subtree.md
 */
public class LT0333LargestBstSubtree {
    /**
     * 解法 1 · 后序汇总最大 BST 信息
     * 求最大二叉搜索子树的结点数。对每个结点单独验证 BST 会重复遍历。子树是否为 BST 取决于左右极值与自身大小关系。 后序返回 $(\text{最小值},\text{最大值},\text{规模})$。若左最大 $<$ 根 $<$ 右最小，则合并规模并更新答案；否则返回哨兵 $(-\infty,\infty,0)$ 使祖先无法再并入。空树返回 $(\infty,-\infty,0)$ 以便叶子成立。
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0333.Largest%20BST%20Subtree/README.md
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
            private int ans;

            public int largestBSTSubtree(TreeNode root) {
                ans = 0;
                dfs(root);
                return ans;
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int[] left = dfs(root.left);
                int[] right = dfs(root.right);
                if (left[1] < root.val && root.val < right[0]) {
                    // 3. ans 是滚动维护的历史最大值。新候选 left[2] + right[2] + 1 不能改进时保留原值。
                    ans = Math.max(ans, left[2] + right[2] + 1);
                    return new int[] {
                        Math.min(root.val, left[0]), Math.max(root.val, right[1]), left[2] + right[2] + 1};
                }
                return new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
            }
        }
    }

    /**
     * 解法 2 · Pre-Order Traversal
     * The most direct approach is to check every subtree: if a subtree is a valid BST, count its nodes. To verify the BST property, we need to ensure that every node in the left subtree is smaller than the current node, and every node in the right subtree is larger. We do this by finding the maximum value in the left subtree and the minimum value in the right subtree, then comparing them against the current node.
     * 时间: O(N^3) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-bst-subtree.md
     */
    public static class Method2 {
        public static class Solution {
            // Function to check if given tree is a valid Binary Search Tree or not.
            private boolean isValidBST(TreeNode root) {
                // An empty tree is a valid Binary Search Tree.
                if (root == null) {
                    return true;
                }

                // Find the max node in the left subtree of current node.
                int leftMax = findMax(root.left);

                // If the left subtree has a node greater than or equal to the current node,
                // then it is not a valid Binary Search Tree.
                if (leftMax >= root.val) {
                    return false;
                }

                // Find the min node in the right subtree of current node.
                int rightMin = findMin(root.right);

                // If the right subtree has a value less than or equal to the current node,
                // then it is not a valid Binary Search Tree.
                if (rightMin <= root.val) {
                    return false;
                }

                // If the left and right subtrees of current tree are also valid BST.
                // then the whole tree is a BST.
                if (isValidBST(root.left) && isValidBST(root.right)) {
                    return true;
                }

                return false;
            }

            private int findMax(TreeNode root) {
                // Max node in a empty tree should be smaller than parent.
                if (root == null) {
                    return Integer.MIN_VALUE;
                }

                // Check the maximum node from the current node, left and right subtree of the current tree
                return Math.max(Math.max(root.val, findMax(root.left)), findMax(root.right));
            }

            private int findMin(TreeNode root) {
                // Min node in a empty tree should be larger than parent.
                if (root == null) {
                    return Integer.MAX_VALUE;
                }

                // Check the minimum node from the current node, left and right subtree of the current tree
                return Math.min(Math.min(root.val, findMin(root.left)), findMin(root.right));
            }

            private int countNodes(TreeNode root) {
                // Empty tree has 0 nodes.
                if (root == null) {
                     return 0;
                }

                // Add nodes in left and right subtree.
                // Add 1 and return total size.
                return 1 + countNodes(root.left) + countNodes(root.right);
            }

            public int largestBSTSubtree(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }

                // If current subtree is a validBST, its children will have smaller size BST.
                if (isValidBST(root)) {
                    return countNodes(root);
                }

                // Find BST in left and right subtrees of current nodes.
                return Math.max(largestBSTSubtree(root.left), largestBSTSubtree(root.right));
            }
        }
    }

    /**
     * 解法 3 · Pre-Order Traversal Optimized
     * Instead of finding the min/max of entire subtrees, we can validate the BST using in-order traversal. In a valid BST, an in-order traversal visits nodes in strictly increasing order. By tracking the previously visited node during the traversal, we can verify the BST property in a single pass through each subtree, which reduces redundant work.
     * 时间: O(N^2) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-bst-subtree.md
     */
    public static class Method3 {
        public static class Solution {
            // Track previous node while doing inorder traversal.
            private TreeNode previous;

            // Function to check if given tree is a valid Binary Search Tree or not.
            private boolean isValidBST(TreeNode root) {
                // An empty tree is a valid Binary Search Tree.
                if (root == null) {
                    return true;
                }

                // If left subtree is not a valid BST return false.
                if(!isValidBST(root.left)) {
                    return false;
                }

                // If current node's value is not greater than the previous
                // node's value in the in-order traversal return false.
                if (previous != null && previous.val >= root.val) {
                    return false;
                }

                // Update previous node to current node.
                previous = root;

                // If right subtree is not a valid BST return false.
                return isValidBST(root.right);
            }

            private int countNodes(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }

                // Add nodes in left and right subtree.
                // Add 1 and return total size.
                return 1 + countNodes(root.left) + countNodes(root.right);
            }

            public int largestBSTSubtree(TreeNode root) {
                if (root == null) {
                    return 0;
                }

                // Set previous node to NULL initially.
                previous = null;

                // If current subtree is a validBST, its children will have smaller size BST.
                if (isValidBST(root)) {
                    return countNodes(root);
                }

                // Find BST in left and right subtrees of current nodes.
                return Math.max(largestBSTSubtree(root.left), largestBSTSubtree(root.right));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(333, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":333,\"name\":\"largestBSTSubtree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,5,15,1,8,null,7]],\"expected\":3},{\"inputs\":[[4,2,7,2,3,5,null,2,null,null,null,null,null,1]],\"expected\":2}]}";
}
