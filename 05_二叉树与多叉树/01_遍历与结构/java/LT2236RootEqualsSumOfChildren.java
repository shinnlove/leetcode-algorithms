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
 * LeetCode 2236 · 判断根结点是否等于子结点之和 / Root Equals Sum of Children · Easy
 * 配套笔记  ../LT_2236_二叉树与多叉树_判断根结点是否等于子结点之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,4,6]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #914
 * https://leetcode.cn/problems/root-equals-sum-of-children/
 * 直接判断
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2236.Root%20Equals%20Sum%20of%20Children/README.md
 */
public class LT2236RootEqualsSumOfChildren {
    /**
     * 解法 1 · 直接判断
     * 树恰好三个节点。只需比较根值是否等于左右孩子之和，常数时间即可，不必遍历或递归。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2236.Root%20Equals%20Sum%20of%20Children/README.md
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
            public boolean checkTree(TreeNode root) {
                return root.val == root.left.val + root.right.val;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2236, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2236,\"name\":\"checkTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,4,6]],\"expected\":true},{\"inputs\":[[5,3,1]],\"expected\":false}]}";
}
