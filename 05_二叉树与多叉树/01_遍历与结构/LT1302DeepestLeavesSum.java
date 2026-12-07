package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 1302 · 层数最深叶子节点的和 / Deepest Leaves Sum · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1195
 * https://leetcode.cn/problems/deepest-leaves-sum/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
 */
public class LT1302DeepestLeavesSum {
    /**
     * 解法 1 · BFS
     * 最深一层叶子的和，可以先求树高再扫一遍累加，但两次遍历并无必要。层序遍历按深度推进，每一层的节点值和都可以在出队时当场求出。 队列为空时所记录的那一层，恰为最深一层。为此用队列存放当前层，逐层覆盖 $ans$，遍历结束时 $ans$ 即为最深叶子之和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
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
            public int deepestLeavesSum(TreeNode root) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                int ans = 0;
                while (!q.isEmpty()) {
                    ans = 0;
                    for (int k = q.size(); k > 0; --k) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        TreeNode node = q.poll();
                        ans += node.val;
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 广度优先需要与最宽一层成正比的额外空间。若改为递归，只需在下降时携带深度：等于当前最大深度则累加，超过则重置和与最大深度。一次遍历即可同时维护最深叶子之和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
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
            int mx;
            int ans;

            public int deepestLeavesSum(TreeNode root) {
                dfs(root, 1);
                return ans;
            }

            private void dfs(TreeNode root, int i) {
                if (root == null) {
                    return;
                }
                if (i > mx) {
                    mx = i;
                    ans = root.val;
                } else if (i == mx) {
                    ans += root.val;
                }
                dfs(root.left, i + 1);
                dfs(root.right, i + 1);
            }
        }
    }


    /**
     * 解法 3 · 层次、队列
     * 代码使用递归调用。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1302.java
     */
    public static class Method3 {
        public static class Solution {
        public int deepestLeavesSum(TreeNode root) {
            int depth = maxDepth(root);
            return bfs(root, depth);
        }

        private int bfs(TreeNode root, int depth) {
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            int currentLevel = 0;
            int sum = 0;
            while (!queue.isEmpty()) {
                int size = queue.size();
                currentLevel++;
                for (int i = 0; i < size; i++) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    TreeNode currNode = queue.poll();
                    if (currentLevel == depth) {
                        sum += currNode.val;
                    }
                    if (currNode.left != null) {
                        queue.offer(currNode.left);
                    }
                    if (currNode.right != null) {
                        queue.offer(currNode.right);
                    }
                }
            }
            return sum;
        }

        private int maxDepth(TreeNode root) {
            if (root == null) {
                return 0;
            }
            return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1302, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1302,\"name\":\"deepestLeavesSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,null,6,7,null,null,null,null,8]],\"expected\":15},{\"inputs\":[[6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]],\"expected\":19}]}";
}
