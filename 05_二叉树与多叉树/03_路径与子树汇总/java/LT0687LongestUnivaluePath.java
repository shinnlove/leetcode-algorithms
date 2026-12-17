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
 * LeetCode 687 · 最长同值路径 / Longest Univalue Path · Medium
 * 配套笔记  ../LT_0687_二叉树与多叉树_最长同值路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,5,1,1,5]] → 2
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1326
 * https://leetcode.cn/problems/longest-univalue-path/
 * DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0687.Longest%20Univalue%20Path/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/687.%20Longest%20Univalue%20Path
 */
public class LT0687LongestUnivaluePath {
    /**
     * 解法 1 · DFS
     * 同值路径可以在某节点拐弯，长度按边计。只做根到叶会漏掉「左右拼起来」的路径。 DFS 返回向下延伸的最长同值边数：孩子同值才加一，否则置 $0$。用 $l+r$ 更新全局答案，向上只传 $max(l,r)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0687.Longest%20Univalue%20Path/README.md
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
            private int ans;

            public int longestUnivaluePath(TreeNode root) {
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int l = dfs(root.left);
                int r = dfs(root.right);
                // 3. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 0 → 0 → 0。
                l = root.left != null && root.left.val == root.val ? l + 1 : 0;
                r = root.right != null && root.right.val == root.val ? r + 1 : 0;
                // 4. ans 是滚动维护的历史最大值。新候选 l + r 不能改进时保留原值。
                ans = Math.max(ans, l + r);
                return Math.max(l, r);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/687.%20Longest%20Univalue%20Path
     */
    public static class Method2 {
        public static class Solution {
          public int longestUnivaluePath(TreeNode root) {
            longestUnivaluePathDownFrom(root);
            return ans;
          }

          private int ans = 0;

          private int longestUnivaluePathDownFrom(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return 0;

            final int l = longestUnivaluePathDownFrom(root.left);
            final int r = longestUnivaluePathDownFrom(root.right);
            final int arrowLeft = root.left != null && root.left.val == root.val ? l + 1 : 0;
            final int arrowRight = root.right != null && root.right.val == root.val ? r + 1 : 0;
            // 2. ans 是滚动维护的历史最大值。新候选 arrowLeft + arrowRight 不能改进时保留原值。
            ans = Math.max(ans, arrowLeft + arrowRight);
            return Math.max(arrowLeft, arrowRight);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(687, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":687,\"name\":\"longestUnivaluePath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,5,1,1,5]],\"expected\":2},{\"inputs\":[[1,4,5,4,4,5]],\"expected\":2}]}";
}
