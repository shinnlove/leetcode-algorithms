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
 * LeetCode 606 · 根据二叉树创建字符串 / Construct String from Binary Tree · Medium
 * 配套笔记  ../LT_0606_二叉树与多叉树_根据二叉树创建字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → "1(2(4))(3)"
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1133
 * https://leetcode.cn/problems/construct-string-from-binary-tree/
 * 题解实现、显式栈前序遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
 */
public class LT0606ConstructStringFromBinaryTree {
    /**
     * 解法 1 · 逐项维护状态
     * 前序遍历加括号可以还原结构，但空括号规则不对称：仅有左子树时要写一对括号，仅有右子树时左侧的空括号不能省。 因此递归按三种情形输出：叶子只写值；无右子树只包左；否则左右都包。这样省略规则与题意一致。
     * 树高 h、节点 n。路径或子树字符串复制时保守时间 O(nh)，中间字符串空间保守上界 O(nh)，另计结果。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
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
            public String tree2str(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return "";
                }
                if (root.left == null && root.right == null) {
                    return root.val + "";
                }
                if (root.right == null) {
                    return root.val + "(" + tree2str(root.left) + ")";
                }
                return root.val + "(" + tree2str(root.left) + ")(" + tree2str(root.right) + ")";
            }
        }
    }

    /**
     * 解法 2 · 显式栈前序遍历
     * 把二叉树写成带括号的前序字符串，递归按三种情形输出即可：叶子只写值，没有右孩子时只包左子树，否则左右都包。较短的树上这样是对的。 结点个数可达 $10^4$。左链使这次前序按结点个数递归，调用栈会溢出。先拼出子树字符串再接回父结点，还会把同一段字符复制多次。 写出顺序已经由前序和空括号规则决定，并不需要子树先返回一整段字符串。 因此用一个缓冲区和显式栈。进入结点时写入当前值；不是叶子就写下左括号，压入结束标记和左孩子。左子树结束后补右括号，有右孩子时再包一层。叶子只留下值，只有右孩子时左侧是一对空括号。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的结点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
     */
    public static class Method2 {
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
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public String tree2str(TreeNode root) {
                StringBuilder sb = new StringBuilder();
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(2) → 树节点(4) → 树节点(2)。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (node == null) {
                            continue;
                        }
                        sb.append(node.val);
                        if (node.left == null && node.right == null) {
                            continue;
                        }
                        sb.append('(');
                        stk.push(new Frame(node, 1));
                        if (node.left != null) {
                            stk.push(new Frame(node.left, 0));
                        }
                        continue;
                    }
                    if (cur.state == 1) {
                        sb.append(')');
                        if (node.right != null) {
                            sb.append('(');
                            stk.push(new Frame(node, 2));
                            stk.push(new Frame(node.right, 0));
                        }
                        continue;
                    }
                    sb.append(')');
                }
                return sb.toString();
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/606.%20Construct%20String%20from%20Binary%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public String tree2str(TreeNode t) {
            return dfs(t);
          }

          private String dfs(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return "";
            if (root.right != null)
              // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
              return root.val + "(" + dfs(root.left) + ")(" + dfs(root.right) + ")";
            if (root.left != null)
              return root.val + "(" + dfs(root.left) + ")";
            return root.val + "";
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(606, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":606,\"name\":\"tree2str\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":\"1(2(4))(3)\"},{\"inputs\":[[1,2,3,null,4]],\"expected\":\"1(2()(4))(3)\"}]}";
}
