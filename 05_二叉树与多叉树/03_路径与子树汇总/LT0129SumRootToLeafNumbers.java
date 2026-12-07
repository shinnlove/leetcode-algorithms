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
 * LeetCode 129 · 求根节点到叶节点数字之和 / Sum Root to Leaf Numbers · Medium
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #182
 * https://leetcode.cn/problems/sum-root-to-leaf-numbers/
 * DFS、广度优先搜索、Morris Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
 */
public class LT0129SumRootToLeafNumbers {
    /**
     * 解法 1 · DFS
     * 每条根到叶子路径表示一个整数，求这些整数之和。深度不超过 $10$，路径不多，但不必先把数字转成字符串。向下走时用 $s × 10 + val$ 累加当前数，到叶子把该数加入答案，左右子树的和相加即可。 我们可以设计一个函数 $dfs(root, s)$，表示从当前节点 $root$ 出发，且当前路径数字为 $s$，返回从当前节点到叶子节点的所有路径数字之和。那么答案就是 $dfs(root, 0)$。 函数 $dfs(root, s)$ 的计算如下： - 如果当前节点 $root$ 为空，则返回 $0$。 - 否则，将当前节点的值加到 $s$ 中，即 $s = s × 10 + root.val$。 - 如果当前节点是叶子节点，则返回 $s$。 - 否则，返回 $dfs(root.left, s) + dfs(root.right, s)$。
     * 时间复杂度 O(n)，空间复杂度 O(log n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumNumbers(TreeNode root) {
                // 每条根到叶子路径表示一个整数，求这些整数之和。深度不超过 10，路径不多，但不必先把数字转成字符串。向下走时用 s \times 10 + val 累加当前数，到叶子把该数加入答案，左右子树的和相加即可。
                return dfs(root, 0);
            }

            private int dfs(TreeNode root, int s) {
                if (root == null) {
                    return 0;
                }
                s = s * 10 + root.val;
                if (root.left == null && root.right == null) {
                    return s;
                }
                return dfs(root.left, s) + dfs(root.right, s);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * Instead of going deep first, we can process the tree level by level using a queue. Each entry in the queue stores both a node and the number accumulated along the path to reach that node. When we dequeue a leaf node, we add its accumulated number to the total. BFS ensures we visit all nodes while tracking each path's value independently.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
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
            public int sumNumbers(TreeNode root) {
                int res = 0;
                Queue<Pair<TreeNode, Integer>> q = new LinkedList<>();
                q.offer(new Pair<>(root, 0));
                while (!q.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    Pair<TreeNode, Integer> p = q.poll();
                    TreeNode cur = p.getKey();
                    int num = p.getValue() * 10 + cur.val;
                    if (cur.left == null && cur.right == null) {
                        res += num;
                        continue;
                    }

                    if (cur.left != null) q.offer(new Pair<>(cur.left, num));
                    if (cur.right != null) q.offer(new Pair<>(cur.right, num));
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · Morris Traversal
     * Morris traversal allows us to traverse the tree without using extra space for a stack or recursion. It temporarily modifies the tree by creating links from predecessors back to their successors. The challenge here is tracking the accumulated number: when we return to a node via a temporary link, we need to "undo" the digits we added while going down the left subtree. We track the number of steps taken to reach the predecess…
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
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
            public int sumNumbers(TreeNode root) {
                int res = 0, num = 0;
                int[] power = new int[10];
                power[0] = 1;
                for (int i = 1; i < 10; i++) {
                    power[i] = power[i - 1] * 10;
                }

                TreeNode cur = root;
                while (cur != null) {
                    if (cur.left == null) {
                        num = num * 10 + cur.val;
                        if (cur.right == null) res += num;
                        cur = cur.right;
                    } else {
                        TreeNode prev = cur.left;
                        int steps = 1;
                        while (prev.right != null && prev.right != cur) {
                            prev = prev.right;
                            steps++;
                        }

                        if (prev.right == null) {
                            prev.right = cur;
                            num = num * 10 + cur.val;
                            cur = cur.left;
                        } else {
                            prev.right = null;
                            if (prev.left == null) res += num;
                            num /= power[steps];
                            cur = cur.right;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(129, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":129,\"name\":\"sumNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":25},{\"inputs\":[[4,9,0,5,1]],\"expected\":1026}]}";
}
