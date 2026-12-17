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
 * LeetCode 510 · 二叉搜索树中的中序后继 II / Inorder Successor in BST II · Medium
 * 配套笔记  ../LT_0510_二叉树与多叉树_二叉搜索树中的中序后继_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1497
 * https://leetcode.cn/problems/inorder-successor-in-bst-ii/
 * 分情况讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
 */
public class LT0510InorderSuccessorInBstIi {
    /**
     * 解法 1 · 分情况讨论
     * 普通 BST 中序后继可中序遍历或从根下行，但本题只有父指针、没有整棵树入口，不能从根重走。 后继只有两类：存在右子树时，是右子树最左节点；否则沿父指针上爬，直到当前节点是其父的左孩子，父节点即为后继。两种情况都沿一条链走，无需额外存储。
     * 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 是二叉树的高度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public Node left;
            public Node right;
            public Node parent;
        };
        */

        public static class Solution {
            public Node inorderSuccessor(Node node) {
                if (node.right != null) {
                    node = node.right;
                    while (node.left != null) {
                        node = node.left;
                    }
                    return node;
                }
                while (node.parent != null && node.parent.right == node) {
                    node = node.parent;
                }
                return node.parent;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(510, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":510,\"name\":\"inorderSuccessor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3],1],\"expected\":2},{\"inputs\":[[5,3,6,2,4,null,null,1],6],\"expected\":null}]}";
}
