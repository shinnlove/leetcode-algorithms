package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;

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
 * LeetCode 272 · 最接近的二叉搜索树值 II / Closest Binary Search Tree Value II · Hard
 * 配套笔记  ../LT_0272_二叉树与多叉树_最接近的二叉搜索树值_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1],0.0,1] → [1]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1383
 * https://leetcode.cn/problems/closest-binary-search-tree-value-ii/
 * 题解实现、排序 With Custom Comparator、Traverse With 堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
 */
public class LT0272ClosestBinarySearchTreeValueIi {
    /**
     * 解法 1 · DFS
     * BST 中序为有序序列，与 $target$ 最近的 $k$ 个数在该序列上构成一段窗口。维护长度为 $k$ 的队列，中序填入。 窗口已满且当前值不再更近时，右侧只会更远，可以剪枝返回。
     * 中序搜索最多 n 个节点，维护 k 个候选与高 h 的调用栈，时间 O(n)，空间 O(k+h)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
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

            private List<Integer> ans;
            private double target;
            private int k;

            public List<Integer> closestKValues(TreeNode root, double target, int k) {
                ans = new LinkedList<>();
                this.target = target;
                this.k = k;
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                if (ans.size() < k) {
                    ans.add(root.val);
                } else {
                    if (Math.abs(root.val - target) >= Math.abs(ans.get(0) - target)) {
                        return;
                    }
                    ans.remove(0);
                    ans.add(root.val);
                }
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 排序 With Custom Comparator
     * The simplest approach is to collect all node values from the tree and then sort them based on their distance to the target. Once sorted, the first k elements are the closest values. This works because we just need the k values closest to the target, regardless of their original position in the tree.
     * 时间: O(n · log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> closestKValues(TreeNode root, double target, int k) {
                List<Integer> arr = new ArrayList<>();
                dfs(root, arr);

                Collections.sort(arr, (o1, o2) -> Math.abs(o1 - target) <= Math.abs(o2 - target) ? -1 : 1);

                return arr.subList(0, k);

            }

            public void dfs(TreeNode node, List<Integer> arr) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }

                arr.add(node.val);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, arr);
                dfs(node.right, arr);
            }
        }
    }

    /**
     * 解法 3 · Traverse With 堆
     * Instead of sorting all values, we can use a max-heap of size k to track the k closest values seen so far. As we traverse the tree, we compare each node's distance to the target with the farthest element in our heap. If the current node is closer, we replace the farthest element. This avoids sorting the entire array.
     * 时间: O(n · log k) 空间: O(n+k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> closestKValues(TreeNode root, double target, int k) {
                Queue<Integer> heap = new PriorityQueue<>((a, b) -> Math.abs(a - target) > Math.abs(b - target) ? -1: 1);
                dfs(root, heap, k);

                return new ArrayList<>(heap);
            }

            public void dfs(TreeNode node, Queue<Integer> heap, int k) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }

                heap.add(node.val);
                if (heap.size() > k) {
                    heap.remove();
                }

                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, heap, k);
                dfs(node.right, heap, k);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(272, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":272,\"name\":\"closestKValues\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1],0.0,1],\"expected\":[1]}]}";
}
