package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 257 · 二叉树的所有路径 / Binary Tree Paths · Easy
 * 配套笔记  ../LT_0257_二叉树与多叉树_二叉树的所有路径.md
 * 输出所有根到叶路径。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,5]] → ["1->2->5","1->3"]
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #437
 * https://leetcode.cn/problems/binary-tree-paths/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0257.Binary%20Tree%20Paths/README.md
 */
public class LT0257BinaryTreePaths {
    /**
     * 解法 1 · DFS
     * 根到叶的路径需在遍历时记下沿途结点。DFS 下行时把当前值加入路径，到达叶子则拼接进答案，返回时弹出以回溯。 我们可以使用深度优先搜索的方法遍历整棵二叉树，每一次我们将当前的节点添加到路径中。如果当前的节点是叶子节点，则我们将整个路径加入到答案中。否则我们继续递归遍历节点的孩子节点。最后当我们递归结束返回到当前节点时，我们需要将当前节点从路径中删除。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0257.Binary%20Tree%20Paths/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();
            private List<String> t = new ArrayList<>();

            public List<String> binaryTreePaths(TreeNode root) {
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                t.add(root.val + "");
                if (root.left == null && root.right == null) {
                    ans.add(String.join("->", t));
                } else {
                    // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    dfs(root.left);
                    dfs(root.right);
                }
                t.remove(t.size() - 1);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 含路径复制时总时间 O(nh)，所有返回路径的总长另计。路径栈 O(h)，若保留多条路径或中间字符串，最多 O(nh)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0257_binary_tree_paths/Solution.java
     */
    public static class Method2 {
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
            private List<String> result;
            private StringBuilder sb;

            public List<String> binaryTreePaths(TreeNode root) {
                result = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return result;
                }
                sb = new StringBuilder();
                walkThrough(root);
                return result;
            }

            private void walkThrough(TreeNode root) {
                assert root != null;
                // 2. 样例 1 中，观察本行执行后 length 的变化（节选）  0 → 3 → 6 → 3。
                int length = sb.length();
                sb.append(root.val);
                length = sb.length() - length;
                if (root.left == null && root.right == null) {
                    // leaf node.
                    result.add(sb.toString());
                    sb.delete(sb.length() - length, sb.length());
                    return;
                }
                sb.append("->");
                length += 2;
                if (root.left != null) {
                    walkThrough(root.left);
                }
                if (root.right != null) {
                    walkThrough(root.right);
                }
                sb.delete(sb.length() - length, sb.length());
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(257, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":257,\"name\":\"binaryTreePaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,null,5]],\"expected\":[\"1->2->5\",\"1->3\"]},{\"inputs\":[[1]],\"expected\":[\"1\"]}]}";
}
