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
 * LeetCode 742 · 二叉树最近的叶节点 / Closest Leaf in a Binary Tree · Medium
 * 配套笔记  ../LT_0742_二叉树与多叉树_二叉树最近的叶节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2],1] → 2
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1709
 * https://leetcode.cn/problems/closest-leaf-in-a-binary-tree/
 * DFS + BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0742.Closest%20Leaf%20in%20a%20Binary%20Tree/README.md
 */
public class LT0742ClosestLeafInABinaryTree {
    /**
     * 解法 1 · DFS + BFS
     * 求与值为 $k$ 的节点最近的叶子。叶子可能在子树里，也可能要先上到父亲再下到另一枝。只在树上向下搜会漏掉。 把树当成无向图后，从 $k$ 出发的最短路第一次碰到的叶子就是答案。节点值互异，建图方便。 DFS 记下每个节点与父节点的双向边，再从 $k$ 做 BFS，出队时若左右皆空则返回。时间 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0742.Closest%20Leaf%20in%20a%20Binary%20Tree/README.md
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
            private Map<TreeNode, List<TreeNode>> g = new HashMap<>();

            public int findClosestLeaf(TreeNode root, int k) {
                dfs(root, null);
                Deque<TreeNode> q = new LinkedList<>();
                Set<TreeNode> vis = new HashSet<>(q.size());
                for (TreeNode node : g.keySet()) {
                    if (node != null && node.val == k) {
                        vis.add(node);
                        q.offer(node);
                        break;
                    }
                }
                while (true) {
                    TreeNode node = q.poll();
                    if (node != null) {
                        if (node.left == node.right) {
                            return node.val;
                        }
                        for (TreeNode nxt : g.get(node)) {
                            if (vis.add(nxt)) {
                                // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [null] → [null,树节点(3)] → [null,树节点(3),树节点(2)]。
                                q.offer(nxt);
                            }
                        }
                    }
                }
            }

            private void dfs(TreeNode root, TreeNode fa) {
                if (root != null) {
                    // 2. 只有第一次遇到键 root 才创建并写入 g，后续操作都复用同一份值。
                    g.computeIfAbsent(root, k -> new ArrayList<>()).add(fa);
                    g.computeIfAbsent(fa, k -> new ArrayList<>()).add(root);
                    // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    dfs(root.left, root);
                    dfs(root.right, root);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(742, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":742,\"name\":\"findClosestLeaf\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2],1],\"expected\":2},{\"inputs\":[[1],1],\"expected\":1},{\"inputs\":[[1,2,3,4,null,null,null,5,null,6],2],\"expected\":3}]}";
}
