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
                if (root == null) {
                    return 0;
                }
                x = x << 1 | root.val;
                if (root.left == root.right) {
                    return x;
                }
                return dfs(root.left, x) + dfs(root.right, x);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return sumRootToLeaf(root.left, sum) + sumRootToLeaf(root.right, sum)` 给出了这一版最终取值的位置。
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
                if (root == null) {
                    return 0;
                }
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
