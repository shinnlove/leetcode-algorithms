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
 * LeetCode 101 · 对称二叉树 / Symmetric Tree · Easy
 * 配套笔记  ../LT_0101_二叉树与多叉树_对称二叉树.md
 * 改为左右镜像对应。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,4,4,3]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #99
 * https://leetcode.cn/problems/symmetric-tree/
 * 递归、广度优先搜索、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0101.Symmetric%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/symmetric-tree.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/101.%20Symmetric%20Tree
 */
public class LT0101SymmetricTree {
    /**
     * 解法 1 · 递归
     * 镜像对称要求左子树与右子树互为镜像，而不是各自与自身相同。进阶同时要求递归与迭代都能做； $n ≤ 1000$，一次遍历即可。 一对节点对称，当且仅当取值相同，且一方的左孩子与另一方的右孩子对称、一方的右孩子与另一方的左孩子对称。因此从根的左右孩子出发做交叉递归即可。 我们设计一个函数 $dfs(root1, root2)$，用于判断两个二叉树是否对称。答案即为 $dfs(root.left, root.right)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0101.Symmetric%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isSymmetric(TreeNode root) {
                // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(root.left, root.right);
            }

            private boolean dfs(TreeNode root1, TreeNode root2) {
                if (root1 == root2) {
                    return true;
                }
                // 2. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root1 == null || root2 == null || root1.val != root2.val) {
                    return false;
                }
                return dfs(root1.left, root2.right) && dfs(root1.right, root2.left);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * BFS processes nodes level by level using a queue. For symmetry checking, we enqueue pairs of nodes that should be mirrors. Processing the queue ensures we compare nodes at the same depth before moving deeper. This approach gives a level-by-level validation of the mirror property.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/symmetric-tree.md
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
            public boolean isSymmetric(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return true;

                Queue<TreeNode[]> queue = new LinkedList<>();
                queue.add(new TreeNode[]{root.left, root.right});

                while (!queue.isEmpty()) {
                    for (int i = queue.size(); i > 0; i--) {
                        TreeNode[] nodes = queue.poll();
                        // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  树节点(2) → 树节点(3) → 树节点(4) → null。
                        TreeNode left = nodes[0], right = nodes[1];

                        // 3. 处理 left 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (left == null && right == null) continue;
                        if (left == null || right == null || left.val != right.val) {
                            return false;
                        }
                        queue.add(new TreeNode[]{left.left, right.right});
                        queue.add(new TreeNode[]{left.right, right.left});
                    }
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/101.%20Symmetric%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public boolean isSymmetric(TreeNode root) {
            return isSymmetric(root, root);
          }

          private boolean isSymmetric(TreeNode p, TreeNode q) {
            // 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (p == null || q == null)
              return p == q;

            return p.val == q.val && isSymmetric(p.left, q.right) && isSymmetric(p.right, q.left);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(101, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":101,\"name\":\"isSymmetric\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3,4,4,3]],\"expected\":true},{\"inputs\":[[1,2,2,null,3,null,3]],\"expected\":false}]}";
}
