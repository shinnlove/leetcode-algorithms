package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1485 · 克隆含随机指针的二叉树 / Clone Binary Tree With Random Pointer · Medium
 * 配套笔记  ../LT_1485_二叉树与多叉树_克隆含随机指针的二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,null],null,[4,3],[7,0]]] → [[1,null],null,[4,3],[7,0]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1168
 * https://leetcode.cn/problems/clone-binary-tree-with-random-pointer/
 * 哈希表 + DFS、DFS、哈希计数、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1485.Clone%20Binary%20Tree%20With%20Random%20Pointer/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/clone-binary-tree-with-random-pointer.cpp
 */
public class LT1485CloneBinaryTreeWithRandomPointer {
    /**
     * 解法 1 · 哈希表 + DFS
     * 除左右孩子外还有 $random$，可能指向任意已访问或未访问节点，朴素递归会在环上死循环或重复复制。 用哈希表记下原节点到副本的映射：先建副本并写入表，再递归左、右、 $random$。已复制的节点直接返回映射，保证同一原节点只生成一份。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1485.Clone%20Binary%20Tree%20With%20Random%20Pointer/README.md
     */
    public static class Method1 {
        /**
         * Definition for Node.
         * public class Node {
         *     int val;
         *     Node left;
         *     Node right;
         *     Node random;
         *     Node() {}
         *     Node(int val) { this.val = val; }
         *     Node(int val, Node left, Node right, Node random) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *         this.random = random;
         *     }
         * }
         */

        public static class Solution {
            private Map<Node, NodeCopy> seen;

            public NodeCopy copyRandomBinaryTree(Node root) {
                seen = new HashMap<>();
                return dfs(root);
            }

            private NodeCopy dfs(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                if (seen.containsKey(root)) {
                    return seen.get(root);
                }
                NodeCopy copy = new NodeCopy(root.val);
                seen.put(root, copy);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                copy.left = dfs(root.left);
                copy.right = dfs(root.right);
                copy.random = dfs(root.random);
                return copy;
            }
        }
    }

    /**
     * 解法 2 · DFS、哈希计数、栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1485.java
     */
    public static class Method2 {
        public static class Solution {
        public NodeCopy copyRandomBinaryTree(Node root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return null;
            }
            Map<Node, NodeCopy> map = new HashMap<>();
            map.put(root, new NodeCopy(root.val));
            dfs(root, map);
            dfsConnect(root, map);
            return map.get(root);
        }

        private void dfsConnect(Node root, Map<Node, NodeCopy> map) {
            if (root == null) {
                return;
            }
            NodeCopy copy = map.get(root);
            if (root.left != null) {
                copy.left = map.get(root.left);
            }
            if (root.right != null) {
                copy.right = map.get(root.right);
            }
            if (root.random != null) {
                copy.random = map.get(root.random);
            }
            map.put(root, copy);
            dfsConnect(root.left, map);
            dfsConnect(root.right, map);
        }

        private void dfs(Node root, Map<Node, NodeCopy> map) {
            if (root == null) {
                return;
            }
            NodeCopy copy = map.getOrDefault(root, new NodeCopy(root.val));
            if (root.left != null) {
                copy.left = new NodeCopy(root.left.val);
            }
            if (root.right != null) {
                copy.right = new NodeCopy(root.right.val);
            }
            if (root.random != null) {
                copy.random = new NodeCopy(root.random.val);
            }
            map.put(root, copy);
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, map);
            dfs(root.right, map);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1485, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1485,\"name\":\"copyRandomBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,null],null,[4,3],[7,0]]],\"expected\":[[1,null],null,[4,3],[7,0]]},{\"inputs\":[[[1,4],null,[1,0],null,[1,5],[1,5]]],\"expected\":[[1,4],null,[1,0],null,[1,5],[1,5]]},{\"inputs\":[[[1,6],[2,5],[3,4],[4,3],[5,2],[6,1],[7,0]]],\"expected\":[[1,6],[2,5],[3,4],[4,3],[5,2],[6,1],[7,0]]}]}";
}
