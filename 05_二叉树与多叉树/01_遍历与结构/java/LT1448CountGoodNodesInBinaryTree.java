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
 * LeetCode 1448 · 统计二叉树中好节点的数目 / Count Good Nodes in Binary Tree · Medium
 * 配套笔记  ../LT_1448_二叉树与多叉树_统计二叉树中好节点的数目.md
 * 沿路径传递此前最大值。
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,4,3,null,1,5]] → 4
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #314
 * https://leetcode.cn/problems/count-good-nodes-in-binary-tree/
 * DFS、显式栈、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1448.Count%20Good%20Nodes%20in%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-good-nodes-in-binary-tree.md
 */
public class LT1448CountGoodNodesInBinaryTree {
    /**
     * 解法 1 · DFS
     * 好节点要求根到该点路径上没有更大的值。 $n≤ 10^5$，在 DFS 中下传路径最大值 $mx$，当前值不小于 $mx$ 则计数并更新 $mx$。 我们设计一个函数 $dfs(root, mx)$，表示从当前节点 $root$ 开始搜索好节点，其中 $mx$ 表示从根节点到当前节点的路径（不包括当前节点）上的最大值。 函数 $dfs(root, mx)$ 的执行逻辑如下： 如果 $root$ 为空，说明搜索结束，直接返回； 否则，我们判断 $root.val$ 与 $mx$ 的大小关系。如果 $mx ≤ root.val$，说明 $root$ 是好节点，答案加一，并且我们需要更新 $mx$ 的值为 $root.val$。 接下来，我们递归调用 $dfs(root.left, mx)$ 和 $dfs(root.right, mx)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1448.Count%20Good%20Nodes%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans = 0;

            public int goodNodes(TreeNode root) {
                // 好节点要求根到该点路径上没有更大的值。 n\le 10^5，在 DFS 中下传路径最大值 mx，当前值不小于 mx 则计数并更新 mx。
                dfs(root, -100000);
                return ans;
            }

            private void dfs(TreeNode root, int mx) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (mx <= root.val) {
                    ++ans;
                    // 2. 样例 1 中，观察本行执行后 mx 的变化（节选）  3 → 3 → 4 → 5。
                    mx = root.val;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, mx);
                dfs(root.right, mx);
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 好节点要求从根到该点的路径上没有更大的值。 $n$ 可以到 $10^5$，下传路径最大值 $mx$，当前值不小于 $mx$ 就计数并更新 $mx$，一次遍历就能数完。 搜索先进入左孩子。一条左链的长度可以到 $n$，递归会在计数完成前溢出。每个结点只和自己路径上的最大值比较，左右孩子互不影响。 待访问的结点可以连同到达它之前的 $mx$ 放进显式栈。弹出后若当前值不小于 $mx$ 就计数，并把 $mx$ 更新为当前值，再把右孩子和左孩子连同这个 $mx$ 压栈。左孩子后压入，因此先被处理。 初始 $mx$ 小于结点值的下界 $-10^4$，根一定被算作好节点。每个结点入栈一次。 我们用显式栈从根开始统计好节点。栈中每个元素是一个结点，以及从根到它的父结点路径上的最大值 $mx$。弹出结点后，若结点为空则跳过；若 $mx ≤ val$，答案加一，并把 $mx$ 更新为当前结点的值。随后先压入右孩子，再压入左孩子，二者都带上更新后的 $mx$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1448.Count%20Good%20Nodes%20in%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int goodNodes(TreeNode root) {
                // 好节点要求从根到该点的路径上没有更大的值。 n 可以到 10^5，下传路径最大值 mx，当前值不小于 mx 就计数并更新 mx，一次遍历就能数完。 搜索先进入左孩子。一条左链的长度可以到 n，递归会在计数完成前溢出。每个结点只和自己路径上的最大值比较，左右孩子互不影响。 待访问的结点可以连同到达它之前的 mx 放进显式栈。弹出后若当前值不小于 mx 就计数，并把 mx 更新为当前值，再把右孩子和左孩子连同这个 mx 压栈。左孩子后压入，因此先被处理。 初始 mx 小于结点值的下界 -10^4，根一定被算作好节点。每个结点入栈一次。
                int ans = 0;
                Deque<TreeNode> nodes = new ArrayDeque<>();
                Deque<Integer> limits = new ArrayDeque<>();
                if (root != null) {
                    nodes.push(root);
                    limits.push(-100000);
                }
                while (!nodes.isEmpty()) {
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(1) → 树节点(3) → 树节点(4)。
                    TreeNode node = nodes.pop();
                    int mx = limits.pop();
                    if (mx <= node.val) {
                        ++ans;
                        mx = node.val;
                    }
                    if (node.right != null) {
                        nodes.push(node.right);
                        limits.push(mx);
                    }
                    if (node.left != null) {
                        nodes.push(node.left);
                        limits.push(mx);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * A node is “good” if along the path from the root to that node, no earlier node has a value greater than it. Using BFS, we can traverse level by level while carrying the maximum value seen so far for each path. Whenever we visit a node, we compare its value with that max — if it's greater or equal, this node is good. Each child inherits the updated maximum of its own path.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-good-nodes-in-binary-tree.md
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
            public int goodNodes(TreeNode root) {
                int res = 0;
                Queue<Pair<TreeNode, Integer>> q = new LinkedList<>();
                q.offer(new Pair<>(root, Integer.MIN_VALUE));

                while (!q.isEmpty()) {
                    Pair<TreeNode, Integer> pair = q.poll();
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(1) → 树节点(4) → 树节点(3)。
                    TreeNode node = pair.getKey();
                    int maxval = pair.getValue();
                    if (node.val >= maxval) {
                        res++;
                    }
                    if (node.left != null) {
                        q.offer(new Pair<>(node.left, Math.max(maxval, node.val)));
                    }
                    if (node.right != null) {
                        q.offer(new Pair<>(node.right, Math.max(maxval, node.val)));
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1448, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1448,\"name\":\"goodNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,4,3,null,1,5]],\"expected\":4},{\"inputs\":[[3,3,null,4,2]],\"expected\":3},{\"inputs\":[[1]],\"expected\":1}]}";
}
