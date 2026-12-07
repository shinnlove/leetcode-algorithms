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
 * LeetCode 652 · 寻找重复的子树 / Find Duplicate Subtrees · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #607
 * https://leetcode.cn/problems/find-duplicate-subtrees/
 * 后序遍历、枚举所有候选 (DFS)、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0652.Find%20Duplicate%20Subtrees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-subtrees.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/652.%20Find%20Duplicate%20Subtrees
 */
public class LT0652FindDuplicateSubtrees {
    /**
     * 解法 1 · 后序遍历
     * 两棵子树相同当结构与值都相同。两两比较子树是平方级，且同构判定本身不便。 后序把子树序列化成字符串，用计数表记录；某序列第一次变成 $2$ 时把根加入答案，避免同一形态重复输出。
     * 序列化子树时链状树可能累计 O(n²) 个字符。时间与存储上界 O(n²)；使用整数签名归并时均可降至期望 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0652.Find%20Duplicate%20Subtrees/README.md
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
            private Map<String, Integer> counter;
            private List<TreeNode> ans;

            public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
                counter = new HashMap<>();
                ans = new ArrayList<>();
                dfs(root);
                return ans;
            }

            private String dfs(TreeNode root) {
                if (root == null) {
                    return "#";
                }
                String v = root.val + "," + dfs(root.left) + "," + dfs(root.right);
                counter.put(v, counter.getOrDefault(v, 0) + 1);
                if (counter.get(v) == 2) {
                    ans.add(root);
                }
                return v;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选 (DFS)
     * The most straightforward way to find duplicate subtrees is to compare every subtree with every other subtree. We first collect all nodes using DFS, then for each pair of nodes, we check if their subtrees are structurally identical with matching values. When we find a match, we add one representative to the result and mark both as seen to avoid duplicates.
     * 时间: O(n ^ 3) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-subtrees.md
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
            public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
                List<TreeNode> res = new ArrayList<>();
                Set<TreeNode> seen = new HashSet<>();
                List<TreeNode> subTree = new ArrayList<>();
                dfs(root, subTree);

                for (int i = 0; i < subTree.size(); i++) {
                    if (seen.contains(subTree.get(i))) continue;
                    for (int j = i + 1; j < subTree.size(); j++) {
                        if (seen.contains(subTree.get(j))) continue;

                        if (same(subTree.get(i), subTree.get(j))) {
                            if (!seen.contains(subTree.get(i))) {
                                res.add(subTree.get(i));
                                seen.add(subTree.get(i));
                            }
                            seen.add(subTree.get(j));
                        }
                    }
                }
                return res;
            }

            private boolean same(TreeNode node1, TreeNode node2) {
                if (node1 == null && node2 == null) return true;
                if (node1 == null || node2 == null) return false;
                return node1.val == node2.val &&
                       same(node1.left, node2.left) &&
                       same(node1.right, node2.right);
            }

            private void dfs(TreeNode root, List<TreeNode> subTree) {
                if (root == null) return;
                subTree.add(root);
                dfs(root.left, subTree);
                dfs(root.right, subTree);
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/652.%20Find%20Duplicate%20Subtrees
     */
    public static class Method3 {
        public static class Solution {
          public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
            List<TreeNode> ans = new ArrayList<>();
            Map<String, Integer> count = new HashMap<>();
            encode(root, count, ans);
            return ans;
          }

          private String encode(TreeNode root, Map<String, Integer> count, List<TreeNode> ans) {
            if (root == null)
              return "";

            final String encoded =
                root.val + "#" + encode(root.left, count, ans) + "#" + encode(root.right, count, ans);
            if (count.merge(encoded, 1, Integer::sum) == 2)
              ans.add(root);
            return encoded;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(652, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":652,\"name\":\"findDuplicateSubtrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,null,2,4,null,null,4]],\"expected\":[[2,4],[4]]},{\"inputs\":[[2,1,1]],\"expected\":[[1]]},{\"inputs\":[[2,2,2,3,null,3,null]],\"expected\":[[2,3],[3]]}]}";
}
