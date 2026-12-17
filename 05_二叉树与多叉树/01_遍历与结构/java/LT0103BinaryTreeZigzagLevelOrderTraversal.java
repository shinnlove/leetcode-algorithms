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
 * LeetCode 103 · 二叉树的锯齿形层序遍历 / Binary Tree Zigzag Level Order Traversal · Medium
 * 配套笔记  ../LT_0103_二叉树与多叉树_二叉树的锯齿形层序遍历.md
 * 每层改变输出方向，队列访问顺序可不变。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[3],[20,9],[15,7]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #115
 * https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/
 * BFS、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0103.Binary%20Tree%20Zigzag%20Level%20Order%20Traversal/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-zigzag-level-order-traversal.md
 */
public class LT0103BinaryTreeZigzagLevelOrderTraversal {
    /**
     * 解法 1 · BFS
     * 与普通层序相比，奇数层仍从左到右，偶数层要从右到左。若按层建好后再整体反转部分层，时间仍是 $O(n)$。 $n ≤ 2000$ 可以接受。 因此仍用队列做层序，额外用一个方向标志：本层收集完毕后，若当前方向为右到左，则反转该层再写入答案，并翻转标志。孩子始终按从左到右入队，下一层的遍历顺序不受影响。 为了实现锯齿形层序遍历，需要在层序遍历的基础上增加一个标志位 `left`，用于标记当前层的节点值的顺序。如果 `left` 为 `true`，则当前层的节点值按照从左到右的顺序存入结果数组 `ans` 中；如果 `left` 为 `false`，则当前层的节点值按照从右到左的顺序存入结果数组 `ans` 中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0103.Binary%20Tree%20Zigzag%20Level%20Order%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                // 与普通层序相比，奇数层仍从左到右，偶数层要从右到左。若按层建好后再整体反转部分层，时间仍是 O(n)。 n \le 2000 可以接受。 因此仍用队列做层序，额外用一个方向标志：本层收集完毕后，若当前方向为右到左，则反转该层再写入答案，并翻转标志。孩子始终按从左到右入队，下一层的遍历顺序不受影响。
                List<List<Integer>> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                boolean left = true;
                while (!q.isEmpty()) {
                    List<Integer> t = new ArrayList<>();
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        TreeNode node = q.poll();
                        t.add(node.val);
                        if (node.left != null) {
                            // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(9)] → [树节点(15)]。
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                    if (!left) {
                        Collections.reverse(t);
                    }
                    ans.add(t);
                    left = !left;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * DFS can also solve this problem by tracking the depth during traversal. We recursively visit nodes in a standard preorder manner (root, left, right), appending values to the appropriate level's list. After the traversal completes, we reverse the odd-indexed levels to achieve the zigzag pattern.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-zigzag-level-order-traversal.md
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
            public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                List<List<Integer>> res = new ArrayList<>();
                dfs(root, 0, res);
                for (int i = 0; i < res.size(); i++) {
                    if ((i & 1) == 1) {
                        Collections.reverse(res.get(i));
                    }
                }
                return res;
            }

            private void dfs(TreeNode node, int depth, List<List<Integer>> res) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) return;
                if (depth == res.size()) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[]] → [[3],[]] → [[3],[9,20],[]]。
                    res.add(new ArrayList<>());
                }
                res.get(depth).add(node.val);
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, depth + 1, res);
                dfs(node.right, depth + 1, res);
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * This approach converts the recursive DFS to an iterative version using an explicit stack. Each stack entry stores both the node and its depth. We process nodes in the same order as recursive DFS by pushing the right child before the left child (so left is processed first). After collecting all values, we reverse the odd levels.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-zigzag-level-order-traversal.md
     */
    public static class Method3 {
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
            public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return new ArrayList<>();

                List<List<Integer>> res = new ArrayList<>();
                Stack<Pair> stack = new Stack<>();
                stack.push(new Pair(root, 0));

                while (!stack.isEmpty()) {
                    Pair<TreeNode, Integer> current = stack.pop();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
                    TreeNode node = current.getKey();
                    int depth = current.getValue();

                    if (depth == res.size()) {
                        res.add(new ArrayList<>());
                    }
                    res.get(depth).add(node.val);

                    if (node.right != null) stack.push(new Pair<>(node.right, depth + 1));
                    if (node.left != null) stack.push(new Pair<>(node.left, depth + 1));
                }

                for (int i = 0; i < res.size(); i++) {
                    if (i % 2 == 1) {
                        Collections.reverse(res.get(i));
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(103, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":103,\"name\":\"zigzagLevelOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[[3],[20,9],[15,7]]},{\"inputs\":[[1]],\"expected\":[[1]]},{\"inputs\":[[]],\"expected\":[]}]}";
}
