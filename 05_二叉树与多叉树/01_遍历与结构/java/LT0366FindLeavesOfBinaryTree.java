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
 * LeetCode 366 · 寻找二叉树的叶子节点 / Find Leaves of Binary Tree · Medium
 * 配套笔记  ../LT_0366_二叉树与多叉树_寻找二叉树的叶子节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [[4,5,3],[2],[1]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1091
 * https://leetcode.cn/problems/find-leaves-of-binary-tree/
 * DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0366.Find%20Leaves%20of%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/366.%20Find%20Leaves%20of%20Binary%20Tree
 */
public class LT0366FindLeavesOfBinaryTree {
    /**
     * 解法 1 · DFS
     * 反复摘掉当前叶子，按摘取轮次分组。模拟删除需多次遍历。结点被摘的轮次等于它到叶子的高度。 后序求高度 $h=max(\text{左},\text{右})$，把结点放入 $ans[h]$，返回 $h+1$。同一高度在同一轮被摘。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0366.Find%20Leaves%20of%20Binary%20Tree/README.md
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
            private List<List<Integer>> ans = new ArrayList<>();

            public List<List<Integer>> findLeaves(TreeNode root) {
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
                // 3. 样例 1 中，观察本行执行后 h 的变化（节选）  0 → 0 → 1 → 0。
                int h = Math.max(l, r);
                if (ans.size() == h) {
                    ans.add(new ArrayList<>());
                }
                ans.get(h).add(root.val);
                return h + 1;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/366.%20Find%20Leaves%20of%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> findLeaves(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            depth(root, ans);
            return ans;
          }

          // Returns the depth of the root (0-indexed).
          private int depth(TreeNode root, List<List<Integer>> ans) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return -1;

            final int l = depth(root.left, ans);
            final int r = depth(root.right, ans);
            final int h = 1 + Math.max(l, r);
            if (ans.size() == h) // Meet a leaf.
              ans.add(new ArrayList<>());

            ans.get(h).add(root.val);
            return h;
          }
        }
    }


    /**
     * 解法 3 · 深度优先搜索 (深度优先搜索) with 排序
     * Leaves are nodes with no children, and they have height `0`. Their parents have height `1`, and so on. If we compute the height of each node (where height is the distance to the farthest leaf in its subtree), nodes with the same height should be grouped together. By collecting all (height, value) pairs and sorting by height, we can form the required groups.
     * 时间: O(N log N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-leaves-of-binary-tree.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Pair<Integer, Integer>> pairs;

            private int getHeight(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return -1;

                // first calculate the height of the left and right children
                int leftHeight = getHeight(root.left);
                // 2. 样例 1 中，观察本行执行后 rightHeight 的变化（节选）  -1 → -1 → 0 → -1。
                int rightHeight = getHeight(root.right);

                // based on the height of the left and right children, obtain the height of the current (parent) node
                int currHeight = Math.max(leftHeight, rightHeight) + 1;

                // collect the pair -> (height, val)
                this.pairs.add(new Pair<Integer, Integer>(currHeight, root.val));

                // return the height of the current node
                return currHeight;
            }

            public List<List<Integer>> findLeaves(TreeNode root) {
                this.pairs = new ArrayList<>();

                getHeight(root);

                // sort all the (height, val) pairs
                Collections.sort(this.pairs, Comparator.comparing(p -> p.getKey()));

                int n = this.pairs.size(), height = 0, i = 0;

                List<List<Integer>> solution = new ArrayList<>();

                while (i < n) {
                    List<Integer> nums = new ArrayList<>();
                    while (i < n && this.pairs.get(i).getKey() == height) {
                        nums.add(this.pairs.get(i).getValue());
                        i++;
                    }
                    solution.add(nums);
                    height++;
                }
                return solution;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(366, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":366,\"name\":\"findLeaves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":[[4,5,3],[2],[1]]},{\"inputs\":[[1]],\"expected\":[[1]]}]}";
}
