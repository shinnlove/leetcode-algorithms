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
 * LeetCode 99 · 恢复二叉搜索树 / Recover Binary Search Tree · Medium
 * 配套笔记  ../LT_0099_二叉树与多叉树_恢复二叉搜索树.md
 * 从中序逆序对找到两个错位节点。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,null,null,2]] → [3,1,null,null,2]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #320
 * https://leetcode.cn/problems/recover-binary-search-tree/
 * 中序遍历、Inorder Traversal、迭代 Inorder Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0099.Recover%20Binary%20Search%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/recover-binary-search-tree.md
 */
public class LT0099RecoverBinarySearchTree {
    /**
     * 解法 1 · 中序遍历
     * 二叉搜索树的中序序列应严格递增。恰好两个结点被交换后，序列里会出现一处或两处逆序：相邻交换只有一处，不相邻则有两处（第一处逆序的前者、第二处逆序的后者）。 因此中序走一遍，记下这两处，最后交换它们的值即可，不必重建树。本题采用递归中序，空间为 $O(n)$ 的递归栈；进阶若要 $O(1)$ 空间，可改用 Morris 遍历。此处先保证错误结点被正确找出。 中序遍历二叉搜索树，得到的序列是递增的。如果有两个节点的值被错误地交换，那么中序遍历得到的序列中，一定会出现两个逆序对。我们用 `first` 和 `second` 分别记录这两个逆序对中较小值和较大值的节点，最后交换这两个节点的值即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0099.Recover%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private TreeNode prev;
            private TreeNode first;
            private TreeNode second;

            public void recoverTree(TreeNode root) {
                // 二叉搜索树的中序序列应严格递增。恰好两个结点被交换后，序列里会出现一处或两处逆序：相邻交换只有一处，不相邻则有两处（第一处逆序的前者、第二处逆序的后者）。 因此中序走一遍，记下这两处，最后交换它们的值即可，不必重建树。本题采用递归中序，空间为 O(n) 的递归栈；进阶若要 O(1) 空间，可改用 Morris 遍历。此处先保证错误结点被正确找出。
                dfs(root);
                int t = first.val;
                first.val = second.val;
                second.val = t;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                if (prev != null && prev.val > root.val) {
                    // 3. 处理 first 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                    if (first == null) {
                        first = prev;
                    }
                    second = root;
                }
                // 4. 样例 1 中，观察本行执行后 prev 的变化（节选）  树节点(3) → 树节点(2) → 树节点(1)。
                prev = root;
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · Inorder Traversal
     * A key property of BSTs is that an inorder traversal produces values in sorted order. When two nodes are swapped incorrectly, this sorted sequence will have one or two "inversions" where a value is greater than the next value. If the swapped nodes are adjacent in the inorder sequence, there will be exactly one inversion. If they are not adjacent, there will be two inversions. In the first inversion, the larger (out-of-place)…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/recover-binary-search-tree.md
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
            public void recoverTree(TreeNode root) {
                List<TreeNode> arr = new ArrayList<>();
                inorder(root, arr);

                TreeNode node1 = null, node2 = null;
                for (int i = 0; i < arr.size() - 1; i++) {
                    if (arr.get(i).val > arr.get(i + 1).val) {
                        node2 = arr.get(i + 1);
                        // 1. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (node1 == null) node1 = arr.get(i);
                        else break;
                    }
                }

                int temp = node1.val;
                node1.val = node2.val;
                node2.val = temp;
            }

            private void inorder(TreeNode node, List<TreeNode> arr) {
                // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) return;
                inorder(node.left, arr);
                // 3. 样例 1 中，观察本行执行后 arr 的变化（节选）  [树节点(3)] → [树节点(3),树节点(2)] → [树节点(3),树节点(2),树节点(1)]。
                arr.add(node);
                inorder(node.right, arr);
            }
        }
    }

    /**
     * 解法 3 · 迭代 Inorder Traversal
     * This approach uses the same logic as the recursive inorder traversal but implements it iteratively using an explicit stack. The advantage is that we can detect inversions on the fly during traversal rather than collecting all nodes first. By keeping track of the previously visited node, we can immediately detect when the current node's value is less than the previous node's value, signaling an inversion. This allows us to i…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/recover-binary-search-tree.md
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
            public void recoverTree(TreeNode root) {
                Stack<TreeNode> stack = new Stack<>();
                TreeNode node1 = null, node2 = null, prev = null, curr = root;

                while (!stack.isEmpty() || curr != null) {
                    while (curr != null) {
                        // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [树节点(1)] → [树节点(1),树节点(3)] → [树节点(1),树节点(2)]。
                        stack.push(curr);
                        curr = curr.left;
                    }

                    curr = stack.pop();
                    if (prev != null && prev.val > curr.val) {
                        node2 = curr;
                        // 2. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (node1 == null) node1 = prev;
                        else break;
                    }
                    prev = curr;
                    curr = curr.right;
                }

                int temp = node1.val;
                node1.val = node2.val;
                node2.val = temp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(99, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":99,\"name\":\"recoverTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,null,null,2]],\"expected\":[3,1,null,null,2]},{\"inputs\":[[3,1,4,null,null,2]],\"expected\":[2,1,4,null,null,3]}]}";
}
