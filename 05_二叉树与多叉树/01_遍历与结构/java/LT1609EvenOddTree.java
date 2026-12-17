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
 * LeetCode 1609 · 奇偶树 / Even Odd Tree · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1233
 * https://leetcode.cn/problems/even-odd-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
 */
public class LT1609EvenOddTree {
    /**
     * 解法 1 · BFS
     * 偶数层须为严格递增的奇数，奇数层须为严格递减的偶数，判断依赖「同一层从左到右的相邻值」。层序遍历恰好按层提供这一顺序。 结点可达 $10^5$，一次 BFS 即可，不必按层物化数组。 用队列分层，层内维护前驱 $prev$ 与奇偶标志 $even$，不满足奇偶或单调性则立即返回。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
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
            public boolean isEvenOddTree(TreeNode root) {
                boolean even = true;
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    int prev = even ? 0 : 1000001;
                    for (int n = q.size(); n > 0; --n) {
                        root = q.pollFirst();
                        if (even && (root.val % 2 == 0 || prev >= root.val)) {
                            return false;
                        }
                        if (!even && (root.val % 2 == 1 || prev <= root.val)) {
                            return false;
                        }
                        prev = root.val;
                        if (root.left != null) {
                            q.offer(root.left);
                        }
                        if (root.right != null) {
                            q.offer(root.right);
                        }
                    }
                    even = !even;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一用队列保存一层。先序 DFS 同样按从左到右访问同层结点，只需记住每层最近一次见到的值。 哈希表 $d$ 以深度为键记录前驱，递归时同步检查奇偶与单调，空间转为递归栈而非显式队列。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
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
            private Map<Integer, Integer> d = new HashMap<>();

            public boolean isEvenOddTree(TreeNode root) {
                return dfs(root, 0);
            }

            private boolean dfs(TreeNode root, int i) {
                if (root == null) {
                    return true;
                }
                boolean even = i % 2 == 0;
                int prev = d.getOrDefault(i, even ? 0 : 1000001);
                if (even && (root.val % 2 == 0 || prev >= root.val)) {
                    return false;
                }
                if (!even && (root.val % 2 == 1 || prev <= root.val)) {
                    return false;
                }
                d.put(i, root.val);
                return dfs(root.left, i + 1) && dfs(root.right, i + 1);
            }
        }
    }


    /**
     * 解法 3 · 迭代 深度优先搜索
     * This approach mimics recursive DFS using an explicit stack, which can help avoid stack overflow for very deep trees. We store `(node, level)` pairs on the stack and process nodes in a similar order to recursive DFS. The same `levels` array tracks the last seen value at each depth. By pushing the `right` child before the `left` child, we ensure left-to-right traversal order when popping.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/even-odd-tree.md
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
            public boolean isEvenOddTree(TreeNode root) {
                Stack<Pair<TreeNode, Integer>> stack = new Stack<>();
                stack.push(new Pair<>(root, 0));
                List<Integer> levels = new ArrayList<>();

                while (!stack.isEmpty()) {
                    Pair<TreeNode, Integer> pair = stack.pop();
                    TreeNode node = pair.getKey();
                    int level = pair.getValue();

                    boolean even = level % 2 == 0;
                    if ((even && node.val % 2 == 0) ||
                        (!even && node.val % 2 == 1))
                        return false;

                    if (levels.size() == level) {
                        levels.add(node.val);
                    } else {
                        if ((even && node.val <= levels.get(level)) ||
                            (!even && node.val >= levels.get(level)))
                            return false;
                        levels.set(level, node.val);
                    }

                    if (node.right != null) stack.push(new Pair<>(node.right, level + 1));
                    if (node.left != null) stack.push(new Pair<>(node.left, level + 1));
                }

                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1609, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1609,\"name\":\"isEvenOddTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,10,4,3,null,7,9,12,8,6,null,null,2]],\"expected\":true},{\"inputs\":[[5,4,2,3,3,7]],\"expected\":false},{\"inputs\":[[5,9,1,3,5,7]],\"expected\":false},{\"inputs\":[[1]],\"expected\":true},{\"inputs\":[[11,8,6,1,3,9,11,30,20,18,16,12,10,4,2,17]],\"expected\":true}]}";
}
