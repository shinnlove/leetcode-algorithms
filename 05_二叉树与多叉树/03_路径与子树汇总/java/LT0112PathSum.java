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
 * LeetCode 112 · 路径总和 / Path Sum · Easy
 * 配套笔记  ../LT_0112_二叉树与多叉树_路径总和.md
 * 只认可根到叶路径的目标和。
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,8,11,null,13,4,7,2,null,null,null,1],22] → true
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #209
 * https://leetcode.cn/problems/path-sum/
 * 递归、广度优先搜索、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0112.Path%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-sum.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/112.%20Path%20Sum
 */
public class LT0112PathSum {
    /**
     * 解法 1 · 递归
     * 需要判断是否存在根到叶子的路径，其节点和等于目标。枚举所有路径再求和， $n ≤ 5000$ 可行，但路径复制有额外开销。 沿递归向下累加当前和，只有到达叶子时才判断是否命中。左右两边有一边成功即可，不必保存整条路径。 从根节点开始，递归地对树进行遍历，并在遍历过程中更新节点的值为从根节点到该节点的路径和。当遍历到叶子节点时，判断该路径和是否等于目标值，如果相等则返回 `true`，否则返回 `false`。
     * 时间复杂度 O(n)。其中 n 是二叉树的节点数。对每个节点访问一次。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0112.Path%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasPathSum(TreeNode root, int targetSum) {
                return dfs(root, targetSum);
            }

            private boolean dfs(TreeNode root, int s) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return false;
                }
                // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  17 → 13 → 2 → -5。
                s -= root.val;
                if (root.left == null && root.right == null && s == 0) {
                    return true;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(root.left, s) || dfs(root.right, s);
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * `bfs` explores the tree level by level. We use a queue to store each node along with the remaining sum needed. When we reach a leaf, we check if the target has been met. BFS guarantees we explore all paths systematically.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-sum.md
     */
    public static class Method2 {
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
            public boolean hasPathSum(TreeNode root, int targetSum) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return false;

                Queue<TreeNode> nodeQueue = new LinkedList<>();
                Queue<Integer> sumQueue = new LinkedList<>();
                nodeQueue.add(root);
                sumQueue.add(targetSum - root.val);

                while (!nodeQueue.isEmpty()) {
                    TreeNode node = nodeQueue.poll();
                    // 2. 样例 1 中，观察本行执行后 currSum 的变化（节选）  17 → 13 → 9 → 2。
                    int currSum = sumQueue.poll();

                    if (node.left == null && node.right == null && currSum == 0) {
                        return true;
                    }

                    if (node.left != null) {
                        nodeQueue.add(node.left);
                        sumQueue.add(currSum - node.left.val);
                    }

                    if (node.right != null) {
                        nodeQueue.add(node.right);
                        sumQueue.add(currSum - node.right.val);
                    }
                }

                return false;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/112.%20Path%20Sum
     */
    public static class Method3 {
        public static class Solution {
          public boolean hasPathSum(TreeNode root, int sum) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return false;
            if (root.val == sum && root.left == null && root.right == null)
              return true;
            return                                       //
                hasPathSum(root.left, sum - root.val) || //
                hasPathSum(root.right, sum - root.val);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(112, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":112,\"name\":\"hasPathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,8,11,null,13,4,7,2,null,null,null,1],22],\"expected\":true},{\"inputs\":[[1,2,3],5],\"expected\":false},{\"inputs\":[[],0],\"expected\":false}]}";
}
