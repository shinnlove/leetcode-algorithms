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
 * LeetCode 1602 · 找到二叉树中最近的右侧节点 / Find Nearest Right Node in Binary Tree · Medium
 * 配套笔记  ../LT_1602_二叉树与多叉树_找到二叉树中最近的右侧节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,4,5,6],4] → 5
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1793
 * https://leetcode.cn/problems/find-nearest-right-node-in-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1602.Find%20Nearest%20Right%20Node%20in%20Binary%20Tree/README.md
 */
public class LT1602FindNearestRightNodeInBinaryTree {
    /**
     * 解法 1 · BFS
     * 所求是与 $u$ 同层且紧邻其右侧的结点。若先求出 $u$ 的深度再扫描整层，需要两次遍历或额外存储各层结点。 层序遍历本身按从左到右给出同一层的相邻关系：当队列中弹出 $u$ 时，若本层尚未结束，队首即为右邻。 为此用 BFS，按层弹出；发现 $u$ 后根据本层剩余结点数决定返回队首或 $null$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1602.Find%20Nearest%20Right%20Node%20in%20Binary%20Tree/README.md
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
            public TreeNode findNearestRightNode(TreeNode root, TreeNode u) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int i = q.size(); i > 0; --i) {
                        root = q.pollFirst();
                        if (root == u) {
                            return i > 1 ? q.peekFirst() : null;
                        }
                        if (root.left != null) {
                            // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(2)] → [树节点(4),树节点(5)]。
                            q.offer(root.left);
                        }
                        if (root.right != null) {
                            q.offer(root.right);
                        }
                    }
                }
                return null;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一依赖队列保存整层，空间随宽度增长。先序 DFS 按「左子再右子」访问同层结点，顺序与从左到右一致。 因此首次遇到 $u$ 时记下深度 $d$，之后第一个同深度结点即为右邻，可用递归实现且不必显式分层。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1602.Find%20Nearest%20Right%20Node%20in%20Binary%20Tree/README.md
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
            private TreeNode u;
            private TreeNode ans;
            private int d;

            public TreeNode findNearestRightNode(TreeNode root, TreeNode u) {
                this.u = u;
                dfs(root, 1);
                return ans;
            }

            private void dfs(TreeNode root, int i) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || ans != null) {
                    return;
                }
                if (d == i) {
                    ans = root;
                    return;
                }
                if (root == u) {
                    d = i;
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, i + 1);
                dfs(root.right, i + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1602, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1602,\"name\":\"findNearestRightNode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,null,4,5,6],4],\"expected\":5},{\"inputs\":[[3,null,4,2],2],\"expected\":null},{\"inputs\":[[1],1],\"expected\":null},{\"inputs\":[[3,4,2,null,null,null,1],4],\"expected\":2}]}";
}
