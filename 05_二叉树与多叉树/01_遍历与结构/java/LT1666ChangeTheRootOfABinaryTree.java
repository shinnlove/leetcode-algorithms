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
 * LeetCode 1666 · 改变二叉树的根节点 / Change the Root of a Binary Tree · Medium
 * 配套笔记  ../LT_1666_二叉树与多叉树_改变二叉树的根节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],7] → [7,2,null,5,4,3,6,null,null,null,1,null,null,0,8]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1796
 * https://leetcode.cn/problems/change-the-root-of-a-binary-tree/
 * 自底向上模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1666.Change%20the%20Root%20of%20a%20Binary%20Tree/README.md
 */
public class LT1666ChangeTheRootOfABinaryTree {
    /**
     * 解法 1 · 自底向上模拟
     * 要把叶结点提成新根，沿叶到旧根的父链翻转边：孩子变父，父变左子，原左子若存在则改挂到右。 自底向上走这条链，维护当前结点、父与祖父，切断旧边并改指针，最后把新根的 $parent$ 置空。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1666.Change%20the%20Root%20of%20a%20Binary%20Tree/README.md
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
            public Node flipBinaryTree(Node root, Node leaf) {
                Node cur = leaf;
                Node p = cur.parent;
                while (cur != root) {
                    Node gp = p.parent;
                    if (cur.left != null) {
                        cur.right = cur.left;
                    }
                    cur.left = p;
                    p.parent = cur;
                    if (p.left == cur) {
                        p.left = null;
                    } else if (p.right == cur) {
                        p.right = null;
                    }
                    cur = p;
                    p = gp;
                }
                leaf.parent = null;
                return leaf;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1666.java
     */
    public static class Method2 {
        public static class Solution {
        public Node flipBinaryTree(Node root, Node leaf) {
            postorderDfs(root, leaf);
            leaf.parent = null;
            return leaf;
        }

        private boolean postorderDfs(Node curr, Node leaf) {
            // 1. 处理 curr 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (curr == null) {
                return false;
            }
            if (curr == leaf) {
                return true;
            }
            // 2. 样例 1 中，观察本行执行后 foundInLeft 的变化（节选）  false → false → true → false。
            boolean foundInLeft = postorderDfs(curr.left, leaf);
            boolean foundInRight = postorderDfs(curr.right, leaf);
            if (foundInLeft || foundInRight) {
                //identify which child is on the path to the leaf node
                Node childOnPath = foundInRight ? curr.right : curr.left;

                //if the child on the path to the leaf already has a left node, move it to the right
                if (childOnPath.left != null) {
                    childOnPath.right = childOnPath.left;
                }

                //make the curr node the new left child
                childOnPath.left = curr;

                //sever/break the old child pointer from curr to childOnPath
                if (curr.left == childOnPath) {
                    curr.left = null;
                } else {
                    curr.right = null;
                }

                //update the parent pointer of curr to point to childOnPath
                curr.parent = childOnPath;
                return true;
            }
            return false;
        }


        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1666, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1666,\"name\":\"flipBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],7],\"expected\":[7,2,null,5,4,3,6,null,null,null,1,null,null,0,8]},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],0],\"expected\":[0,1,null,3,8,5,null,null,null,6,2,null,null,7,4]}]}";
}
