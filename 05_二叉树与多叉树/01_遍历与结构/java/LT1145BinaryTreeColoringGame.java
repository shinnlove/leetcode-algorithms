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
 * LeetCode 1145 · 二叉树着色游戏 / Binary Tree Coloring Game · Medium
 * 配套笔记  ../LT_1145_二叉树与多叉树_二叉树着色游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10,11],11,3] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1327
 * https://leetcode.cn/problems/binary-tree-coloring-game/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
 */
public class LT1145BinaryTreeColoringGame {
    /**
     * 解法 1 · DFS
     * 先手占据 $x$ 后，树被分成左子树、右子树与父方向三块。后手只需选三块中最大一块的根着色，即可独占该块。若这块结点数超过 $n/2$，后手必胜。找到 $x$ 后统计左右子树大小即可得到三块人数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点总数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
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
            public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
                TreeNode node = dfs(root, x);
                int l = count(node.left);
                int r = count(node.right);
                return Math.max(Math.max(l, r), n - l - r - 1) > n / 2;
            }

            private TreeNode dfs(TreeNode root, int x) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || root.val == x) {
                    return root;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                TreeNode node = dfs(root.left, x);
                return node == null ? dfs(root.right, x) : node;
            }

            private int count(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                return 1 + count(root.left) + count(root.right);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1101_1200/s1145_binary_tree_coloring_game/Solution.java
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
            public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return false;
                }

                if (root.val == x) {
                    int leftCount = countNodes(root.left);
                    int rightCount = countNodes(root.right);
                    int parent = n - (leftCount + rightCount + 1);

                    return parent > (leftCount + rightCount)
                            || leftCount > (parent + rightCount)
                            || rightCount > (parent + leftCount);
                }
                return btreeGameWinningMove(root.left, n, x) || btreeGameWinningMove(root.right, n, x);
            }

            private int countNodes(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                return countNodes(root.left) + countNodes(root.right) + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1145, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1145,\"name\":\"btreeGameWinningMove\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7,8,9,10,11],11,3],\"expected\":true},{\"inputs\":[[1,2,3],3,1],\"expected\":false}]}";
}
