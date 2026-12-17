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
 * LeetCode 173 · 二叉搜索树迭代器 / Binary Search Tree Iterator · Medium
 * 配套笔记  ../LT_0173_二叉树与多叉树_二叉搜索树迭代器.md
 * 用受控栈实现按需中序迭代。
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #194
 * https://leetcode.cn/problems/binary-search-tree-iterator/
 * 递归、栈迭代、Flattening the BST (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search-tree-iterator.md
 */
public class LT0173BinarySearchTreeIterator {
    /**
     * 解法 1 · 递归
     * 中序遍历 BST 得到升序。节点可达 $10^5$，调用次数同阶。构造时一次性递归中序放入数组， $next/hasNext$ 只移动下标，均摊 $O(1)$，但空间是 $O(n)$。进阶希望空间降到树高。 初始化数据时，递归中序遍历，将二叉搜索树每个结点的值保存在列表 `vals` 中。用 `cur` 指针记录外部即将遍历的位置，初始化为 0。 调用 `next()` 时，返回 `vals[cur]`，同时 `cur` 指针自增。调用 `hasNext()` 时，判断 `cur` 指针是否已经达到 `len(vals)` 个数，若是，说明已经遍历结束，返回 false，否则返回 true。
     * 构造 O(n)，next/hasNext O(1)，空间 O(n)，含中序缓存。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
     */
    public static class Method1 {
        public static class BSTIterator {
            private int cur = 0;
            private List<Integer> vals = new ArrayList<>();

            public BSTIterator(TreeNode root) {
                inorder(root);
            }

            public int next() {
                // 中序遍历 BST 得到升序。节点可达 10^5，调用次数同阶。构造时一次性递归中序放入数组， next/hasNext 只移动下标，均摊 O(1)，但空间是 O(n)。进阶希望空间降到树高。
                return vals.get(cur++);
            }

            public boolean hasNext() {
                return cur < vals.size();
            }

            private void inorder(TreeNode root) {
                if (root != null) {
                    inorder(root.left);
                    // 样例 1 中，观察本行执行后 vals 的变化（节选）  [3] → [3,7] → [3,7,9] → [3,7,9,15]。
                    vals.add(root.val);
                    inorder(root.right);
                }
            }
        }
    }

    /**
     * 解法 2 · 栈迭代
     * 方法一把整棵树摊平。用栈模拟中序：初始化沿左链压栈， $next$ 弹出栈顶后把它的右孩子的左链压入。栈中至多 $h$ 个节点，均摊每个节点入栈出栈各一次。 初始化时，从根节点一路遍历所有左子节点，压入栈 `stack` 中。 调用 `next()`时，弹出栈顶元素 `cur`，获取 `cur` 的右子节点 `node`，若 `node` 不为空，一直循环压入左节点。最后返回 `cur.val` 即可。调用 `hasNext()` 时，判断 `stack` 是否为空，空则表示迭代结束。
     * 构造 O(h)，next 最坏 O(h)、摊还 O(1)，hasNext O(1)，空间 O(h)，h 为树高。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
     */
    public static class Method2 {
        public static class BSTIterator {
            private Deque<TreeNode> stack = new LinkedList<>();

            public BSTIterator(TreeNode root) {
                for (; root != null; root = root.left) {
                    stack.offerLast(root);
                }
            }

            public int next() {
                // 方法一把整棵树摊平。用栈模拟中序：初始化沿左链压栈， next 弹出栈顶后把它的右孩子的左链压入。栈中至多 h 个节点，均摊每个节点入栈出栈各一次。
                TreeNode cur = stack.pollLast();
                for (TreeNode node = cur.right; node != null; node = node.left) {
                    stack.offerLast(node);
                }
                return cur.val;
            }

            public boolean hasNext() {
                return !stack.isEmpty();
            }
        }
    }

    /**
     * 解法 3 · Flattening the BST (DFS)
     * The simplest approach is to perform an inorder traversal of the BST upfront and store all values in an array. Since inorder traversal of a BST visits nodes in ascending order, the array will be sorted. Then, `next()` simply returns the next element from the array, and `hasNext()` checks if there are more elements remaining.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search-tree-iterator.md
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
        public static class BSTIterator {
            private List<Integer> arr;
            private int itr;

            public BSTIterator(TreeNode root) {
                arr = new ArrayList<>();
                itr = 0;
                dfs(root);
            }

            private void dfs(TreeNode node) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left);
                arr.add(node.val);
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.right);
            }

            public int next() {
                return arr.get(itr++);
            }

            public boolean hasNext() {
                return itr < arr.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(173, new Class<?>[]{Method1.BSTIterator.class, Method2.BSTIterator.class, Method3.BSTIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":173,\"name\":\"BSTIterator\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"BSTIterator\",\"next\",\"next\",\"hasNext\",\"next\",\"hasNext\",\"next\",\"hasNext\",\"next\",\"hasNext\"],[[[7,3,15,null,null,9,20]],[],[],[],[],[],[],[],[],[]]],\"expected\":[null,3,7,true,9,true,15,true,20,false]}]}";
}
