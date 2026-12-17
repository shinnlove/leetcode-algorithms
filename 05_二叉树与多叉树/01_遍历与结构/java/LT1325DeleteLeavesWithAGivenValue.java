package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 1325 · 删除给定值的叶子节点 / Delete Leaves With a Given Value · Medium
 * 配套笔记  ../LT_1325_二叉树与多叉树_删除给定值的叶子节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,null,2,4],2] → [1,null,3,null,4]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1159
 * https://leetcode.cn/problems/delete-leaves-with-a-given-value/
 * 递归、迭代 Postorder Traversal、迭代 Postorder Traversal (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1325.Delete%20Leaves%20With%20a%20Given%20Value/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-leaves-with-a-given-value.md
 */
public class LT1325DeleteLeavesWithAGivenValue {
    /**
     * 解法 1 · 递归
     * 删除值为 $target$ 的叶子，删除后新产生的同类叶子也要删。先序直接判断会漏掉「删子树后自身才成为叶子」的节点。因此后序处理：先递归左右子树，再判断当前节点是否变为目标叶子；若是则返回空，否则保留。一次后序即可把连锁删除做完。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1325.Delete%20Leaves%20With%20a%20Given%20Value/README.md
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
            public TreeNode removeLeafNodes(TreeNode root, int target) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                root.left = removeLeafNodes(root.left, target);
                root.right = removeLeafNodes(root.right, target);
                if (root.left == null && root.right == null && root.val == target) {
                    return null;
                }
                return root;
            }
        }
    }

    /**
     * 解法 2 · 迭代 Postorder Traversal
     * We can simulate postorder traversal using a stack and a set to track visited nodes. We also need to maintain parent pointers so that when we delete a leaf, we can update its parent's child reference. A node is processed only after both its children have been visited.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-leaves-with-a-given-value.md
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
            public TreeNode removeLeafNodes(TreeNode root, int target) {
                Stack<TreeNode> stack = new Stack<>();
                Set<TreeNode> visit = new HashSet<>();
                Map<TreeNode, TreeNode> parents = new HashMap<>();
                parents.put(root, null);
                stack.push(root);

                while (!stack.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(3) → 树节点(4) → 树节点(2)。
                    TreeNode node = stack.pop();
                    if (node.left == null && node.right == null) {
                        if (node.val == target) {
                            TreeNode p = parents.get(node);
                            // 2. 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                            if (p == null) {
                                return null;
                            }
                            if (p.left == node) {
                                p.left = null;
                            }
                            if (p.right == node) {
                                p.right = null;
                            }
                        }
                    } else if (!visit.contains(node)) {
                        visit.add(node);
                        stack.push(node);
                        if (node.left != null) {
                            stack.push(node.left);
                            parents.put(node.left, node);
                        }
                        if (node.right != null) {
                            stack.push(node.right);
                            parents.put(node.right, node);
                        }
                    }
                }

                return root;
            }
        }
    }

    /**
     * 解法 3 · 迭代 Postorder Traversal (优化)
     * We can optimize the iterative approach by using a standard postorder traversal pattern without maintaining a separate parent map. The stack itself naturally tracks the parent: after processing a node, the next item on the stack is its parent. We use a `visited` pointer to avoid reprocessing the right subtree.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-leaves-with-a-given-value.md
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
            public TreeNode removeLeafNodes(TreeNode root, int target) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return null;

                Stack<TreeNode> stack = new Stack<>();
                TreeNode cur = root, visited = null;

                while (!stack.isEmpty() || cur != null) {
                    while (cur != null) {
                        // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [树节点(1)] → [树节点(1),树节点(2)] → [树节点(1),树节点(2),树节点(2)] → [树节点(1),树节点(3)]。
                        stack.push(cur);
                        cur = cur.left;
                    }

                    cur = stack.peek();
                    if (cur.right != null && cur.right != visited) {
                        cur = cur.right;
                        continue;
                    }

                    stack.pop();
                    if (cur.left == null && cur.right == null && cur.val == target) {
                        if (stack.isEmpty()) return null;

                        TreeNode parent = stack.peek();
                        if (parent.left == cur) {
                            parent.left = null;
                        } else if (parent.right == cur) {
                            parent.right = null;
                        }
                    } else {
                        visited = cur;
                    }

                    cur = null;
                }

                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1325, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1325,\"name\":\"removeLeafNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2,null,2,4],2],\"expected\":[1,null,3,null,4]},{\"inputs\":[[1,3,3,3,2],3],\"expected\":[1,3,null,null,2]},{\"inputs\":[[1,2,null,2,null,2],2],\"expected\":[1]}]}";
}
