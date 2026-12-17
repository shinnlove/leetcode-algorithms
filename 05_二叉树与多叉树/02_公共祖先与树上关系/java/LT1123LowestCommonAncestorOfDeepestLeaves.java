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
 * LeetCode 1123 · 最深叶节点的最近公共祖先 / Lowest Common Ancestor of Deepest Leaves · Medium
 * 配套笔记  ../LT_1123_二叉树与多叉树_最深叶节点的最近公共祖先.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4]] → [2,7,4]
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #667
 * https://leetcode.cn/problems/lowest-common-ancestor-of-deepest-leaves/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1123.Lowest%20Common%20Ancestor%20of%20Deepest%20Leaves/README.md
 */
public class LT1123LowestCommonAncestorOfDeepestLeaves {
    /**
     * 解法 1 · DFS
     * 最深叶的 LCA 由左右子树的深度关系决定：较深一侧的答案仍在该侧；两侧深度相同则当前结点即为 LCA。一次后序 DFS 同时返回「该子树最深叶的 LCA」与「深度」，比较左右深度即可上推，无需先找齐最深叶再另求 LCA。 我们设计一个函数 $dfs(root)$，它将返回一个二元组 $(l, d)$，其中 $l$ 是节点 $root$ 的最深公共祖先，而 $d$ 是节点 $root$ 的深度。函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，则返回二元组 $(None, 0)$； - 否则，我们递归调用 $dfs(root.left)$ 和 $dfs(root.right)$，得到二元组 $(l, d_1)$ 和 $(r, d_2)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1123.Lowest%20Common%20Ancestor%20of%20Deepest%20Leaves/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode lcaDeepestLeaves(TreeNode root) {
                // 最深叶的 LCA 由左右子树的深度关系决定：较深一侧的答案仍在该侧；两侧深度相同则当前结点即为 LCA。一次后序 DFS 同时返回「该子树最深叶的 LCA」与「深度」，比较左右深度即可上推，无需先找齐最深叶再另求 LCA。
                return dfs(root).getKey();
            }

            private Pair<TreeNode, Integer> dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new Pair<>(null, 0);
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                Pair<TreeNode, Integer> l = dfs(root.left);
                Pair<TreeNode, Integer> r = dfs(root.right);
                // 3. 样例 1 中，观察本行执行后 d1 的变化（节选）  0 → 0 → 0 → 1。
                int d1 = l.getValue(), d2 = r.getValue();
                if (d1 > d2) {
                    return new Pair<>(l.getKey(), d1 + 1);
                }
                if (d1 < d2) {
                    return new Pair<>(r.getKey(), d2 + 1);
                }
                return new Pair<>(root, d1 + 1);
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
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1101_1200/s1123_lowest_common_ancestor_of_deepest_leaves/Solution.java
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
            public TreeNode lcaDeepestLeaves(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                // 2. 样例 1 中，观察本行执行后 leftDep 的变化（节选）  3 → 1 → 1。
                int leftDep = getDep(root.left);
                int rightDep = getDep(root.right);
                if (leftDep == rightDep) {
                    return root;
                } else {
                    if (leftDep > rightDep) {
                        return lcaDeepestLeaves(root.left);
                    } else {
                        return lcaDeepestLeaves(root.right);
                    }
                }
            }

            public int getDep(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                return 1 + Math.max(getDep(root.left), getDep(root.right));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1123, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1123,\"name\":\"lcaDeepestLeaves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4]],\"expected\":[2,7,4]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[0,1,3,null,2]],\"expected\":[2]}]}";
}
