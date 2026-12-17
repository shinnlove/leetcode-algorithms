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
 * LeetCode 1022 · 从根到叶的二进制数之和 / Sum of Root To Leaf Binary Numbers · Easy
 * 配套笔记  ../LT_1022_二叉树与多叉树_从根到叶的二进制数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1,0,1]] → 22
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #604
 * https://leetcode.cn/problems/sum-of-root-to-leaf-binary-numbers/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1022.Sum%20of%20Root%20To%20Leaf%20Binary%20Numbers/README.md
 */
public class LT1022SumOfRootToLeafBinaryNumbers {
    /**
     * 解法 1 · 递归
     * 先列出根到叶的每条路径再把二进制转成整数相加， $n≤ 1000$ 可行，但路径要额外存储。从根走下时，路径值满足 $t≤ftarrow 2t+val$，到达叶子即可结算。 空节点贡献 $0$；左右皆空视为叶子，返回当前 $t$；否则把同一 $t$ 交给左右子树相加。 深度优先带着路径值下行，每个节点访问一次。 我们设计一个递归函数 $dfs(root, t)$，它接收两个参数：当前节点 $root$ 和当前节点的父节点对应的二进制数 $t$。函数的返回值是从当前节点到叶子节点的路径所表示的二进制数之和。答案即为 $dfs(root, 0)$。 递归函数的逻辑如下： - 如果当前节点 $root$ 为空，则返回 $0$，否则计算当前节点对应的二进制数 $t$，即 $t = t \ll 1 | root.val$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。对每个节点访问一次；递归栈需要 O(n) 的空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1022.Sum%20of%20Root%20To%20Leaf%20Binary%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumRootToLeaf(TreeNode root) {
                return dfs(root, 0);
            }

            private int dfs(TreeNode root, int x) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                x = x << 1 | root.val;
                if (root.left == root.right) {
                    return x;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(root.left, x) + dfs(root.right, x);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1022_sum_of_root_to_leaf_binary_numbers/Solution.java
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
            public int sumRootToLeaf(TreeNode root) {
                return sumRootToLeaf(root, 0);
            }

            private int sumRootToLeaf(TreeNode root, int sum) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 2 → 4 → 5。
                sum = 2 * sum + root.val;
                if (root.left == null && root.right == null) {
                    return sum;
                }
                return sumRootToLeaf(root.left, sum) + sumRootToLeaf(root.right, sum);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1022, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1022,\"name\":\"sumRootToLeaf\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,1,0,1,0,1]],\"expected\":22},{\"inputs\":[[0]],\"expected\":0}]}";
}
