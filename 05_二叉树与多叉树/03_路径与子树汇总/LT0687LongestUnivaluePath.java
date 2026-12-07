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
                if (root == null) {
                    return 0;
                }
                int l = dfs(root.left);
                int r = dfs(root.right);
                l = root.left != null && root.left.val == root.val ? l + 1 : 0;
                r = root.right != null && root.right.val == root.val ? r + 1 : 0;
                ans = Math.max(ans, l + r);
                return Math.max(l, r);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return Math.max(arrowLeft, arrowRight)` 给出了这一版最终取值的位置。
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
            if (root == null)
              return 0;

            final int l = longestUnivaluePathDownFrom(root.left);
            final int r = longestUnivaluePathDownFrom(root.right);
            final int arrowLeft = root.left != null && root.left.val == root.val ? l + 1 : 0;
            final int arrowRight = root.right != null && root.right.val == root.val ? r + 1 : 0;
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
