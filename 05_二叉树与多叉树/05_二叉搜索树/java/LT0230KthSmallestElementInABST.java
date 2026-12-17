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
 * LeetCode 230 · 二叉搜索树中第 K 小的元素 / Kth Smallest Element in a BST · Medium
 * 配套笔记  ../LT_0230_二叉树与多叉树_二叉搜索树中第_K_小的元素.md
 * 利用中序第 K 个访问位置。
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,4,null,2],1] → 1
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #102
 * https://leetcode.cn/problems/kth-smallest-element-in-a-bst/
 * 中序遍历、预处理结点数、Inorder Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
 */
public class LT0230KthSmallestElementInABST {
    /**
     * 解法 1 · 中序遍历
     * BST 的中序遍历即为升序。只需走到第 $k$ 个被访问的结点，不必列出整棵树。 用栈模拟一路向左，弹出时将 $k$ 减一，减到 $0$ 即答案。 由于二叉搜索树的性质，中序遍历一定能得到升序序列，因此可以采用中序遍历找出第 k 小的元素。
     * 时间 O(h+k)，最坏 O(n)，空间 O(h)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthSmallest(TreeNode root, int k) {
                // BST 的中序遍历即为升序。只需走到第 k 个被访问的结点，不必列出整棵树。 用栈模拟一路向左，弹出时将 k 减一，减到 0 即答案。
                Deque<TreeNode> stk = new ArrayDeque<>();
                while (root != null || !stk.isEmpty()) {
                    if (root != null) {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [树节点(3)] → [树节点(1),树节点(3)]。
                        stk.push(root);
                        root = root.left;
                    } else {
                        root = stk.pop();
                        if (--k == 0) {
                            return root.val;
                        }
                        root = root.right;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 预处理结点数
     * 单次中序已够，但若反复查询而树不变，每次 $O(h+k)$ 仍重复走左链。预处理每棵子树的结点数后，可比较左子树规模与 $k$ 决定向左或向右。 一次查询变为沿根下行，适合静态树上的多次询问。 预处理每个结点作为根节点的子树的节点数。 这种算法可以用来优化频繁查找第 k 个树、而二叉搜索树本身不被修改的情况。
     * 预处理 O(n)，单次查询 O(h)，总 O(n+h)，空间 O(n)；本封装每次调用都会重建计数，重复查询需复用 BST 对象。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int kthSmallest(TreeNode root, int k) {
                // 单次中序已够，但若反复查询而树不变，每次 O(h+k) 仍重复走左链。预处理每棵子树的结点数后，可比较左子树规模与 k 决定向左或向右。 一次查询变为沿根下行，适合静态树上的多次询问。
                BST bst = new BST(root);
                return bst.kthSmallest(k);
            }
        }

        public static class BST {
            private TreeNode root;
            private Map<TreeNode, Integer> cnt = new HashMap<>();

            public BST(TreeNode root) {
                this.root = root;
                count(root);
            }

            public int kthSmallest(int k) {
                TreeNode node = root;
                while (node != null) {
                    int v = node.left == null ? 0 : cnt.get(node.left);
                    if (v == k - 1) {
                        return node.val;
                    }
                    if (v < k - 1) {
                        node = node.right;
                        k -= (v + 1);
                    } else {
                        node = node.left;
                    }
                }
                return 0;
            }

            private int count(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                int n = 1 + count(root.left) + count(root.right);
                cnt.put(root, n);
                return n;
            }
        }
    }

    /**
     * 解法 3 · Inorder Traversal
     * A Binary Search Tree (BST) has an important property: Inorder Traversal (Left → Node → Right) always gives values in sorted order. So instead of collecting all values and sorting them manually, we can: 1. Do an inorder traversal. 2. This automatically produces values in ascending order. 3. The k-th element in this inorder list is the answer. This makes the solution more efficient and uses the BST’s inherent structure.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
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
            public int kthSmallest(TreeNode root, int k) {
                List<Integer> arr = new ArrayList<>();

                dfs(root, arr);
                return arr.get(k - 1);
            }

            private void dfs(TreeNode node, List<Integer> arr) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }

                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, arr);
                arr.add(node.val);
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.right, arr);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(230, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":230,\"name\":\"kthSmallest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,4,null,2],1],\"expected\":1},{\"inputs\":[[5,3,6,2,4,null,null,1],3],\"expected\":3}]}";
}
