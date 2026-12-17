package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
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
 * LeetCode 965 · 单值二叉树 / Univalued Binary Tree · Easy
 * 配套笔记  ../LT_0965_二叉树与多叉树_单值二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1,null,1]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1263
 * https://leetcode.cn/problems/univalued-binary-tree/
 * DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0965.Univalued%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/965.%20Univalued%20Binary%20Tree
 */
public class LT0965UnivaluedBinaryTree {
    /**
     * 解法 1 · DFS
     * 判断整棵树结点值是否全相同。记下根值 $x$，DFS 要求每个结点都等于 $x$，空结点视为成立。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0965.Univalued%20Binary%20Tree/README.md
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
            private int x;

            public boolean isUnivalTree(TreeNode root) {
                x = root.val;
                return dfs(root);
            }

            private boolean dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return true;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return root.val == x && dfs(root.left) && dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/965.%20Univalued%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public boolean isUnivalTree(TreeNode root) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return true;
            if (root.left != null && root.left.val != root.val)
              return false;
            if (root.right != null && root.right.val != root.val)
              return false;
            return isUnivalTree(root.left) && isUnivalTree(root.right);
          }
        }
    }


    /**
     * 解法 3 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0965_univalued_binary_tree/Solution.java
     */
    public static class Method3 {
        /*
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
            public boolean isUnivalTree(TreeNode root) {
                int val = root.val;
                LinkedList<TreeNode> queue = new LinkedList<>();
                queue.add(root);
                while (!queue.isEmpty()) {
                    TreeNode node = queue.poll();
                    if (node.val != val) {
                        return false;
                    }
                    if (node.left != null) {
                        // 样例 1 中，观察本行执行后 queue 的变化（节选）  [树节点(1)] → [树节点(1),树节点(1)]。
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(965, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":965,\"name\":\"isUnivalTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,1,1,null,1]],\"expected\":true},{\"inputs\":[[2,2,2,5,2]],\"expected\":false}]}";
}
