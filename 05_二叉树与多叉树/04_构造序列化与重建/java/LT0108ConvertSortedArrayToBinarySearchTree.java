package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;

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
 * LeetCode 108 · 将有序数组转换为二叉搜索树 / Convert Sorted Array to Binary Search Tree · Easy
 * 配套笔记  ../LT_0108_二叉树与多叉树_将有序数组转换为二叉搜索树.md
 * 数组中点分治构造平衡 BST。
 * 手算样例 1（参数列表 → 参考结果）  [[-10,-3,0,5,9]] → [0,-3,9,-10,null,5]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #83
 * https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/
 * 二分 + 递归、迭代 DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
 */
public class LT0108ConvertSortedArrayToBinarySearchTree {
    /**
     * 解法 1 · 二分 + 递归
     * 以 dfs(0, nums.length - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 有序数组本身就是一棵 BST 的中序序列。若总取左端或右端为根，树会退化成链，高度为 $n$，不满足高度平衡。 $n ≤ 10^4$。 区间中点作为根时，左右两侧元素个数至多相差 $1$，子树高度自然平衡。为此在 $[l,r]$ 上取中点建根，再递归左右半段。 我们设计一个递归函数 $dfs(l, r)$，表示当前待构造的二叉搜索树的节点值都在数组 $nums$ 的下标范围 $[l, r]$ 内。该函数返回构造出的二叉搜索树的根节点。 函数 $dfs(l, r)$ 的执行流程如下： 1. 如果 $l > r$，说明当前数组为空，返回 `null`。 2. 如果 $l ≤ r$，取数组中下标为 $mid = ⌊ \frac{l + r}{2} ⌋$ 的元素作为当前二叉搜索树的根节点，其中 $⌊ x ⌋$ 表示对 $x$ 向下取整。
     * 时间复杂度 O(n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;

            public TreeNode sortedArrayToBST(int[] nums) {
                this.nums = nums;
                return dfs(0, nums.length - 1);
            }

            private TreeNode dfs(int l, int r) {
                if (l > r) {
                    return null;
                }
                // 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 0 → 1 → 3。
                int mid = (l + r) >> 1;
                return new TreeNode(nums[mid], dfs(l, mid - 1), dfs(mid + 1, r));
            }
        }
    }

    /**
     * 解法 2 · 迭代 DFS
     * The recursive approach can be converted to an iterative one using an explicit stack. We store pending work items on the stack, where each item contains a node to be filled and the array bounds it should use. This simulates the recursive call stack and processes each subtree systematically without recursion.
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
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
            public TreeNode sortedArrayToBST(int[] nums) {
                if (nums.length == 0) {
                    return null;
                }

                TreeNode root = new TreeNode(0);
                Stack<int[]> stack = new Stack<>();
                Stack<TreeNode> nodes = new Stack<>();
                stack.push(new int[]{0, nums.length - 1});
                nodes.push(root);

                while (!stack.isEmpty()) {
                    int[] range = stack.pop();
                    TreeNode node = nodes.pop();
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 3 → 4 → 0。
                    int l = range[0], r = range[1];
                    int m = (l + r) / 2;
                    node.val = nums[m];

                    if (l <= m - 1) {
                        node.left = new TreeNode(0);
                        stack.push(new int[]{l, m - 1});
                        nodes.push(node.left);
                    }
                    if (m + 1 <= r) {
                        node.right = new TreeNode(0);
                        stack.push(new int[]{m + 1, r});
                        nodes.push(node.right);
                    }
                }

                return root;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public TreeNode sortedArrayToBST(int[] nums) {
            return build(nums, 0, nums.length - 1);
          }

          private TreeNode build(int[] nums, int l, int r) {
            // 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (l > r)
              return null;
            final int m = (l + r) / 2;
            return new TreeNode(nums[m], build(nums, l, m - 1), build(nums, m + 1, r));
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(108, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":108,\"name\":\"sortedArrayToBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-10,-3,0,5,9]],\"expected\":[0,-3,9,-10,null,5]},{\"inputs\":[[1,3]],\"expected\":[3,1]}]}";
}
