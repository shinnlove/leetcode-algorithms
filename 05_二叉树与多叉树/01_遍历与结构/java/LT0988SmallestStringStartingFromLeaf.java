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
 * LeetCode 988 · 从叶结点开始的最小字符串 / Smallest String Starting From Leaf · Medium
 * 配套笔记  ../LT_0988_二叉树与多叉树_从叶结点开始的最小字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4,3,4]] → "dba"
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1128
 * https://leetcode.cn/problems/smallest-string-starting-from-leaf/
 * 题解实现、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0988.Smallest%20String%20Starting%20From%20Leaf/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
 */
public class LT0988SmallestStringStartingFromLeaf {
    /**
     * 解法 1 · DFS
     * 以 dfs(root, path) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 从叶到根的路径看成字母串，求字典序最小者。结点至多 $8500$，可枚举所有根到叶路径。DFS 沿途把字母压栈，到达叶子时反转与当前答案比较，回溯弹栈。
     * 树高 h、节点 n。路径或子树字符串复制时保守时间 O(nh)，中间字符串空间保守上界 O(nh)，另计结果。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0988.Smallest%20String%20Starting%20From%20Leaf/README.md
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
            private StringBuilder path;
            private String ans;

            public String smallestFromLeaf(TreeNode root) {
                path = new StringBuilder();
                ans = String.valueOf((char) ('z' + 1));
                dfs(root, path);
                return ans;
            }

            private void dfs(TreeNode root, StringBuilder path) {
                if (root != null) {
                    path.append((char) ('a' + root.val));
                    if (root.left == null && root.right == null) {
                        String t = path.reverse().toString();
                        if (t.compareTo(ans) < 0) {
                            ans = t;
                        }
                        path.reverse();
                    }
                    // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    dfs(root.left, path);
                    dfs(root.right, path);
                    path.deleteCharAt(path.length() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * Instead of recursion, we can use a queue to traverse the tree level by level. Each queue entry stores a node along with the string built from the root down to that node. When we encounter a leaf, we compare its complete string with the current minimum. BFS naturally explores all paths, and we simply track the smallest leaf-to-root string found.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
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
            public String smallestFromLeaf(TreeNode root) {
                Queue<Pair<TreeNode, String>> q = new LinkedList<>();
                q.offer(new Pair<>(root, ""));
                String res = null;

                while (!q.isEmpty()) {
                    Pair<TreeNode, String> pair = q.poll();
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(0) → 树节点(1) → 树节点(2) → 树节点(3)。
                    TreeNode node = pair.getKey();
                    String cur = (char) ('a' + node.val) + pair.getValue();

                    if (node.left == null && node.right == null) {
                        // 2. 处理 res 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (res == null || cur.compareTo(res) < 0) {
                            res = cur;
                        }
                    }

                    if (node.left != null) q.offer(new Pair<>(node.left, cur));
                    if (node.right != null) q.offer(new Pair<>(node.right, cur));
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 迭代 深度优先搜索
     * This approach mirrors the recursive DFS but uses an explicit stack instead of the call stack. We push nodes along with their accumulated strings onto the stack. By processing nodes in LIFO order, we achieve depth-first traversal. The logic for building strings and comparing at leaves remains the same as the recursive version.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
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
            public String smallestFromLeaf(TreeNode root) {
                Stack<Pair<TreeNode, String>> stack = new Stack<>();
                stack.push(new Pair<>(root, ""));
                String res = null;

                while (!stack.isEmpty()) {
                    Pair<TreeNode, String> pair = stack.pop();
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(0) → 树节点(1) → 树节点(3) → 树节点(4)。
                    TreeNode node = pair.getKey();
                    String cur = (char) ('a' + node.val) + pair.getValue();

                    if (node.left == null && node.right == null) {
                        // 2. 处理 res 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (res == null || cur.compareTo(res) < 0) {
                            res = cur;
                        }
                    }

                    if (node.right != null) stack.push(new Pair<>(node.right, cur));
                    if (node.left != null) stack.push(new Pair<>(node.left, cur));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(988, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":988,\"name\":\"smallestFromLeaf\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,3,4,3,4]],\"expected\":\"dba\"},{\"inputs\":[[25,1,3,1,3,0,2]],\"expected\":\"adz\"},{\"inputs\":[[2,2,1,null,1,0,null,0]],\"expected\":\"abc\"}]}";
}
