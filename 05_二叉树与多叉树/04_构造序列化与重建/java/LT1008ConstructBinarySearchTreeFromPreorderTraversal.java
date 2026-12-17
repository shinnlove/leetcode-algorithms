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
 * LeetCode 1008 · 前序遍历构造二叉搜索树 / Construct Binary Search Tree from Preorder Traversal · Medium
 * 配套笔记  ../LT_1008_二叉树与多叉树_前序遍历构造二叉搜索树.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,5,1,7,10,12]] → [8,5,10,1,7,null,12]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #515
 * https://leetcode.cn/problems/construct-binary-search-tree-from-preorder-traversal/
 * DFS + 二分查找、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
 */
public class LT1008ConstructBinarySearchTreeFromPreorderTraversal {
    /**
     * 解法 1 · DFS + 二分查找
     * 先序首元素为根，其后线性扫描找到第一个更大的值即可划分左右子树， $n≤ 100$ 时 $O(n^2)$ 可过，但每次划分都重复走过多段。 先序在 BST 上的片段仍保持「左子树键均小于根、右子树键均大于根」，且左段之后的元素单调地大于根，因此第一个大于根的下标可以用二分找到。 递归 $dfs(i,j)$ 以 $preorder[i]$ 为根，二分得到右子树起点后再构造两侧，总时间 $O(n log n)$。 我们设计一个函数 $dfs(i, j)$，表示构造出从 $preorder[i]$ 到 $preorder[j]$ 这些节点构成的二叉搜索树。那么答案就是 $dfs(0, n - 1)$。 在 $dfs(i, j)$ 中，我们首先构造根节点，即 $preorder[i]$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 preorder 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] preorder;

            public TreeNode bstFromPreorder(int[] preorder) {
                // 先序首元素为根，其后线性扫描找到第一个更大的值即可划分左右子树， n\le 100 时 O(n^2) 可过，但每次划分都重复走过多段。 先序在 BST 上的片段仍保持「左子树键均小于根、右子树键均大于根」，且左段之后的元素单调地大于根，因此第一个大于根的下标可以用二分找到。 递归 dfs(i,j) 以 preorder[i] 为根，二分得到右子树起点后再构造两侧，总时间 O(n \log n)。
                this.preorder = preorder;
                return dfs(0, preorder.length - 1);
            }

            private TreeNode dfs(int i, int j) {
                if (i > j) {
                    return null;
                }
                // 1. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(8) → 树节点(5) → 树节点(1) → 树节点(7)。
                TreeNode root = new TreeNode(preorder[i]);
                int l = i + 1, r = j + 1;
                while (l < r) {
                    int mid = (l + r) >> 1;
                    if (preorder[mid] > preorder[i]) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(i + 1, l - 1);
                root.right = dfs(l, j);
                return root;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode bstFromPreorder(int[] preorder) {
            TreeNode root = new TreeNode(preorder[0]);
            Deque<TreeNode> stack = new ArrayDeque<>(List.of(root));

            for (int i = 1; i < preorder.length; ++i) {
              // 样例 1 中，观察本行执行后 parent 的变化（节选）  树节点(8) → 树节点(5) → 树节点(1) → 树节点(7)。
              TreeNode parent = stack.peek();
              TreeNode child = new TreeNode(preorder[i]);
              // Adjust the parent.
              while (!stack.isEmpty() && stack.peek().val < child.val)
                parent = stack.pop();
              // Create parent-child link according to BST property.
              if (parent.val > child.val)
                parent.left = child;
              else
                parent.right = child;
              stack.push(child);
            }

            return root;
          }
        }
    }


    /**
     * 解法 3 · 递归
     * 逐节点栈解析为 O(n) 时间、O(n) 空间；若每次递归切分/搜索数组，偏斜输入可到 O(n²)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/11-Binary-Search-Tree/3-Advance/1008-construct-binary-search-tree-from-preorder-traversal/src/Solution4.java
     */
    public static class Method3 {
        public static class Solution {

            // 时间复杂度：O(N)，遍历数组
            // 空间复杂度：O(N)，存储二叉树

            private int index = 0;
            private int[] preorder;
            private int len;

            public TreeNode bstFromPreorder(int[] preorder) {
                this.preorder = preorder;
                this.len = preorder.length;
                return dfs(Integer.MIN_VALUE, Integer.MAX_VALUE);
            }

            /**
             * 通过下限和上限来控制指针移动的范围
             *
             * @param lowerBound
             * @param upperBound
             * @return
             */
            private TreeNode dfs(int lowerBound, int upperBound) {
                // 所有的元素都已经添加到了二叉树中
                if (index == len) {
                    return null;
                }

                // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  8 → 5 → 1 → 7。
                int cur = preorder[index];
                if (cur < lowerBound || cur > upperBound) {
                    return null;
                }

                index++;
                TreeNode root = new TreeNode(cur);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(lowerBound, cur);
                root.right = dfs(cur, upperBound);
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1008, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1008,\"name\":\"bstFromPreorder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,5,1,7,10,12]],\"expected\":[8,5,10,1,7,null,12]},{\"inputs\":[[1,3]],\"expected\":[1,null,3]}]}";
}
