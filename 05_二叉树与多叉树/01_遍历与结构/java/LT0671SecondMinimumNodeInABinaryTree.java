package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.TreeSet;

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
 * LeetCode 671 · 二叉树中第二小的节点 / Second Minimum Node In a Binary Tree · Easy
 * 配套笔记  ../LT_0671_二叉树与多叉树_二叉树中第二小的节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,5,null,null,5,7]] → 5
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1277
 * https://leetcode.cn/problems/second-minimum-node-in-a-binary-tree/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
 */
public class LT0671SecondMinimumNodeInABinaryTree {
    /**
     * 解法 1 · DFS
     * 以 dfs(root, root.val) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 特殊二叉树中每个内点等于两子之一的较小者，求严格次小值。不必排序整树。 根值即全局最小。DFS 收集所有大于根的节点，取其中最小者；没有则返回 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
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
            private int ans = -1;

            public int findSecondMinimumValue(TreeNode root) {
                dfs(root, root.val);
                return ans;
            }

            private void dfs(TreeNode root, int val) {
                if (root != null) {
                    // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    dfs(root.left, val);
                    dfs(root.right, val);
                    if (root.val > val) {
                        ans = ans == -1 ? root.val : Math.min(ans, root.val);
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0671_second_minimum_node_in_a_binary_tree/Solution.java
     */
    public static class Method2 {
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
            // 1. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int min = Integer.MAX_VALUE;
            int secMin = -1;
            // 2. 给 diff 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int diff = Integer.MAX_VALUE;

            public int findSecondMinimumValue(TreeNode root) {
                // 3. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return -1;
                }
                if (root.val < min) {
                    min = root.val;
                }
                if (root.val != min && Math.abs(root.val - min) < diff) {
                    secMin = root.val;
                    diff = Math.abs(root.val - min);
                }
                findSecondMinimumValue(root.left);
                findSecondMinimumValue(root.right);
                return secMin;
            }
        }
    }


    /**
     * 解法 3 · 递归
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_671.java
     */
    public static class Method3 {
        public static class Solution {
        public int findSecondMinimumValue(TreeNode root) {
            TreeSet<Integer> set = new TreeSet<>();
            dfs(root, set);
            if (set.size() < 2) {
                return -1;
            }
            set.pollFirst();
            return set.pollFirst();
        }

        private void dfs(TreeNode root, TreeSet<Integer> set) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return;
            }
            set.add(root.val);
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, set);
            dfs(root.right, set);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(671, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":671,\"name\":\"findSecondMinimumValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,5,null,null,5,7]],\"expected\":5},{\"inputs\":[[2,2,2]],\"expected\":-1}]}";
}
