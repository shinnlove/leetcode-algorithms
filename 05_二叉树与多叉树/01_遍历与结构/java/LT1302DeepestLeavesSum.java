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
 * 配套笔记  ../LT_1302_二叉树与多叉树_层数最深叶子节点的和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,null,6,7,null,null,null,null,8]] → 15
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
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
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        TreeNode node = q.poll();
                        // 2. 本轮对 ans 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += node.val;
                        if (node.left != null) {
                            // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(2)] → [树节点(3),树节点(4)] → [树节点(5),树节点(6),树节点(7)]。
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
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (i > mx) {
                    // 2. 样例 1 中，观察本行执行后 mx 的变化（节选）  1 → 2 → 3 → 4。
                    mx = i;
                    ans = root.val;
                } else if (i == mx) {
                    // 3. 本轮对 ans 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += root.val;
                }
                // 4. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, i + 1);
                dfs(root.right, i + 1);
            }
        }
    }


    /**
     * 解法 3 · 层次、队列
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
                // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                int size = queue.size();
                currentLevel++;
                for (int i = 0; i < size; i++) {
                    TreeNode currNode = queue.poll();
                    if (currentLevel == depth) {
                        // 2. 本轮对 sum 的贡献是 currNode.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += currNode.val;
                    }
                    if (currNode.left != null) {
                        // 3. 样例 1 中，观察本行执行后 queue 的变化（节选）  [树节点(2)] → [树节点(3),树节点(4)] → [树节点(5),树节点(6),树节点(7)]。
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
            // 4. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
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
