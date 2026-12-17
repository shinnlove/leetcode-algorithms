package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;
import java.util.List;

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
 * LeetCode 107 · 二叉树的层序遍历 II / Binary Tree Level Order Traversal II · Medium
 * 配套笔记  ../LT_0107_二叉树与多叉树_二叉树的层序遍历_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[15,7],[9,20],[3]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #755
 * https://leetcode.cn/problems/binary-tree-level-order-traversal-ii/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0107.Binary%20Tree%20Level%20Order%20Traversal%20II/README.md
 */
public class LT0107BinaryTreeLevelOrderTraversalII {
    /**
     * 解法 1 · BFS
     * 与层序遍历相比，只是要求自底向上输出。先按层收集再整体反转，不必在遍历时插入到数组头部。 $n ≤ 2000$，BFS 一层一批出队即可，最后将答案数组倒序返回。 我们可以使用 BFS 的方法来解决这道题。首先将根节点入队，然后不断地进行以下操作，直到队列为空： - 遍历当前队列中的所有节点，将它们的值存储到一个临时数组 $t$ 中，然后将它们的孩子节点入队。 - 将临时数组 $t$ 存储到答案数组中。 最后将答案数组反转后返回即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0107.Binary%20Tree%20Level%20Order%20Traversal%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> levelOrderBottom(TreeNode root) {
                // 与层序遍历相比，只是要求自底向上输出。先按层收集再整体反转，不必在遍历时插入到数组头部。 n \le 2000，BFS 一层一批出队即可，最后将答案数组倒序返回。
                LinkedList<List<Integer>> ans = new LinkedList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> q = new LinkedList<>();
                q.offerLast(root);
                while (!q.isEmpty()) {
                    List<Integer> t = new ArrayList<>();
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
                        TreeNode node = q.pollFirst();
                        t.add(node.val);
                        if (node.left != null) {
                            q.offerLast(node.left);
                        }
                        if (node.right != null) {
                            q.offerLast(node.right);
                        }
                    }
                    ans.addFirst(t);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 层次、队列
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_107.java
     */
    public static class Method2 {
        public static class Solution {
        public List<List<Integer>> levelOrderBottom(TreeNode root) {
            List<List<Integer>> result = new ArrayList();
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return result;
            }
            Queue<TreeNode> q = new LinkedList();
            q.offer(root);
            while (!q.isEmpty()) {
                List<Integer> thisLevel = new ArrayList<>();
                // 2. 样例 1 中，观察本行执行后 qSize 的变化（节选）  1 → 2 → 2。
                int qSize = q.size();
                for (int i = 0; i < qSize; i++) {
                    TreeNode curr = q.poll();
                    thisLevel.add(curr.val);
                    if (curr.left != null) {
                        q.offer(curr.left);
                    }
                    if (curr.right != null) {
                        q.offer(curr.right);
                    }
                }
                result.add(thisLevel);
            }
            Collections.reverse(result);
            return result;
        }

        }
    }


    /**
     * 解法 3 · 层次
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0107_binary_tree_level_order_traversal_ii/Solution.java
     */
    public static class Method3 {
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
            private List<List<Integer>> order = new ArrayList<>();

            public List<List<Integer>> levelOrderBottom(TreeNode root) {
                getOrder(root, 0);
                Collections.reverse(order);
                return order;
            }

            public void getOrder(TreeNode root, int level) {
                if (root != null) {
                    if (level + 1 > order.size()) {
                        // 样例 1 中，观察本行执行后 order 的变化（节选）  [[]] → [[3],[]] → [[3],[9,20],[]]。
                        order.add(new ArrayList<>());
                    }
                    order.get(level).add(root.val);
                    getOrder(root.left, level + 1);
                    getOrder(root.right, level + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(107, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":107,\"name\":\"levelOrderBottom\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[[15,7],[9,20],[3]]},{\"inputs\":[[1]],\"expected\":[[1]]},{\"inputs\":[[]],\"expected\":[]}]}";
}
