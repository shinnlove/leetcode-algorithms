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
 * LeetCode 2583 · 二叉树中的第 K 大层和 / Kth Largest Sum in a Binary Tree · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1189
 * https://leetcode.cn/problems/kth-largest-sum-in-a-binary-tree/
 * BFS + 排序、DFS + 排序、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
 */
public class LT2583KthLargestSumInABinaryTree {
    /**
     * 解法 1 · BFS + 排序
     * 求层和中第 $k$ 大的值，层数不足则返回 $-1$。BFS 按层累加结点值，收集后取第 $k$ 大。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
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
            public long kthLargestLevelSum(TreeNode root, int k) {
                List<Long> arr = new ArrayList<>();
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    long t = 0;
                    for (int n = q.size(); n > 0; --n) {
                        root = q.pollFirst();
                        t += root.val;
                        if (root.left != null) {
                            q.offer(root.left);
                        }
                        if (root.right != null) {
                            q.offer(root.right);
                        }
                    }
                    arr.add(t);
                }
                if (arr.size() < k) {
                    return -1;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(arr, Collections.reverseOrder());
                return arr.get(k - 1);
            }
        }
    }

    /**
     * 解法 2 · DFS + 排序
     * 方法一依赖队列。DFS 带深度同样可把值加到对应层，再取第 $k$ 大，层和的收集方式不同，排序步骤相同。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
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
            private List<Long> arr = new ArrayList<>();

            public long kthLargestLevelSum(TreeNode root, int k) {
                dfs(root, 0);
                if (arr.size() < k) {
                    return -1;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(arr, Collections.reverseOrder());
                return arr.get(k - 1);
            }

            private void dfs(TreeNode root, int d) {
                if (root == null) {
                    return;
                }
                if (arr.size() <= d) {
                    arr.add(0L);
                }
                arr.set(d, arr.get(d) + root.val);
                dfs(root.left, d + 1);
                dfs(root.right, d + 1);
            }
        }
    }

    /**
     * 解法 3 · 排序
     * 首先，利用 BFS，可以得到二叉树每一层的节点值之和，具体请看【基础算法精讲 13】，本文用双数组实现。 BFS 的同时，把每一层的节点值之和保存到一个列表 $a$ 中，把 $a$ 排序后就可以得到第 $k$ 大。此外，也可以用快速选择得到第 $k$ 大。 如果 $k$ 大于 $a$ 的长度，返回 $-1$。
     * 时间复杂度：排序写法 O(nlog n)，快速选择写法 O(n)，其中 n 为二叉树的节点个数。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long kthLargestLevelSum(TreeNode root, int k) {
                List<Long> a = new ArrayList<>();
                List<TreeNode> q = List.of(root);
                while (!q.isEmpty()) {
                    long sum = 0;
                    List<TreeNode> tmp = q;
                    q = new ArrayList<>();
                    for (TreeNode node : tmp) {
                        sum += node.val;
                        if (node.left != null)  q.add(node.left);
                        if (node.right != null) q.add(node.right);
                    }
                    a.add(sum);
                }
                int n = a.size();
                if (k > n) {
                    return -1;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(a);
                return a.get(n - k);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2583, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2583,\"name\":\"kthLargestLevelSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,8,9,2,1,3,7,4,6],2],\"expected\":13},{\"inputs\":[[1,2,null,3],1],\"expected\":3}]}";
}
