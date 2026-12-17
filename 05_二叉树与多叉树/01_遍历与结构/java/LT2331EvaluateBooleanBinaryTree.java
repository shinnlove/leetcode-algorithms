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
 * LeetCode 2331 · 计算布尔二叉树的值 / Evaluate Boolean Binary Tree · Easy
 * 配套笔记  ../LT_2331_二叉树与多叉树_计算布尔二叉树的值.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3,null,null,0,1]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1516
 * https://leetcode.cn/problems/evaluate-boolean-binary-tree/
 * 递归、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2331.Evaluate%20Boolean%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-boolean-binary-tree.md
 */
public class LT2331EvaluateBooleanBinaryTree {
    /**
     * 解法 1 · 递归
     * 叶子为真假，内部结点是或与与。树至多 $1000$ 个结点，按定义求值即可。 左子为空则返回叶子布尔值；否则对左右子树递归后按结点值选择 $or$ 或 $\text{and}$。每个结点访问一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2331.Evaluate%20Boolean%20Binary%20Tree/README.md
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
            public boolean evaluateTree(TreeNode root) {
                if (root.left == null) {
                    return root.val == 1;
                }
                if (root.val == 2) {
                    return evaluateTree(root.left) || evaluateTree(root.right);
                }
                return evaluateTree(root.left) && evaluateTree(root.right);
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * This is a classic tree evaluation problem. Leaf nodes hold boolean values (0 or 1), while internal nodes represent OR (2) or AND (3) operations. We recursively evaluate each subtree: leaf nodes return their value directly, and internal nodes combine their children's results using the appropriate operator. The tree structure naturally maps to the recursive call stack.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-boolean-binary-tree.md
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
            public boolean evaluateTree(TreeNode root) {
                if (root.left == null) {
                    return root.val == 1;
                }

                if (root.val == 2) {
                    return evaluateTree(root.left) || evaluateTree(root.right);
                }

                if (root.val == 3) {
                    return evaluateTree(root.left) && evaluateTree(root.right);
                }

                return false;
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * We can avoid recursion by using an explicit stack and a hash map to store computed values. The key challenge is handling the post-order nature of evaluation: a node can only be evaluated after both its children are processed. We achieve this by pushing nodes back onto the stack if their children haven't been evaluated yet, effectively simulating the recursive call stack.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-boolean-binary-tree.md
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
            public boolean evaluateTree(TreeNode root) {
                Stack<TreeNode> stack = new Stack<>();
                Map<TreeNode, Boolean> value = new HashMap<>();
                stack.push(root);

                while (!stack.isEmpty()) {
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(2) → 树节点(1) → 树节点(3) → 树节点(0)。
                    TreeNode node = stack.pop();

                    if (node.left == null) {
                        value.put(node, node.val == 1);
                    } else if (value.containsKey(node.left)) {
                        boolean leftValue = value.get(node.left);
                        boolean rightValue = value.get(node.right);

                        if (node.val == 2) {
                            value.put(node, leftValue || rightValue);
                        } else if (node.val == 3) {
                            value.put(node, leftValue && rightValue);
                        }
                    } else {
                        stack.push(node);
                        stack.push(node.right);
                        stack.push(node.left);
                    }
                }

                return value.get(root);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2331, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2331,\"name\":\"evaluateTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3,null,null,0,1]],\"expected\":true},{\"inputs\":[[0]],\"expected\":false}]}";
}
