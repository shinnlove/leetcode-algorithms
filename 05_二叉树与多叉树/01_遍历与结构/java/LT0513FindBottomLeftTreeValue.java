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
 * LeetCode 513 · 找树左下角的值 / Find Bottom Left Tree Value · Medium
 * 配套笔记  ../LT_0513_二叉树与多叉树_找树左下角的值.md
 * BFS：BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → 1
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #876
 * https://leetcode.cn/problems/find-bottom-left-tree-value/
 * BFS、DFS、Morris Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-bottom-left-tree-value.md
 */
public class LT0513FindBottomLeftTreeValue {
    /**
     * 解法 1 · BFS
     * BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。 BFS 找最后一层第一个节点。
     * 两种解法时间O(n)。BFS队列O(w)，w为最大层宽；DFS栈O(h)，h为树高。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findBottomLeftValue(TreeNode root) {
                // BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。
                Queue<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                int ans = 0;
                while (!q.isEmpty()) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 1。
                    ans = q.peek().val;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        TreeNode node = q.poll();
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。 DFS 先序遍历，找深度最大的，且第一次被遍历到的节点。
     * 两种解法时间O(n)。BFS队列O(w)，w为最大层宽；DFS栈O(h)，h为树高。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int ans = 0;
            private int mx = 0;

            public int findBottomLeftValue(TreeNode root) {
                // BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。
                dfs(root, 1);
                return ans;
            }

            private void dfs(TreeNode root, int curr) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, curr + 1);
                dfs(root.right, curr + 1);
                if (mx < curr) {
                    mx = curr;
                    ans = root.val;
                }
            }
        }
    }

    /**
     * 解法 3 · Morris Traversal
     * Morris traversal lets us traverse the tree without using extra space for a stack or recursion. We temporarily modify the tree by threading right pointers of predecessor nodes back to their successors, creating a way to return after visiting the left subtree. We track depth manually by counting steps down and back up, updating our result whenever we reach a new maximum depth.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-bottom-left-tree-value.md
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
            public int findBottomLeftValue(TreeNode root) {
                int res = root.val, maxDepth = -1, curDepth = 0;
                TreeNode cur = root;

                while (cur != null) {
                    if (cur.left == null) {
                        // 1. 边界自测  令 curDepth 恰好等于 maxDepth，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (curDepth > maxDepth) {
                            maxDepth = curDepth;
                            res = cur.val;
                        }
                        // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  树节点(2) → null。
                        cur = cur.right;
                        curDepth++;
                    } else {
                        TreeNode prev = cur.left;
                        int steps = 1;
                        while (prev.right != null && prev.right != cur) {
                            prev = prev.right;
                            steps++;
                        }

                        if (prev.right == null) {
                            prev.right = cur;
                            cur = cur.left;
                            curDepth++;
                        } else {
                            prev.right = null;
                            curDepth -= steps;
                            cur = cur.right;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(513, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":513,\"name\":\"findBottomLeftValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3]],\"expected\":1},{\"inputs\":[[1,2,3,4,null,5,6,null,null,7]],\"expected\":7}]}";
}
