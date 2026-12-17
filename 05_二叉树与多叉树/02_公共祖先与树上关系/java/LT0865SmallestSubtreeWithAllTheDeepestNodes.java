package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 865 · 具有所有最深节点的最小子树 / Smallest Subtree with all the Deepest Nodes · Medium
 * 配套笔记  ../LT_0865_二叉树与多叉树_具有所有最深节点的最小子树.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4]] → [2,7,4]
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #872
 * https://leetcode.cn/problems/smallest-subtree-with-all-the-deepest-nodes/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0865.Smallest%20Subtree%20with%20all%20the%20Deepest%20Nodes/README.md
 */
public class LT0865SmallestSubtreeWithAllTheDeepestNodes {
    /**
     * 解法 1 · 递归
     * 要包含全部最深叶的最小子树，即这些叶的最近公共祖先。先求深度再找 LCA 需要两遍；一次后序即可同时返回「候选根」与深度。 左右深度不等则答案在更深一侧；相等则当前结点正好盖住两侧最深叶。空结点深度为 $0$。 我们设计一个函数 $dfs(root)$，返回以 $root$ 为根的子树中，包含所有最深节点的最小子树，以及以 $root$ 为根的子树的深度。 函数 $dfs(root)$ 的执行过程如下： - 如果 $root$ 为空，返回 $null$ 和 $0$。 - 否则，递归计算 $root$ 的左子树和右子树的最小子树以及深度，分别为 $l$ 和 $l_d$ 以及 $r$ 和 $r_d$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0865.Smallest%20Subtree%20with%20all%20the%20Deepest%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode subtreeWithAllDeepest(TreeNode root) {
                // 要包含全部最深叶的最小子树，即这些叶的最近公共祖先。先求深度再找 LCA 需要两遍；一次后序即可同时返回「候选根」与深度。 左右深度不等则答案在更深一侧；相等则当前结点正好盖住两侧最深叶。空结点深度为 0。
                return dfs(root).getKey();
            }

            private Pair<TreeNode, Integer> dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new Pair<>(null, 0);
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                Pair<TreeNode,Integer> l = dfs(root.left);
                Pair<TreeNode,Integer> r = dfs(root.right);
                // 3. 样例 1 中，观察本行执行后 ld 的变化（节选）  0 → 0 → 0 → 1。
                int ld = l.getValue(), rd = r.getValue();
                if (ld > rd) {
                    return new Pair<>(l.getKey(), ld + 1);
                }
                if (ld < rd) {
                    return new Pair<>(r.getKey(), rd + 1);
                }
                return new Pair<>(root, ld + 1);
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0865_smallest_subtree_with_all_the_deepest_nodes/Solution.java
     */
    public static class Method2 {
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
            private int deepLevel = 0;
            private TreeNode left = null;
            private TreeNode right = null;

            public TreeNode subtreeWithAllDeepest(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || root.left == null && root.right == null) {
                    return root;
                }
                deep(root, 0);
                // 2. 处理 right 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (right == null) {
                    return left;
                } else {
                    return lca(root, left.val, right.val);
                }
            }

            private TreeNode lca(TreeNode root, int left, int right) {
                if (root == null) {
                    return null;
                }
                if (root.val == left || root.val == right) {
                    return root;
                }
                TreeNode leftLca = lca(root.left, left, right);
                TreeNode rightLca = lca(root.right, left, right);

                if (leftLca != null && rightLca != null) {
                    return root;
                } else if (leftLca != null) {
                    return leftLca;
                } else {
                    return rightLca;
                }
            }

            private void deep(TreeNode root, int level) {
                if (root == null) {
                    return;
                }
                if (deepLevel < level) {
                    deepLevel = level;
                    left = root;
                    right = null;
                } else if (deepLevel == level) {
                    // 3. 样例 1 中，观察本行执行后 right 的变化（节选）  树节点(3) → 树节点(2) → 树节点(4)。
                    right = root;
                }
                deep(root.left, level + 1);
                deep(root.right, level + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(865, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":865,\"name\":\"subtreeWithAllDeepest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4]],\"expected\":[2,7,4]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[0,1,3,null,2]],\"expected\":[2]}]}";
}
