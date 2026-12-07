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
 * LeetCode 298 · 二叉树最长连续序列 / Binary Tree Longest Consecutive Sequence · Medium
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #583
 * https://leetcode.cn/problems/binary-tree-longest-consecutive-sequence/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0298.Binary%20Tree%20Longest%20Consecutive%20Sequence/README.md
 */
public class LT0298BinaryTreeLongestConsecutiveSequence {
    /**
     * 解法 1 · DFS
     * 连续路径是父到子相差 $1$ 的下行链。后序得到左右连续长度，仅当孩子值恰好比根大 $1$ 时才能接上，否则从本结点重新计 $1$。 $dfs$ 返回以当前结点开头的最长连续长度，并全局更新答案。 我们设计一个函数 $dfs(root)$，表示以 $root$ 为连续序列的第一个节点的最长连续序列路径长度。 函数 $dfs(root)$ 的执行过程如下： 如果 $root$ 为空，那么返回 $0$。 否则，我们递归计算 $root$ 的左右子节点，分别得到 $l$ 和 $r$，如果 $root$ 的左子节点和 $root$ 连续，那么 $l$ 的值加 $1$，否则置 $l$ 为 $1$；如果 $root$ 的右子节点和 $root$ 连续，那么 $r$ 的值加 $1$，否则置 $r$ 为 $1$。 然后我们更新答案为 $ans = max(ans, l, r)$，并返回 $max(l, r)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0298.Binary%20Tree%20Longest%20Consecutive%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;

            public int longestConsecutive(TreeNode root) {
                // 连续路径是父到子相差 1 的下行链。后序得到左右连续长度，仅当孩子值恰好比根大 1 时才能接上，否则从本结点重新计 1。 dfs 返回以当前结点开头的最长连续长度，并全局更新答案。
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int l = dfs(root.left) + 1;
                int r = dfs(root.right) + 1;
                if (root.left != null && root.left.val - root.val != 1) {
                    l = 1;
                }
                if (root.right != null && root.right.val - root.val != 1) {
                    r = 1;
                }
                int t = Math.max(l, r);
                ans = Math.max(ans, t);
                return t;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(298, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":298,\"name\":\"longestConsecutive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,null,null,5]],\"expected\":3},{\"inputs\":[[2,null,3,2,null,1]],\"expected\":2}]}";
}
