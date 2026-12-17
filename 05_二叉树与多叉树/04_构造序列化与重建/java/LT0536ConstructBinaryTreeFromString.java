package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;
import java.util.ArrayDeque;
import java.util.Deque;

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
 * LeetCode 536 · 从字符串生成二叉树 / Construct Binary Tree from String · Medium
 * 配套笔记  ../LT_0536_二叉树与多叉树_从字符串生成二叉树.md
 * 括号计数划分子树：先解析根值，之后用括号深度定位左右子树字符串边界，递归构造。负数和多位数字作为整体解析，空字符串对应空节点。
 * 手算样例 1（参数列表 → 参考结果）  ["4(2(3)(1))(6(5))"] → [4,2,6,3,1,5]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #981
 * https://leetcode.cn/problems/construct-binary-tree-from-string/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
 */
public class LT0536ConstructBinaryTreeFromString {
    /**
     * 解法 1 · 递归解析带括号的子树
     * 串由「整数值 + 可选的左子树括号 + 可选的右子树括号」递归构成。线性扫描要同时切出数值和配对的括号段。 找不到 `'('` 则整段是叶子。否则数值在首个括号之前；再用计数匹配括号，第一次配平的是左子树，其后配平的是右子树，分别递归。括号深度保证切分与嵌套结构一致。
     * n 个字符。若反复扫描括号或切片，偏斜树的保守时间上界 O(n²)，含子串时空间最多 O(n²)；共享指针版扫描 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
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
            public TreeNode str2tree(String s) {
                return dfs(s);
            }

            private TreeNode dfs(String s) {
                if ("".equals(s)) {
                    return null;
                }
                // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  1 → 1 → -1 → -1。
                int p = s.indexOf("(");
                if (p == -1) {
                    return new TreeNode(Integer.parseInt(s));
                }
                TreeNode root = new TreeNode(Integer.parseInt(s.substring(0, p)));
                int start = p;
                int cnt = 0;
                for (int i = p; i < s.length(); ++i) {
                    if (s.charAt(i) == '(') {
                        ++cnt;
                    } else if (s.charAt(i) == ')') {
                        --cnt;
                    }
                    if (cnt == 0) {
                        if (start == p) {
                            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                            root.left = dfs(s.substring(start + 1, i));
                            start = i + 1;
                        } else {
                            // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                            root.right = dfs(s.substring(start + 1, i));
                        }
                    }
                }
                return root;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_536.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * recursive solution
         */
        public TreeNode str2tree(String s) {
            if (s.equals("")) {
                return null;
            }
            // 样例 1 中，观察本行执行后 firstParen 的变化（节选）  1 → 1 → -1 → -1。
            int firstParen = s.indexOf("(");
            int val =
                    firstParen == -1
                            ? Integer.parseInt(s)
                            : Integer.parseInt(s.substring(0, firstParen));
            TreeNode cur = new TreeNode(val);
            if (firstParen == -1) {
                return cur;
            }
            int start = firstParen;
            int leftParenCount = 0;
            for (int i = start; i < s.length(); i++) {
                if (s.charAt(i) == '(') {
                    leftParenCount++;
                } else if (s.charAt(i) == ')') {
                    leftParenCount--;
                }
                if (leftParenCount == 0 && start == firstParen) {
                    cur.left = str2tree(s.substring(start + 1, i));
                    start = i + 1;
                } else if (leftParenCount == 0) {
                    cur.right = str2tree(s.substring(start + 1, i));
                }
            }
            return cur;
        }

        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_536.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * iterative solution
         */
        public TreeNode str2tree(String s) {
            Deque<TreeNode> stack = new ArrayDeque<>();
            for (int i = 0, j = i; i < s.length(); i++, j = i) {
                char c = s.charAt(i);
                if (c == ')') {
                    stack.pop();
                } else if (c >= '0' && c <= '9' || c == '-') {
                    while (i + 1 < s.length() && s.charAt(i + 1) >= '0' && s.charAt(i + 1) <= '9') {
                        i++;
                    }
                    // 样例 1 中，观察本行执行后 curr 的变化（节选）  树节点(4) → 树节点(2) → 树节点(3) → 树节点(1)。
                    TreeNode curr = new TreeNode(Integer.valueOf(s.substring(j, i + 1)));
                    if (!stack.isEmpty()) {
                        TreeNode parent = stack.peek();
                        if (parent.left != null) {
                            parent.right = curr;
                        } else {
                            parent.left = curr;
                        }
                    }
                    stack.push(curr);
                }
            }
            return stack.isEmpty() ? null : stack.peek();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(536, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":536,\"name\":\"str2tree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"4(2(3)(1))(6(5))\"],\"expected\":[4,2,6,3,1,5]},{\"inputs\":[\"4(2(3)(1))(6(5)(7))\"],\"expected\":[4,2,6,3,1,5,7]},{\"inputs\":[\"-4(2(3)(1))(6(5)(7))\"],\"expected\":[-4,2,6,3,1,5,7]}]}";
}
