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
 * LeetCode 98 · 验证二叉搜索树 / Validate Binary Search Tree · Medium
 * 配套笔记  ../LT_0098_二叉树与多叉树_验证二叉搜索树.md
 * 验证整个子树范围，不能只比较直接子节点。
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → true
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #103
 * https://leetcode.cn/problems/validate-binary-search-tree/
 * 递归、广度优先搜索、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
 */
public class LT0098ValidateBinarySearchTree {
    /**
     * 解法 1 · 递归
     * 仅检查「左孩子小于根、右孩子大于根」并不充分：左子树里的最大值也必须小于根。可以给每棵子树传入允许取值的区间，也可以利用 BST 的定义——中序序列必须严格递增。 中序时记下上一个值，当前值必须更大。递归左、比较、再递归右，一遍即可发现违规。空树合法。 我们可以对二叉树进行递归中序遍历，如果遍历到的结果是严格升序的，那么这棵树就是一个二叉搜索树。 因此，我们使用一个变量 $prev$ 来保存上一个遍历到的节点，初始时 $prev = -\infty$，然后我们递归遍历左子树，如果左子树不是二叉搜索树，直接返回 $False$，否则判断当前节点的值是否大于 $prev$，如果不是，返回 $False$，否则更新 $prev$ 为当前节点的值，然后递归遍历右子树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private TreeNode prev;

            public boolean isValidBST(TreeNode root) {
                // 仅检查「左孩子小于根、右孩子大于根」并不充分：左子树里的最大值也必须小于根。可以给每棵子树传入允许取值的区间，也可以利用 BST 的定义——中序序列必须严格递增。 中序时记下上一个值，当前值必须更大。递归左、比较、再递归右，一遍即可发现违规。空树合法。
                return dfs(root);
            }

            private boolean dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return true;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                if (!dfs(root.left)) {
                    return false;
                }
                if (prev != null && prev.val >= root.val) {
                    return false;
                }
                prev = root;
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * A tree is a valid BST only if every node lies within a valid range defined by its ancestors. Instead of using recursion, we can use a queue (BFS) to check this level by level. - Start with the root, whose valid range is `(-∞, +∞)`. - When moving to the left child, its maximum allowed value becomes the current node’s value. - When moving to the right child, its minimum allowed value becomes the current node’s value. - If any…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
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
            public boolean isValidBST(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return true;
                }

                Queue<Object[]> queue = new LinkedList<>();
                queue.offer(new Object[]{root, Long.MIN_VALUE, Long.MAX_VALUE});

                while (!queue.isEmpty()) {
                    Object[] current = queue.poll();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(2) → 树节点(1) → 树节点(3)。
                    TreeNode node = (TreeNode) current[0];
                    long left = (long) current[1];
                    long right = (long) current[2];

                    if (!(left < node.val && node.val < right)) {
                        return false;
                    }

                    if (node.left != null) {
                        queue.offer(new Object[]{node.left, left, (long) node.val});
                    }
                    if (node.right != null) {
                        queue.offer(new Object[]{node.right, (long) node.val, right});
                    }
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * To check if a tree is a valid Binary Search Tree (BST), every node must satisfy: - All values in its left subtree are strictly less than the node’s value. - All values in its right subtree are strictly greater than the node’s value. In this brute force idea, for each node we: 1. Check all nodes in its left subtree to confirm they are `< node.val`. 2. Check all nodes in its right subtree to confirm they are `> node.val`. 3. …
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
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
            static boolean left_check(int val, int limit) {
                return val < limit;
            }

            static boolean right_check(int val, int limit) {
                return val > limit;
            }

            public boolean isValidBST(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return true;
                }

                if (!isValid(root.left, root.val, Solution::left_check) ||
                    !isValid(root.right, root.val, Solution::right_check)) {
                    return false;
                }

                return isValidBST(root.left) && isValidBST(root.right);
            }

            public boolean isValid(TreeNode root, int limit, CheckFunction check) {
                if (root == null) {
                    return true;
                }
                if (!check.apply(root.val, limit)) {
                    return false;
                }
                return isValid(root.left, limit, check) &&
                       isValid(root.right, limit, check);
            }

            interface CheckFunction {
                boolean apply(int val, int limit);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(98, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":98,\"name\":\"isValidBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3]],\"expected\":true},{\"inputs\":[[5,1,4,null,null,3,6]],\"expected\":false}]}";
}
