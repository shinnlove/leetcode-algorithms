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
                if (root == null) {
                    return -1;
                }
                if (root.val == v) {
                    return 0;
                }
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
                TreeNode left = lca(root.left, p, q);
                TreeNode right = lca(root.right, p, q);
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
     * 完整实现位于本题的 Java 文件。返回处 `return 1 + Math.min(dist(lca.left, target), dist(lca.right, target))` 给出了这一版最终取值的位置。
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
            if (root == null || root.val == p || root.val == q)
              return root;

            TreeNode l = getLCA(root.left, p, q);
            TreeNode r = getLCA(root.right, p, q);

            if (l != null && r != null)
              return root;
            return l == null ? r : l;
          }

          private int dist(TreeNode lca, int target) {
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
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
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
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    TreeNode curr = queue.poll();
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
            if (root == null) {
                return;
            }
            if (root.val == p || root.val == q) {
                if (queue.isEmpty()) {
                    queue.offer(root);
                }
            }

            if (root.left != null) {
                childToParent.put(root.left, root);
            }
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
