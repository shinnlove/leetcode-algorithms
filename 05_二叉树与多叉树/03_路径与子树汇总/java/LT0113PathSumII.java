package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 113 · 路径总和 II / Path Sum II · Medium
 * 配套笔记  ../LT_0113_二叉树与多叉树_路径总和_II.md
 * 要返回所有路径，回溯时恢复路径状态。
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,8,11,null,13,4,7,2,null,null,5,1],22] → [[5,4,11,2],[5,8,4,5]]
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #299
 * https://leetcode.cn/problems/path-sum-ii/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0113.Path%20Sum%20II/README.md
 */
public class LT0113PathSumII {
    /**
     * 解法 1 · DFS
     * 与「路径总和」不同，这里要列出每一条和为 $targetSum$ 的根到叶子路径。 $n ≤ 5000$，最坏每条路径都要复制进答案，时间可达 $O(n^2)$。 深度优先向下走时把节点压入当前路径并累加和，到达叶子且和相等则拷贝一份；回溯时弹出，以便左右分支共用同一缓冲区。 我们从根节点开始，递归遍历所有从根节点到叶子节点的路径，并记录路径和。当遍历到叶子节点时，如果此时路径和等于 $targetSum$，则将此路径加入答案。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0113.Path%20Sum%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();

            public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
                // 与「路径总和」不同，这里要列出每一条和为 targetSum 的根到叶子路径。 n \le 5000，最坏每条路径都要复制进答案，时间可达 O(n^2)。 深度优先向下走时把节点压入当前路径并累加和，到达叶子且和相等则拷贝一份；回溯时弹出，以便左右分支共用同一缓冲区。
                dfs(root, targetSum);
                return ans;
            }

            private void dfs(TreeNode root, int s) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  17 → 13 → 2 → -5。
                s -= root.val;
                t.add(root.val);
                if (root.left == null && root.right == null && s == 0) {
                    ans.add(new ArrayList<>(t));
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, s);
                dfs(root.right, s);
                t.remove(t.size() - 1);
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 含路径复制时总时间 O(nh)，所有返回路径的总长另计。路径栈 O(h)，若保留多条路径或中间字符串，最多 O(nh)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0113_path_sum_ii/Solution.java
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
            public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
                List<List<Integer>> res = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return res;
                }
                recur(res, new ArrayList<>(), 0, targetSum, root);
                return res;
            }

            private void recur(
                    List<List<Integer>> res, ArrayList<Integer> al, int sum, int targetSum, TreeNode root) {
                if (root == null) {
                    return;
                }
                al.add(root.val);
                // 2. 本轮对 sum 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += root.val;
                if (sum == targetSum && root.left == null && root.right == null) {
                    res.add(new ArrayList<>(al));
                }
                recur(res, al, sum, targetSum, root.left);
                recur(res, al, sum, targetSum, root.right);
                // 3. 样例 1 中，观察本行执行后 al 的变化（节选）  [5,4,11] → [5,4,11] → [5,4] → [5]。
                al.remove(al.size() - 1);
            }
        }
    }


    /**
     * 解法 3 · 递归
     * 含路径复制时总时间 O(nh)，所有返回路径的总长另计。路径栈 O(h)，若保留多条路径或中间字符串，最多 O(nh)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/12-Backtracking-And-DFS/Type-1-Basic/0113-path-sum-ii/src/Solution3.java
     */
    public static class Method3 {
        public static class Solution {

            public List<List<Integer>> pathSum(TreeNode root, int sum) {
                List<List<Integer>> res = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return res;
                }

                // Java 文档中 Stack 类建议使用 Deque 代替 Stack，注意：只使用栈的相关接口
                Deque<Integer> path = new ArrayDeque<>();
                dfs(root, sum, path, res);
                return res;
            }

            private void dfs(TreeNode node, int sum, Deque<Integer> path, List<List<Integer>> res) {
                // 递归终止条件 1
                if (node == null) {
                    return;
                }

                // 递归终止条件 2
                if (node.val == sum && node.left == null && node.right == null) {
                    // 当前结点的值还没添加到列表中，所以要先添加，然后再移除
                    path.addLast(node.val);
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[5,4,11,2]] → [[5,4,11,2],[5,8,4,5]]。
                    res.add(new ArrayList<>(path));
                    path.removeLast();
                    return;
                }

                path.addLast(node.val);
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, sum - node.val, path, res);
                // 进入左右分支的 path 是一样的，这里不用写下面两行
                // path.removeLast();
                // path.addLast(node.val);
                dfs(node.right, sum - node.val, path, res);
                path.removeLast();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(113, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":113,\"name\":\"pathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,8,11,null,13,4,7,2,null,null,5,1],22],\"expected\":[[5,4,11,2],[5,8,4,5]]},{\"inputs\":[[1,2,3],5],\"expected\":[]},{\"inputs\":[[1,2],0],\"expected\":[]}]}";
}
