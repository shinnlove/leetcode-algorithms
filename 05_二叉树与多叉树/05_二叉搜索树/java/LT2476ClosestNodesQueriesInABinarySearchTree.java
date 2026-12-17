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
 * LeetCode 2476 · 二叉搜索树最近节点查询 / Closest Nodes Queries in a Binary Search Tree · Medium
 * 配套笔记  ../LT_2476_二叉树与多叉树_二叉搜索树最近节点查询.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,2,13,1,4,9,15,null,null,null,null,null,null,14],[2,5,16]] → [[2,2],[4,6],[15,-1]]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1645
 * https://leetcode.cn/problems/closest-nodes-queries-in-a-binary-search-tree/
 * 中序遍历 + 二分查找、显式栈深搜, 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-nodes-queries-in-a-binary-search-tree.cpp
 */
public class LT2476ClosestNodesQueriesInABinarySearchTree {
    /**
     * 解法 1 · 中序遍历 + 二分查找
     * BST 中序即为有序数组。 $n,q ≤ 10^5$，对每个查询在有序数组上二分：不超过 $x$ 的最大者与不小于 $x$ 的最小者，越界填 $-1$。
     * 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是二叉搜索树中的节点数和查询数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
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
            private List<Integer> nums = new ArrayList<>();

            public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
                dfs(root);
                List<List<Integer>> ans = new ArrayList<>();
                for (int x : queries) {
                    int i = Collections.binarySearch(nums, x + 1);
                    int j = Collections.binarySearch(nums, x);
                    i = i < 0 ? -i - 2 : i - 1;
                    j = j < 0 ? -j - 1 : j;
                    // 1. 样例 1 中，观察本行执行后 mi 的变化（节选）  2 → 4 → 15。
                    int mi = i >= 0 && i < nums.size() ? nums.get(i) : -1;
                    int mx = j >= 0 && j < nums.size() ? nums.get(j) : -1;
                    ans.add(List.of(mi, mx));
                }
                return ans;
            }

            private void dfs(TreeNode root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                nums.add(root.val);
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 显式栈深搜, 二分查找
     * 时间 O(n + qlogn)，空间 O(n)；时间 O(n + qlog n)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2476.%20Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
            List<List<Integer>> ans = new ArrayList<>();
            List<Integer> sortedVals = new ArrayList<>();

            inorder(root, sortedVals);

            for (final int query : queries) {
              final int i = firstGreaterEqual(sortedVals, query);
              // query is presented in the tree, so just use {query, query}.
              if (i != sortedVals.size() && sortedVals.get(i) == query)
                ans.add(Arrays.asList(query, query));
              // query isn't presented in the tree, so find the cloest one if possible.
              else
                ans.add(Arrays.asList(i == 0 ? -1 : sortedVals.get(i - 1),
                                      i == sortedVals.size() ? -1 : sortedVals.get(i)));
            }

            return ans;
          }

          // Walks the BST to collect the sorted numbers.
          private void inorder(TreeNode root, List<Integer> sortedVals) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return;
            inorder(root.left, sortedVals);
            // 2. 样例 1 中，观察本行执行后 sortedVals 的变化（节选）  [1] → [1,2] → [1,2,4] → [1,2,4,6]。
            sortedVals.add(root.val);
            inorder(root.right, sortedVals);
          }

          private int firstGreaterEqual(List<Integer> A, int target) {
            final int i = Collections.binarySearch(A, target);
            return i < 0 ? -i - 1 : i;
          }
        }
    }


    /**
     * 解法 3 · 深度优先搜索、二分查找
     * 首先，题目没说二叉搜索树是平衡的，最坏情况下这棵树是一条链，此时单次询问的复杂度是 $O(n)$ 的，其中 $n$ 为二叉搜索树的节点个数。 为了加快回答询问的速度，可以通过一次 94. 二叉树的中序遍历 得到有一个严格递增数组 $a$，再在 $a$ 上做二分查找，就可以做到单次询问 $O(log n)$ 的时间了。 关于二分查找的原理，请看【基础算法精讲 04】。 设 $j$ 是大于等于 $q=queries_i$ 的第一个数的下标，如果不存在则 $j=n$。 对于 $max_i$： - 如果 $j<n$，那么 $max_i = a[j]$。 - 否则 $max_i = -1$。 对于 $min_i$： - 如果 $j<n$ 且 $a[j] = q$，那么 $min_i = a[j]$。 - 否则如果 $j>0$，那么 $min_i = a[j-1]$。 - 否则 $min_i = -1$。
     * 时间复杂度：O(n + qlog n)，其中 n 为二叉搜索树的节点个数，q 为 queries 的长度。 空间复杂度：O(n)。返回值的空间不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/320/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
                List<Integer> arr = new ArrayList<>();
                dfs(root, arr);

                int n = arr.size();
                int[] a = new int[n];
                for (int i = 0; i < n; i++) {
                    a[i] = arr.get(i); // 转成数组，效率更高
                }

                List<List<Integer>> ans = new ArrayList<>(queries.size()); // 预分配空间
                for (int q : queries) {
                    int j = lowerBound(a, q);
                    // 1. 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 6 → -1。
                    int mx = j == n ? -1 : a[j];
                    if (j == n || a[j] != q) { // a[j]>q, a[j-1]<q
                        j--;
                    }
                    int mn = j < 0 ? -1 : a[j];
                    ans.add(List.of(mn, mx));
                }
                return ans;
            }

            private void dfs(TreeNode node, List<Integer> a) {
                // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, a);
                a.add(node.val);
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.right, a);
            }

            // 见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(int[] a, int target) {
                int left = -1, right = a.length; // 开区间 (left, right)
                while (left + 1 < right) { // 区间不为空
                    int mid = (left + right) >>> 1; // 比 /2 快
                    if (a[mid] >= target) {
                        right = mid; // 范围缩小到 (left, mid)
                    } else {
                        left = mid; // 范围缩小到 (mid, right)
                    }
                }
                return right;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2476, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2476,\"name\":\"closestNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,2,13,1,4,9,15,null,null,null,null,null,null,14],[2,5,16]],\"expected\":[[2,2],[4,6],[15,-1]]},{\"inputs\":[[4,null,9],[3]],\"expected\":[[-1,4]]}]}";
}
