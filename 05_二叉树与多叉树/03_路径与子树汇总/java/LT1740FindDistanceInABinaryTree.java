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
 * LeetCode 1740 · 找到二叉树中的距离 / Find Distance in a Binary Tree · Medium
 * 配套笔记  ../LT_1740_二叉树与多叉树_找到二叉树中的距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,0] → 3
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1625
 * https://leetcode.cn/problems/find-distance-in-a-binary-tree/
 * 题解实现、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1740.Find%20Distance%20in%20a%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1740.%20Find%20Distance%20in%20a%20Binary%20Tree
 */
public class LT1740FindDistanceInABinaryTree {
    /**
     * 解法 1 · DFS
     * 树上两点距离等于各自到最近公共祖先的深度之和。结点值唯一，可先找 LCA 再量深度。 $lca$ 递归：命中 $p$ 或 $q$ 或空则返回；左右都非空则为分叉点。再从该点 DFS 到 $p$、 $q$ 的深度并相加。
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1740.Find%20Distance%20in%20a%20Binary%20Tree/README.md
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
            public int findDistance(TreeNode root, int p, int q) {
                TreeNode g = lca(root, p, q);
                return dfs(g, p) + dfs(g, q);
            }

            private int dfs(TreeNode root, int v) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return -1;
                }
                if (root.val == v) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int left = dfs(root.left, v);
                int right = dfs(root.right, v);
                if (left == -1 && right == -1) {
                    return -1;
                }
                return 1 + Math.max(left, right);
            }

            private TreeNode lca(TreeNode root, int p, int q) {
                if (root == null || root.val == p || root.val == q) {
                    return root;
                }
                // 3. 样例 1 中，观察本行执行后 left 的变化（节选）  树节点(5) → 树节点(0) → null。
                TreeNode left = lca(root.left, p, q);
                TreeNode right = lca(root.right, p, q);
                // 4. 处理 left 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (left == null) {
                    return right;
                }
                if (right == null) {
                    return left;
                }
                return root;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(h)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1740.%20Find%20Distance%20in%20a%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public int findDistance(TreeNode root, int p, int q) {
            TreeNode lca = getLCA(root, p, q);
            return dist(lca, p) + dist(lca, q);
          }

          private TreeNode getLCA(TreeNode root, int p, int q) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null || root.val == p || root.val == q)
              return root;

            // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  树节点(5) → 树节点(0) → null。
            TreeNode l = getLCA(root.left, p, q);
            TreeNode r = getLCA(root.right, p, q);

            if (l != null && r != null)
              return root;
            return l == null ? r : l;
          }

          private int dist(TreeNode lca, int target) {
            // 3. 处理 lca 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (lca == null)
              return 10000;
            if (lca.val == target)
              return 0;
            return 1 + Math.min(dist(lca.left, target), dist(lca.right, target));
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合、递归、队列
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1740.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution on 6/30/2024.
         */
        public int findDistance(TreeNode root, int p, int q) {
            // dfs to find either p or q first, then add it into a queue, also form a child to
            // parent mapping
            Queue<TreeNode> queue = new LinkedList<>();
            Map<TreeNode, TreeNode> childToParent = new HashMap<>();
            dfs(root, p, q, queue, childToParent);
            int target = queue.peek().val == p ? q : p;
            int distance = 0;
            Set<Integer> visited =
                    new HashSet<>(); // this visited collection is often very essential to prevent
            // infinite loop.
            visited.add(queue.peek().val);
            while (!queue.isEmpty()) {
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    TreeNode curr = queue.poll();
                    // 1. 处理 curr 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                    if (curr == null) {
                        continue;
                    }
                    if (curr.val == target) {
                        return distance;
                    }
                    if (curr.left != null && visited.add(curr.left.val)) {
                        queue.offer(curr.left);
                    }
                    if (curr.right != null && visited.add(curr.right.val)) {
                        queue.offer(curr.right);
                    }
                    if (childToParent.containsKey(curr)
                            && visited.add(childToParent.get(curr).val)) {
                        queue.offer(childToParent.get(curr));
                    }
                }
                distance++;
            }
            return distance;
        }

        private void dfs(
                TreeNode root,
                int p,
                int q,
                Queue<TreeNode> queue,
                Map<TreeNode, TreeNode> childToParent) {
            // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return;
            }
            if (root.val == p || root.val == q) {
                if (queue.isEmpty()) {
                    queue.offer(root);
                }
            }

            if (root.left != null) {
                // 3. 样例 1 中，观察本行执行后 childToParent 的变化（节选）  {树节点(5):树节点(3)} → {树节点(5):树节点(3),树节点(6):树节点(5)}。
                childToParent.put(root.left, root);
            }
            // 4. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, p, q, queue, childToParent);

            if (root.right != null) {
                childToParent.put(root.right, root);
            }

            dfs(root.right, p, q, queue, childToParent);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1740, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1740,\"name\":\"findDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,0],\"expected\":3},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,7],\"expected\":2},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,5],\"expected\":0}]}";
}
