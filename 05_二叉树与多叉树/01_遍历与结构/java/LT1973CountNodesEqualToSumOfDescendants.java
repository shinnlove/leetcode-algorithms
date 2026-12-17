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
 * LeetCode 1973 · 值等于子节点值之和的节点数量 / Count Nodes Equal to Sum of Descendants · Medium
 * 配套笔记  ../LT_1973_二叉树与多叉树_值等于子节点值之和的节点数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,3,4,2,1]] → 2
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1662
 * https://leetcode.cn/problems/count-nodes-equal-to-sum-of-descendants/
 * 递归、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1973.Count%20Nodes%20Equal%20to%20Sum%20of%20Descendants/README.md
 */
public class LT1973CountNodesEqualToSumOfDescendants {
    /**
     * 解法 1 · 递归
     * 每个结点要与其全部子孙之和比较。若对每个结点再遍历子树，总时间为平方级。 一次后序 DFS 返回子树和：左右之和等于结点值则计数加一，并向上返回「自身加左右」。整树一遍即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1973.Count%20Nodes%20Equal%20to%20Sum%20of%20Descendants/README.md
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
            private int ans;

            public int equalToDescendants(TreeNode root) {
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int l = dfs(root.left);
                int r = dfs(root.right);
                if (l + r == root.val) {
                    ++ans;
                }
                return root.val + l + r;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 每个结点要和它全部子孙的值之和比较。若对每个结点再单独遍历子树，总时间是平方级。后序遍历在离开结点时已经知道左右子树的和，一次遍历就能判断并向上汇总。 $n$ 可以到 $10^5$。后序先走进左孩子，一条左链会让递归在子树和算完之前溢出。结点值最大 $10^5$，整棵子树的和可以到 $10^{10}$，32 位整数装不下。 子孙和只在左右子树都处理完之后才知道。显式栈用状态把“先展开孩子”和“孩子都已返回”分开，弹出完成标记时读取左右子树和。和数用 64 位整数保存，左右之和等于结点值就计数，再把自身加进去交给父结点。 每个结点入栈一次。空孩子的和视为 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1973.Count%20Nodes%20Equal%20to%20Sum%20of%20Descendants/README.md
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

            public int equalToDescendants(TreeNode root) {
                int ans = 0;
                Map<TreeNode, Long> sub = new IdentityHashMap<>();
                Deque<Frame> stk = new ArrayDeque<>();
                if (root != null) {
                    stk.push(new Frame(root, 0));
                }
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(10) → 树节点(3) → 树节点(2) → 树节点(2)。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        stk.push(new Frame(node, 1));
                        if (node.right != null) {
                            stk.push(new Frame(node.right, 0));
                        }
                        if (node.left != null) {
                            stk.push(new Frame(node.left, 0));
                        }
                        continue;
                    }
                    long l = node.left == null ? 0 : sub.get(node.left);
                    long r = node.right == null ? 0 : sub.get(node.right);
                    if (l + r == node.val) {
                        ++ans;
                    }
                    sub.put(node, node.val + l + r);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1973, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1973,\"name\":\"equalToDescendants\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,3,4,2,1]],\"expected\":2},{\"inputs\":[[2,3,null,2,null]],\"expected\":0},{\"inputs\":[[0]],\"expected\":1}]}";
}
