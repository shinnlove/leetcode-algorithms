package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1660 · 纠正二叉树 / Correct a Binary Tree · Medium
 * 配套笔记  ../LT_1660_二叉树与多叉树_纠正二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2,3] → [1,null,3]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1795
 * https://leetcode.cn/problems/correct-a-binary-tree/
 * DFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
 */
public class LT1660CorrectABinaryTree {
    /**
     * 解法 1 · DFS
     * 恰好有一个结点的右指针误指向了同层右侧某结点，删掉该错误结点及其整棵子树。先访问右子树再访问左子树，同层右侧的终点就会先被看到。 先序且先右后左：若当前右孩子已在访问集合中，说明当前结点是错误点，返回空以切断。 集合 $vis$ 记录已访问结点，递归写回左右孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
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
            private Set<TreeNode> vis = new HashSet<>();

            public TreeNode correctBinaryTree(TreeNode root) {
                return dfs(root);
            }

            private TreeNode dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || vis.contains(root.right)) {
                    return null;
                }
                vis.add(root);
                // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.right = dfs(root.right);
                root.left = dfs(root.left);
                return root;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode correctBinaryTree(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return null;
            if (root.right != null && seen.contains(root.right.val))
              return null;
            // 2. 样例 1 中，观察本行执行后 seen 的变化（节选）  [1] → [1,3]。
            seen.add(root.val);
            root.right = correctBinaryTree(root.right);
            root.left = correctBinaryTree(root.left);
            return root;
          }

          private Set<Integer> seen = new HashSet<>();
        }
    }


    /**
     * 解法 3 · 哈希集合、队列
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1660.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * First off, this problem description is confusing.
         * Second, that aside, I learned a cool technique to pass TreeNode[]{node, nodeParent} into the queue
         * so that you can easily reference one node's parent without building an additional hashmap.
         * Third, there's no easy way to write unit tests for this problem...
         */
        public TreeNode correctBinaryTree(TreeNode root) {
            Queue<TreeNode[]> q = new LinkedList<>();
            q.offer(new TreeNode[] {root, null});
            Set<Integer> visited = new HashSet<>();
            visited.add(root.val);
            while (!q.isEmpty()) {
                // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2。
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    TreeNode[] curr = q.poll();
                    TreeNode node = curr[0];
                    TreeNode nodeParent = curr[1];
                    if (node.right != null && visited.contains(node.right.val)) {
                        if (nodeParent.left == node) {
                            nodeParent.left = null;
                        } else {
                            nodeParent.right = null;
                        }
                        return root;
                    }
                    if (node.left != null) {
                        q.offer(new TreeNode[] {node.left, node});
                        visited.add(node.left.val);
                    }
                    if (node.right != null) {
                        q.offer(new TreeNode[] {node.right, node});
                        visited.add(node.right.val);
                    }
                }
            }
            return root;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1660, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1660,\"name\":\"correctBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],2,3],\"expected\":[1,null,3]},{\"inputs\":[[8,3,1,7,null,9,4,2,null,null,null,5,6],7,4],\"expected\":[8,3,1,null,null,9,4,null,null,5,6]}]}";
}
