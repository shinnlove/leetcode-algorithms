package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;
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
 * LeetCode 1382 · 将二叉搜索树变平衡 / Balance a Binary Search Tree · Medium
 * 配套笔记  ../LT_1382_二叉树与多叉树_将二叉搜索树变平衡.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,2,null,3,null,4,null,null]] → [2,1,3,null,null,null,4]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #689
 * https://leetcode.cn/problems/balance-a-binary-search-tree/
 * 中序遍历 + 构造平衡二叉树、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1382.Balance%20a%20Binary%20Search%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1382.%20Balance%20a%20Binary%20Search%20Tree
 */
public class LT1382BalanceABinarySearchTree {
    /**
     * 解法 1 · 中序遍历 + 构造平衡二叉树
     * 把 BST 改造成平衡树，中序序列不变。中序得到有序数组后，每次取中点为根、左右区间递归建树，高度即为 $log n$，仍是一棵 BST。 由于原树是一棵二叉搜索树，因此我们可以将其中序遍历的结果保存在一个数组 $nums$ 中，然后我们设计一个函数 $build(i, j)$，它用来构造 $nums$ 中下标范围 $[i, j]$ 内的平衡二叉搜索树，那么答案就是 $build(0, |nums| - 1)$。 函数 $build(i, j)$ 的执行逻辑如下： - 如果 $i > j$，那么平衡二叉搜索树为空，返回空节点； - 否则，我们取 $mid = (i + j) / 2$ 作为根节点，然后递归构建左子树和右子树，返回根节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1382.Balance%20a%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> nums = new ArrayList<>();

            public TreeNode balanceBST(TreeNode root) {
                // 把 BST 改造成平衡树，中序序列不变。中序得到有序数组后，每次取中点为根、左右区间递归建树，高度即为 \log n，仍是一棵 BST。
                dfs(root);
                return build(0, nums.size() - 1);
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                nums.add(root.val);
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }

            private TreeNode build(int i, int j) {
                if (i > j) {
                    return null;
                }
                // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 0 → 2 → 3。
                int mid = (i + j) >> 1;
                TreeNode left = build(i, mid - 1);
                TreeNode right = build(mid + 1, j);
                return new TreeNode(nums.get(mid), left, right);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1382.%20Balance%20a%20Binary%20Search%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode balanceBST(TreeNode root) {
            List<Integer> nums = new ArrayList<>();
            inorder(root, nums);
            return build(nums, 0, nums.size() - 1);
          }

          private void inorder(TreeNode root, List<Integer> nums) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return;
            inorder(root.left, nums);
            // 2. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
            nums.add(root.val);
            inorder(root.right, nums);
          }

          // Same as 108. Convert Sorted Array to Binary Search Tree
          private TreeNode build(List<Integer> nums, int l, int r) {
            if (l > r)
              return null;
            final int m = (l + r) / 2;
            return new TreeNode(nums.get(m), build(nums, l, m - 1), build(nums, m + 1, r));
          }
        }
    }


    /**
     * 解法 3 · 中序、递归
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1382_balance_a_binary_search_tree/Solution.java
     */
    public static class Method3 {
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
            public TreeNode balanceBST(TreeNode root) {
                List<Integer> inorder = inorder(root, new ArrayList<>());
                return dfs(inorder, 0, inorder.size() - 1);
            }

            private List<Integer> inorder(TreeNode root, List<Integer> list) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return list;
                }
                inorder(root.left, list);
                // 2. 样例 1 中，观察本行执行后 list 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                list.add(root.val);
                return inorder(root.right, list);
            }

            private TreeNode dfs(List<Integer> nums, int start, int end) {
                if (end < start) {
                    return null;
                }
                int mid = (start + end) / 2;
                TreeNode root = new TreeNode(nums.get(mid));
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(nums, start, mid - 1);
                root.right = dfs(nums, mid + 1, end);
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1382, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1382,\"name\":\"balanceBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,2,null,3,null,4,null,null]],\"expected\":[2,1,3,null,null,null,4]},{\"inputs\":[[2,1,3]],\"expected\":[2,1,3]}]}";
}
