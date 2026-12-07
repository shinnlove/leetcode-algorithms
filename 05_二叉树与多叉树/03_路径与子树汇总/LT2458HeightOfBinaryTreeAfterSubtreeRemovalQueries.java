package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 2458 · 移除子树后的二叉树高度 / Height of Binary Tree After Subtree Removal Queries · Hard
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1280
 * https://leetcode.cn/problems/height-of-binary-tree-after-subtree-removal-queries/
 * 两次 DFS、DFS、记忆化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
 */
public class LT2458HeightOfBinaryTreeAfterSubtreeRemovalQueries {
    /**
     * 解法 1 · 两次 DFS
     * 每次删除一个非根子树后问树高， $n ≤ 10^5$、 $q ≤ 10^4$，不能每次重算。删去 $x$ 后的高度，是根到其他叶子的最长链，等于「经过 $x$ 的兄弟侧」与「祖先上其他分叉」的较大者。 第一次 DFS 记下每棵子树高度 $d$。第二次带着「删除当前点后的高度 $rest$」下行：进入左子时， $rest$ 与「当前深度 $+$ 右子高度」取大；右子对称。结果写入 $res[val]$。
     * 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是树的节点数和查询数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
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
            private Map<TreeNode, Integer> d = new HashMap<>();
            private int[] res;

            public int[] treeQueries(TreeNode root, int[] queries) {
                f(root);
                res = new int[d.size() + 1];
                d.put(null, 0);
                dfs(root, -1, 0);
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    ans[i] = res[queries[i]];
                }
                return ans;
            }

            private void dfs(TreeNode root, int depth, int rest) {
                if (root == null) {
                    return;
                }
                ++depth;
                res[root.val] = rest;
                dfs(root.left, depth, Math.max(rest, depth + d.get(root.right)));
                dfs(root.right, depth, Math.max(rest, depth + d.get(root.left)));
            }

            private int f(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int l = f(root.left), r = f(root.right);
                d.put(root, 1 + Math.max(l, r));
                return d.get(root);
            }
        }
    }

    /**
     * 解法 2 · DFS、记忆化
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
     */
    public static class Method2 {
        public static class Solution {
          public int[] treeQueries(TreeNode root, int[] queries) {
            int[] ans = new int[queries.length];

            dfs(root, 0, 0);

            for (int i = 0; i < queries.length; ++i)
              ans[i] = valToMaxHeight.get(queries[i]);

            return ans;
          }

          // valToMaxHeight[val] := the maximum height without the node with `val`
          private Map<Integer, Integer> valToMaxHeight = new HashMap<>();
          // valToHeight[val] := the height of the node with `val`
          private Map<Integer, Integer> valToHeight = new HashMap<>();

          private int height(TreeNode root) {
            if (root == null)
              return 0;
            if (valToHeight.containsKey(root.val))
              return valToHeight.get(root.val);
            final int h = 1 + Math.max(height(root.left), height(root.right));
            valToHeight.put(root.val, h);
            return h;
          }

          // maxHeight := the maximum height without the current node `root`
          private void dfs(TreeNode root, int depth, int maxHeight) {
            if (root == null)
              return;
            valToMaxHeight.put(root.val, maxHeight);
            dfs(root.left, depth + 1, Math.max(maxHeight, depth + height(root.right)));
            dfs(root.right, depth + 1, Math.max(maxHeight, depth + height(root.left)));
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2458, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2458,\"name\":\"treeQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,2,null,6,5,null,null,null,null,null,7],[4]],\"expected\":[2]},{\"inputs\":[[5,8,9,2,1,3,7,4,6],[3,2,4,8]],\"expected\":[3,2,3,2]}]}";
}
