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
 * LeetCode 250 · 统计同值子树 / Count Univalue Subtrees · Medium
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1425
 * https://leetcode.cn/problems/count-univalue-subtrees/
 * 递归、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0250.Count%20Univalue%20Subtrees/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/250.%20Count%20Univalue%20Subtrees
 */
public class LT0250CountUnivalueSubtrees {
    /**
     * 解法 1 · 递归
     * 一棵子树是单值，当且仅当左右子树都是单值且根值与孩子相同。自底向上一次遍历即可计数。 $dfs$ 返回该子树是否单值：左右皆真且两侧值（空则视作根值）等于根时，答案加一并返回真。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0250.Count%20Univalue%20Subtrees/README.md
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

            public int countUnivalSubtrees(TreeNode root) {
                dfs(root);
                return ans;
            }

            private boolean dfs(TreeNode root) {
                if (root == null) {
                    return true;
                }
                boolean l = dfs(root.left);
                boolean r = dfs(root.right);
                if (!l || !r) {
                    return false;
                }
                int a = root.left == null ? root.val : root.left.val;
                int b = root.right == null ? root.val : root.right.val;
                if (a == b && b == root.val) {
                    ++ans;
                    return true;
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return false` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/250.%20Count%20Univalue%20Subtrees
     */
    public static class Method2 {
        public static class Solution {
          public int countUnivalSubtrees(TreeNode root) {
            isUnival(root, Integer.MAX_VALUE);
            return ans;
          }

          private int ans = 0;

          private boolean isUnival(TreeNode root, int val) {
            if (root == null)
              return true;

            if (isUnival(root.left, root.val) & isUnival(root.right, root.val)) {
              ++ans;
              return root.val == val;
            }

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(250, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":250,\"name\":\"countUnivalSubtrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,1,5,5,5,null,5]],\"expected\":4},{\"inputs\":[[]],\"expected\":0},{\"inputs\":[[5,5,5,5,5,null,5]],\"expected\":6}]}";
}
