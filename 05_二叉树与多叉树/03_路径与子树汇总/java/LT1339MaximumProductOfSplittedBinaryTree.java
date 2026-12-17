package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.List;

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
 * LeetCode 1339 · 分裂二叉树的最大乘积 / Maximum Product of Splitted Binary Tree · Medium
 * 配套笔记  ../LT_1339_二叉树与多叉树_分裂二叉树的最大乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 110
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #629
 * https://leetcode.cn/problems/maximum-product-of-splitted-binary-tree/
 * 两次 DFS、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1339.Maximum%20Product%20of%20Splitted%20Binary%20Tree/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/174/c/1339.md
 */
public class LT1339MaximumProductOfSplittedBinaryTree {
    /**
     * 解法 1 · 两次 DFS
     * 删一条边把树分成两棵，最大化子树和之积。枚举边时若每次重算两棵和，会到平方级。整树和 $s$ 固定后，一条边对应的乘积就是 $t × (s-t)$，其中 $t$ 是一侧子树和。先 DFS 求 $s$，再 DFS 枚举每个子树和并更新乘积。 我们可以用两次 DFS 来解决这个问题。 第一次，我们用一个 $sum(root)$ 函数递归求出整棵树所有节点的和，记为 $s$。 第二次，我们用一个 $dfs(root)$ 函数递归遍历每个节点，求出以当前节点为根的子树的节点和 $t$，那么当前节点与其父节点分裂后两棵子树的节点和分别为 $t$ 和 $s - t$，它们的乘积为 $t × (s - t)$，我们遍历所有节点，求出乘积的最大值，即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1339.Maximum%20Product%20of%20Splitted%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private long ans;
            private long s;

            public int maxProduct(TreeNode root) {
                // 删一条边把树分成两棵，最大化子树和之积。枚举边时若每次重算两棵和，会到平方级。整树和 s 固定后，一条边对应的乘积就是 t \times (s-t)，其中 t 是一侧子树和。先 DFS 求 s，再 DFS 枚举每个子树和并更新乘积。
                final int mod = (int) 1e9 + 7;
                s = sum(root);
                dfs(root);
                return (int) (ans % mod);
            }

            private long dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                long t = root.val + dfs(root.left) + dfs(root.right);
                if (t < s) {
                    // 3. ans 是滚动维护的历史最大值。新候选 t * (s - t) 不能改进时保留原值。
                    ans = Math.max(ans, t * (s - t));
                }
                return t;
            }

            private long sum(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                return root.val + sum(root.left) + sum(root.right);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/174/c/1339.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private long ans = 0;

            public int maxProduct(TreeNode root) {
                int total = dfs1(root);
                dfs2(root, total);
                return (int) (ans % MOD);
            }

            private int dfs1(TreeNode node) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return 0;
                }
                return node.val + dfs1(node.left) + dfs1(node.right);
            }

            private int dfs2(TreeNode node, int total) {
                if (node == null) {
                    return 0;
                }
                int s = node.val + dfs2(node.left, total) + dfs2(node.right, total);
                // 2. ans 是滚动维护的历史最大值。新候选 (long) s * (total - s) 不能改进时保留原值。
                ans = Math.max(ans, (long) s * (total - s));
                return s;
            }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1339.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxProduct(TreeNode root) {
            Set<Long> set = new HashSet<>();
            long total = postOrder(root, set);
            long result = 0L;
            for (long sum : set) {
                // 1. result 是滚动维护的历史最大值。新候选 sum * (total - sum) 不能改进时保留原值。
                result = Math.max(result, sum * (total - sum));
            }
            return (int) (result % 1000000007);
        }

        private long postOrder(TreeNode root, Set<Long> set) {
            // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return 0;
            }
            // 3. 样例 1 中，观察本行执行后 leftSum 的变化（节选）  0 → 4 → 0 → 11。
            long leftSum = postOrder(root.left, set);
            long rightSum = postOrder(root.right, set);
            long sum = root.val + leftSum + rightSum;
            set.add(sum);
            return sum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1339, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1339,\"name\":\"maxProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6]],\"expected\":110},{\"inputs\":[[1,null,2,3,4,null,null,5,6]],\"expected\":90}]}";
}
