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
 * LeetCode 426 · 将二叉搜索树转化为排序的双向链表 / Convert Binary Search Tree to Sorted Doubly Linked List · Medium
 * 配套笔记  ../LT_0426_二叉树与多叉树_将二叉搜索树转化为排序的双向链表.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5,1,3]] → [1,2,3,4,5]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #657
 * https://leetcode.cn/problems/convert-binary-search-tree-to-sorted-doubly-linked-list/
 * 题解实现、分治、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0426.Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
 */
public class LT0426ConvertBinarySearchTreeToSortedDoublyLinkedList {
    /**
     * 解法 1 · 中序串联前驱和后继
     * BST 的中序遍历即为升序。若先收集节点再连边，需要额外数组。题目要求原地，用 $left/right$ 充当前驱后继。 中序遍历时把 $prev$ 与当前节点互指，并记下第一个节点为 $head$；遍历结束后再把 $head$ 与最后一个节点连成环。 先左后根再右，保证链接顺序与有序序列一致；哑元或空 $prev$ 用来识别链表头。
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0426.Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public Node left;
            public Node right;

            public Node() {}

            public Node(int _val) {
                val = _val;
            }

            public Node(int _val,Node _left,Node _right) {
                val = _val;
                left = _left;
                right = _right;
            }
        };
        */

        public static class Solution {
            private Node prev;
            private Node head;

            public Node treeToDoublyList(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                prev = null;
                head = null;
                dfs(root);
                prev.right = head;
                head.left = prev;
                return head;
            }

            private void dfs(Node root) {
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                if (prev != null) {
                    prev.right = root;
                    root.left = prev;
                } else {
                    head = root;
                }
                prev = root;
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 分治
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
     */
    public static class Method2 {
        public static class Solution {
          // Similar to 94. Binary Tree Inorder Traversal
          public Node treeToDoublyList(Node root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return null;

            Deque<Node> stack = new ArrayDeque<>();
            Node first = null;
            Node pred = null;

            while (root != null || !stack.isEmpty()) {
              while (root != null) {
                stack.push(root);
                root = root.left;
              }
              root = stack.pop();
              // 2. 处理 first 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
              if (first == null)
                first = root;
              if (pred != null) {
                pred.right = root;
                root.left = pred;
              }
              pred = root;
              root = root.right;
            }

            pred.right = first;
            first.left = pred;
            return first;
          }
        }
    }

    /**
     * 解法 3 · 栈
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
     */
    public static class Method3 {
        public static class Solution {
          public Node treeToDoublyList(Node root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return null;
            Node leftHead = treeToDoublyList(root.left);
            Node rightHead = treeToDoublyList(root.right);
            root.left = root;
            root.right = root;
            return connect(connect(leftHead, root), rightHead);
          }

          private Node connect(Node node1, Node node2) {
            // 2. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (node1 == null)
              return node2;
            // 3. 处理 node2 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (node2 == null)
              return node1;

            Node tail1 = node1.left;
            Node tail2 = node2.left;

            // Connect node1's tail with node2.
            tail1.right = node2;
            node2.left = tail1;

            // Connect node2's tail with node1.
            tail2.right = node1;
            node1.left = tail2;
            return node1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(426, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":426,\"name\":\"treeToDoublyList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5,1,3]],\"expected\":[1,2,3,4,5]},{\"inputs\":[[2,1,3]],\"expected\":[1,2,3]}]}";
}
