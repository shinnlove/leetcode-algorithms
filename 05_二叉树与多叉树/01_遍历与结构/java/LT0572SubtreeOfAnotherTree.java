package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 572 · 另一棵树的子树 / Subtree of Another Tree · Easy
 * 配套笔记  ../LT_0572_二叉树与多叉树_另一棵树的子树.md
 * 在每个候选根做同树判断。
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2],[4,1,2]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #316
 * https://leetcode.cn/problems/subtree-of-another-tree/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
 */
public class LT0572SubtreeOfAnotherTree {
    /**
     * 解法 1 · DFS
     * 判断 $subRoot$ 是否等于 $root$ 的某一棵子树。对每个节点做一次树相等比较，最坏 $O(mn)$，在本题规模下可接受。 $same$ 同时走两棵树比较结构与值。外层 DFS 在每个节点调用 $same$，命中即返回真。先比根再比左右，短路失败分支。 我们定义一个辅助函数 $same(p, q)$，用于判断以 $p$ 为根节点的树和以 $q$ 为根节点的树是否相等。如果两棵树的根节点的值相等，并且它们的左子树和右子树也分别相等，那么这两棵树是相等的。 在 $isSubtree(root, subRoot)$ 函数中，我们首先判断 $root$ 是否为空，如果为空，则返回 $false$。否则，我们判断 $root$ 和 $subRoot$ 是否相等，如果相等，则返回 $true$。否则，我们递归地判断 $root$ 的左子树和右子树是否包含 $subRoot$。
     * 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别是树 root 和树 subRoot 的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isSubtree(TreeNode root, TreeNode subRoot) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return false;
                }
                return same(root, subRoot) || isSubtree(root.left, subRoot)
                    || isSubtree(root.right, subRoot);
            }

            private boolean same(TreeNode p, TreeNode q) {
                // 2. 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (p == null || q == null) {
                    return p == q;
                }
                return p.val == q.val && same(p.left, q.left) && same(p.right, q.right);
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 直接从每个候选根核对子树，最坏 O(nm)，调用栈 O(n+m)；序列化并做线性串匹配时 O(n+m)。
     * 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/java/572_Subtree_of_Another_Tree.java
     */
    public static class Method2 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            // https://leetcode.com/problems/subtree-of-another-tree/solution/
            HashSet < String > trees = new HashSet < > ();
            public boolean isSubtree(TreeNode s, TreeNode t) {
                String tree1 = preorder(s, true);
                String tree2 = preorder(t, true);
                return tree1.indexOf(tree2) >= 0;
            }
            public String preorder(TreeNode t, boolean left) {
                // 处理 t 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (t == null) {
                    if (left)
                        return "lnull";
                    else
                        return "rnull";
                }
                return "#"+t.val + " " +preorder(t.left, true)+" " +preorder(t.right, false);
            }

            // public boolean isSubtree(TreeNode s, TreeNode t) {
            //     return traverse(s,t);
            // }
            // public boolean equals(TreeNode x,TreeNode y)
            // {
            //     if(x==null && y==null)
            //         return true;
            //     if(x==null || y==null)
            //         return false;
            //     return x.val==y.val && equals(x.left,y.left) && equals(x.right,y.right);
            // }
            // public boolean traverse(TreeNode s,TreeNode t)
            // {
            //     return  s!=null && ( equals(s,t) || traverse(s.left,t) || traverse(s.right,t));
            // }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(572, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":572,\"name\":\"isSubtree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,5,1,2],[4,1,2]],\"expected\":true},{\"inputs\":[[3,4,5,1,2,null,null,null,null,0],[4,1,2]],\"expected\":false}]}";
}
