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
 * LeetCode 889 · 从前序与后序遍历序列构造二叉树 / Construct Binary Tree from Preorder and Postorder Traversal · Medium
 * 配套笔记  ../LT_0889_二叉树与多叉树_从前序与后序遍历序列构造二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,4,5,3,6,7],[4,5,2,6,7,3,1]] → [1,2,3,4,5,6,7]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1542
 * https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-postorder-traversal/
 * 递归、递归的另一种写法、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0889.Construct%20Binary%20Tree%20from%20Preorder%20and%20Postorder%20Traversal/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/889.%20Construct%20Binary%20Tree%20from%20Preorder%20and%20Postorder%20Traversal
 */
public class LT0889ConstructBinaryTreeFromPreorderAndPostorderTraversal {
    /**
     * 解法 1 · 递归
     * 前序与后序可确定一棵二叉树（题目保证唯一）。前序下一元素是左子根，它在后序中的位置划出左子区间。结点数 $≤ 30$，递归分治即可。 预处理后序值到下标。每次用左子根切出左右区间，再递归左右子树。单结点或空区间直接返回。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0889.Construct%20Binary%20Tree%20from%20Preorder%20and%20Postorder%20Traversal/README.md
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
            private Map<Integer, Integer> pos = new HashMap<>();
            private int[] preorder;

            public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
                this.preorder = preorder;
                for (int i = 0; i < postorder.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 pos 的变化（节选）  {4:0} → {4:0,5:1} → {2:2,4:0,5:1} → {2:2,4:0,5:1,6:3}。
                    pos.put(postorder[i], i);
                }
                return dfs(0, preorder.length - 1, 0, postorder.length - 1);
            }

            private TreeNode dfs(int a, int b, int c, int d) {
                if (a > b) {
                    return null;
                }
                TreeNode root = new TreeNode(preorder[a]);
                if (a == b) {
                    return root;
                }
                int i = pos.get(preorder[a + 1]);
                int m = i - c + 1;
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(a + 1, a + m, c, i);
                root.right = dfs(a + m + 1, b, i + 1, d - 1);
                return root;
            }
        }
    }

    /**
     * 解法 2 · 递归的另一种写法
     * 方法一用四个端点描述两段区间。也可改成「前序起点、后序起点、结点个数」三个参数，左子大小仍由后序中左子根的位置算出。 递归结构不变，只是区间表示更紧，右子从 $i+m+1$、 $k+1$ 开始、长度为 $n-m-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0889.Construct%20Binary%20Tree%20from%20Preorder%20and%20Postorder%20Traversal/README.md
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
            private Map<Integer, Integer> pos = new HashMap<>();
            private int[] preorder;

            public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
                this.preorder = preorder;
                for (int i = 0; i < postorder.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 pos 的变化（节选）  {4:0} → {4:0,5:1} → {2:2,4:0,5:1} → {2:2,4:0,5:1,6:3}。
                    pos.put(postorder[i], i);
                }
                return dfs(0, 0, preorder.length);
            }

            private TreeNode dfs(int i, int j, int n) {
                if (n <= 0) {
                    return null;
                }
                TreeNode root = new TreeNode(preorder[i]);
                if (n == 1) {
                    return root;
                }
                int k = pos.get(preorder[i + 1]);
                int m = k - j + 1;
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(i + 1, j, m);
                root.right = dfs(i + m + 1, k + 1, n - m - 1);
                return root;
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/889.%20Construct%20Binary%20Tree%20from%20Preorder%20and%20Postorder%20Traversal
     */
    public static class Method3 {
        public static class Solution {
          public TreeNode constructFromPrePost(int[] pre, int[] post) {
            Map<Integer, Integer> postToIndex = new HashMap<>();

            for (int i = 0; i < post.length; ++i)
              postToIndex.put(post[i], i);

            return build(pre, 0, pre.length - 1, post, 0, post.length - 1, postToIndex);
          }

          private TreeNode build(int[] pre, int preStart, int preEnd, int[] post, int postStart,
                                 int postEnd, Map<Integer, Integer> postToIndex) {
            // 1. 边界自测  令 preStart 恰好等于 preEnd，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (preStart > preEnd)
              return null;
            if (preStart == preEnd)
              return new TreeNode(pre[preStart]);

            final int rootVal = pre[preStart];
            final int leftRootVal = pre[preStart + 1];
            final int leftRootPostIndex = postToIndex.get(leftRootVal);
            final int leftSize = leftRootPostIndex - postStart + 1;

            // 2. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(1) → 树节点(2) → 树节点(3)。
            TreeNode root = new TreeNode(rootVal);
            root.left = build(pre, preStart + 1, preStart + leftSize, post, postStart, leftRootPostIndex,
                              postToIndex);
            root.right = build(pre, preStart + leftSize + 1, preEnd, post, leftRootPostIndex + 1,
                               postEnd - 1, postToIndex);
            return root;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(889, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":889,\"name\":\"constructFromPrePost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,4,5,3,6,7],[4,5,2,6,7,3,1]],\"expected\":[1,2,3,4,5,6,7]},{\"inputs\":[[1],[1]],\"expected\":[1]}]}";
}
