package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 2313 · 二叉树中得到结果所需的最少翻转次数 / Minimum Flips in Binary Tree to Get Result · Hard
 * 配套笔记  ../LT_2313_动态规划_二叉树中得到结果所需的最少翻转次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,4,2,null,1,1,1,0],true] → 2
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #1990
 * https://leetcode.cn/problems/minimum-flips-in-binary-tree-to-get-result/
 * 树形 DP + 分情况讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2313.Minimum%20Flips%20in%20Binary%20Tree%20to%20Get%20Result/README.md
 */
public class LT2313MinimumFlipsInBinaryTreeToGetResult {
    /**
     * 解法 1 · 树形 DP + 分情况讨论
     * 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每个叶子可翻 $0/1$，内部结点是逻辑运算。对每个叶子尝试翻转再求值，状态数为指数级，树至多上千结点时不可行。 一棵子树对答案的贡献只体现为把它算成假或真的最少翻转。自底向上返回二元组：代价做成 $false$ 与做成 $true$。按结点类型（叶、 $OR$、 $AND$、 $XOR$、 $NOT$）组合左右儿子的四种或两种情形，根上取目标真值对应的那一维。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2313.Minimum%20Flips%20in%20Binary%20Tree%20to%20Get%20Result/README.md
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
            public int minimumFlips(TreeNode root, boolean result) {
                return dfs(root)[result ? 1 : 0];
            }

            private int[] dfs(TreeNode root) {
                if (root == null) {
                    return new int[] {1 << 30, 1 << 30};
                }
                int x = root.val;
                if (x < 2) {
                    return new int[] {x, x ^ 1};
                }
                // 样例 1 中，观察本行执行后 l 的变化（节选）  [1,0] → [1,0] → [0,1] → [1,0]。
                var l = dfs(root.left);
                var r = dfs(root.right);
                int a = 0, b = 0;
                if (x == 2) {
                    a = l[0] + r[0];
                    b = Math.min(l[0] + r[1], Math.min(l[1] + r[0], l[1] + r[1]));
                } else if (x == 3) {
                    a = Math.min(l[0] + r[0], Math.min(l[0] + r[1], l[1] + r[0]));
                    b = l[1] + r[1];
                } else if (x == 4) {
                    a = Math.min(l[0] + r[0], l[1] + r[1]);
                    b = Math.min(l[0] + r[1], l[1] + r[0]);
                } else {
                    a = Math.min(l[1], r[1]);
                    b = Math.min(l[0], r[0]);
                }
                return new int[] {a, b};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2313, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2313,\"name\":\"minimumFlips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,4,2,null,1,1,1,0],true],\"expected\":2},{\"inputs\":[[0],false],\"expected\":0}]}";
}
