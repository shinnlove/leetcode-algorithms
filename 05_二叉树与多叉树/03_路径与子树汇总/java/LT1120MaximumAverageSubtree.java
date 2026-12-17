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
 * LeetCode 1120 · 子树的最大平均值 / Maximum Average Subtree · Medium
 * 配套笔记  ../LT_1120_二叉树与多叉树_子树的最大平均值.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,6,1]] → 6.0
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1711
 * https://leetcode.cn/problems/maximum-average-subtree/
 * 递归、Postorder Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1120.Maximum%20Average%20Subtree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-average-subtree.md
 */
public class LT1120MaximumAverageSubtree {
    /**
     * 解法 1 · 递归
     * 子树平均值依赖该子树的结点之和与结点数，二者都需自底向上汇总。若对每个结点再扫一遍子树，总时间达平方级。 一次后序 DFS 返回 $(\text{和}, \text{个数})$，当前结点的平均值即可当场更新全局答案，再把二者交给父结点。整棵树只遍历一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1120.Maximum%20Average%20Subtree/README.md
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
            private double ans;

            public double maximumAverageSubtree(TreeNode root) {
                dfs(root);
                return ans;
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[2];
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                var l = dfs(root.left);
                var r = dfs(root.right);
                // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  6 → 1 → 12。
                int s = root.val + l[0] + r[0];
                int n = 1 + l[1] + r[1];
                // 4. ans 是滚动维护的历史最大值。新候选 s * 1.0 / n 不能改进时保留原值。
                ans = Math.max(ans, s * 1.0 / n);
                return new int[] {s, n};
            }
        }
    }

    /**
     * 解法 2 · Postorder Traversal
     * To find the subtree with the maximum average, we need to know each subtree's sum and node count. A key observation is that a subtree's values depend entirely on its children's values. This makes postorder traversal the natural choice: we process children first, then use their results to compute the parent's values. For each node, we track three things: the number of nodes in its subtree, the sum of values in its subtree, an…
     * 时间: O(N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-average-subtree.md
     */
    public static class Method2 {
        public static class Solution {
            // for each node in the tree, we will maintain three values
            class State {
                // count of nodes in the subtree
                int nodeCount;

                // sum of values in the subtree
                int valueSum;

                // max average found in the subtree
                double maxAverage;

                State(int nodes, int sum, double maxAverage) {
                    this.nodeCount = nodes;
                    this.valueSum = sum;
                    this.maxAverage = maxAverage;
                }
            }

            public double maximumAverageSubtree(TreeNode root) {
                return maxAverage(root).maxAverage;
            }

            State maxAverage(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new State(0, 0, 0);
                }

                // postorder traversal, solve for both child nodes first.
                State left = maxAverage(root.left);
                State right = maxAverage(root.right);

                // now find nodeCount, valueSum and maxAverage for current node `root`
                int nodeCount = left.nodeCount + right.nodeCount + 1;
                // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  6 → 1 → 12。
                int sum = left.valueSum + right.valueSum + root.val;
                double maxAverage = Math.max(
                        (1.0 * (sum)) / nodeCount, // average for current node
                        Math.max(right.maxAverage, left.maxAverage) // max average from child nodes
                );

                return new State(nodeCount, sum, maxAverage);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1120, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1120,\"name\":\"maximumAverageSubtree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,6,1]],\"expected\":6.0}]}";
}
