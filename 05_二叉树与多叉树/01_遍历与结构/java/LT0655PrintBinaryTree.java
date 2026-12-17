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
 * LeetCode 655 · 输出二叉树 / Print Binary Tree · Medium
 * 配套笔记  ../LT_0655_二叉树与多叉树_输出二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2]] → [["","1",""],["2","",""]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1164
 * https://leetcode.cn/problems/print-binary-tree/
 * 两次 DFS、两次 BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0655.Print%20Binary%20Tree/README.md
 */
public class LT0655PrintBinaryTree {
    /**
     * 解法 1 · 两次 DFS
     * 要把树画进 $m×(2^{h+1}-1)$ 的矩阵，列位置由高度公式给出。必须先知道 $h$ 才能定宽度。 第一次 DFS 求高，按公式开矩阵；第二次 DFS 把节点写到 $(r,c)$，左右孩子列偏移 $2^{h-r-1}$。
     * 时间复杂度 O(h 2^h)，空间复杂度 O(h)。其中 h 是二叉树的高度。忽略结果返回值的空间消耗。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0655.Print%20Binary%20Tree/README.md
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
            public List<List<String>> printTree(TreeNode root) {
                int h = height(root);
                int m = h + 1, n = (1 << (h + 1)) - 1;
                String[][] res = new String[m][n];
                for (int i = 0; i < m; ++i) {
                    Arrays.fill(res[i], "");
                }
                dfs(root, res, h, 0, (n - 1) / 2);
                List<List<String>> ans = new ArrayList<>();
                for (String[] t : res) {
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [["","1",""]] → [["","1",""],["2","",""]]。
                    ans.add(Arrays.asList(t));
                }
                return ans;
            }

            private void dfs(TreeNode root, String[][] res, int h, int r, int c) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                res[r][c] = String.valueOf(root.val);
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, res, h, r + 1, c - (1 << (h - r - 1)));
                dfs(root.right, res, h, r + 1, c + (1 << (h - r - 1)));
            }

            private int height(TreeNode root) {
                if (root == null) {
                    return -1;
                }
                return 1 + Math.max(height(root.left), height(root.right));
            }
        }
    }

    /**
     * 解法 2 · 两次 BFS
     * 高度与填表都可以改成 BFS：按层数得 $h$，再带坐标入队填写，避免递归。
     * 时间复杂度 O(h 2^h)，空间复杂度 O(h)。其中 h 是二叉树的高度。忽略结果返回值的空间消耗。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0655.Print%20Binary%20Tree/README.md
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
            public List<List<String>> printTree(TreeNode root) {
                int h = height(root);
                int m = h + 1, n = (1 << (h + 1)) - 1;
                String[][] res = new String[m][n];
                for (int i = 0; i < m; ++i) {
                    Arrays.fill(res[i], "");
                }
                Deque<Tuple> q = new ArrayDeque<>();
                q.offer(new Tuple(root, 0, (n - 1) / 2));
                while (!q.isEmpty()) {
                    Tuple p = q.pollFirst();
                    // 1. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(1) → 树节点(2)。
                    root = p.node;
                    int r = p.r, c = p.c;
                    res[r][c] = String.valueOf(root.val);
                    if (root.left != null) {
                        q.offer(new Tuple(root.left, r + 1, c - (1 << (h - r - 1))));
                    }
                    if (root.right != null) {
                        q.offer(new Tuple(root.right, r + 1, c + (1 << (h - r - 1))));
                    }
                }
                List<List<String>> ans = new ArrayList<>();
                for (String[] t : res) {
                    ans.add(Arrays.asList(t));
                }
                return ans;
            }

            private int height(TreeNode root) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                int h = -1;
                while (!q.isEmpty()) {
                    ++h;
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int n = q.size(); n > 0; --n) {
                        root = q.pollFirst();
                        if (root.left != null) {
                            q.offer(root.left);
                        }
                        if (root.right != null) {
                            q.offer(root.right);
                        }
                    }
                }
                return h;
            }
        }

        public static class Tuple {
            TreeNode node;
            int r;
            int c;

            public Tuple(TreeNode node, int r, int c) {
                this.node = node;
                this.r = r;
                this.c = c;
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(h · 2^h)，空间 O(h · 2^h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/655.%20Print%20Binary%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public List<List<String>> printTree(TreeNode root) {
            final int m = maxHeight(root);
            final int n = (int) Math.pow(2, m) - 1;
            List<List<String>> ans = new ArrayList<>();
            List<String> row = new ArrayList<>();

            for (int i = 0; i < n; ++i)
              row.add("");

            for (int i = 0; i < m; ++i)
              ans.add(new ArrayList<>(row));

            dfs(root, 0, 0, n - 1, ans);
            return ans;
          }

          private int maxHeight(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return 0;
            return 1 + Math.max(maxHeight(root.left), maxHeight(root.right));
          }

          private void dfs(TreeNode root, int row, int left, int right, List<List<String>> ans) {
            if (root == null)
              return;

            final int mid = (left + right) / 2;
            ans.get(row).set(mid, Integer.toString(root.val));
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, row + 1, left, mid - 1, ans);
            dfs(root.right, row + 1, mid + 1, right, ans);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(655, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":655,\"name\":\"printTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2]],\"expected\":[[\"\",\"1\",\"\"],[\"2\",\"\",\"\"]]},{\"inputs\":[[1,2,3,null,4]],\"expected\":[[\"\",\"\",\"\",\"1\",\"\",\"\",\"\"],[\"\",\"2\",\"\",\"\",\"\",\"3\",\"\"],[\"\",\"\",\"4\",\"\",\"\",\"\",\"\"]]}]}";
}
