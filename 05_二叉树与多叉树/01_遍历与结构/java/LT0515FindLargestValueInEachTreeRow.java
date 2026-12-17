package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 515 · 在每个树行中找最大值 / Find Largest Value in Each Tree Row · Medium
 * 配套笔记  ../LT_0515_二叉树与多叉树_在每个树行中找最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,5,3,null,9]] → [1,3,9]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #703
 * https://leetcode.cn/problems/find-largest-value-in-each-tree-row/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0515.Find%20Largest%20Value%20in%20Each%20Tree%20Row/README.md
 */
public class LT0515FindLargestValueInEachTreeRow {
    /**
     * 解法 1 · BFS
     * 每一层的最大值可在层序遍历时当场求出。将根入队，按层弹出，维护本层最大值并加入孩子。 一层处理完就得到一个答案。空树直接返回空列表。时间与节点数成正比。 我们定义一个队列 $q$，将根节点放入队列中。每次从队列中取出当前层的所有节点，找出最大值，然后将下一层的所有节点放入队列中，直到队列为空。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0515.Find%20Largest%20Value%20in%20Each%20Tree%20Row/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> largestValues(TreeNode root) {
                // 每一层的最大值可在层序遍历时当场求出。将根入队，按层弹出，维护本层最大值并加入孩子。 一层处理完就得到一个答案。空树直接返回空列表。时间与节点数成正比。
                List<Integer> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    int t = q.peek().val;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        TreeNode node = q.poll();
                        // 2. t 是滚动维护的历史最大值。新候选 node.val 不能改进时保留原值。
                        t = Math.max(t, node.val);
                        if (node.left != null) {
                            // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(3)] → [树节点(2),树节点(5)]。
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                    ans.add(t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * BFS 按层很自然，但需要队列。DFS 只要带着深度往下走：深度等于答案长度时追加，否则与已有值取最大。 先序保证每一层第一次到达时创建槽位。额外空间是递归深度，结果与层序相同。 DFS 先序遍历，找每个深度最大的节点值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0515.Find%20Largest%20Value%20in%20Each%20Tree%20Row/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> largestValues(TreeNode root) {
                // BFS 按层很自然，但需要队列。DFS 只要带着深度往下走：深度等于答案长度时追加，否则与已有值取最大。 先序保证每一层第一次到达时创建槽位。额外空间是递归深度，结果与层序相同。
                dfs(root, 0);
                return ans;
            }

            private void dfs(TreeNode root, int curr) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (curr == ans.size()) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3] → [1,3,5]。
                    ans.add(root.val);
                } else {
                    ans.set(curr, Math.max(ans.get(curr), root.val));
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, curr + 1);
                dfs(root.right, curr + 1);
            }
        }
    }


    /**
     * 解法 3 · 迭代 深度优先搜索
     * The recursive DFS can be converted to an iterative approach using a stack. Each stack entry stores both the node and its level. This avoids recursion overhead while maintaining the same logic.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-largest-value-in-each-tree-row.md
     */
    public static class Method3 {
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
            public List<Integer> largestValues(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return new ArrayList<>();

                List<Integer> res = new ArrayList<>();
                Stack<Pair<TreeNode, Integer>> stack = new Stack<>();
                stack.push(new Pair<>(root, 0));
                while (!stack.isEmpty()) {
                    Pair<TreeNode, Integer> p = stack.pop();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(3) → 树节点(5) → 树节点(3)。
                    TreeNode node = p.getKey();
                    int level = p.getValue();
                    if (level == res.size()) {
                        res.add(node.val);
                    } else {
                        res.set(level, Math.max(res.get(level), node.val));
                    }

                    if (node.right != null) stack.push(new Pair<>(node.right, level + 1));
                    if (node.left != null) stack.push(new Pair<>(node.left, level + 1));
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(515, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":515,\"name\":\"largestValues\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,5,3,null,9]],\"expected\":[1,3,9]},{\"inputs\":[[1,2,3]],\"expected\":[1,3]}]}";
}
