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
 * 配套笔记  ../LT_0652_二叉树与多叉树_寻找重复的子树.md
 * 后序序列化与频数：每棵子树编码为根值、左编码、右编码，空节点也写入标记。编码第二次出现时收录根节点，之后不重复收录同一种结构。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,null,2,4,null,null,4]] → [[2,4],[4]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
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
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return "#";
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                String v = root.val + "," + dfs(root.left) + "," + dfs(root.right);
                counter.put(v, counter.getOrDefault(v, 0) + 1);
                if (counter.get(v) == 2) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [树节点(4)] → [树节点(4),树节点(2)]。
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
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < subTree.size(); j++) {
                        if (seen.contains(subTree.get(j))) continue;

                        if (same(subTree.get(i), subTree.get(j))) {
                            if (!seen.contains(subTree.get(i))) {
                                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [树节点(2)] → [树节点(2),树节点(4)]。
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
                // 3. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node1 == null && node2 == null) return true;
                if (node1 == null || node2 == null) return false;
                return node1.val == node2.val &&
                       same(node1.left, node2.left) &&
                       same(node1.right, node2.right);
            }

            private void dfs(TreeNode root, List<TreeNode> subTree) {
                // 4. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return;
                subTree.add(root);
                dfs(root.left, subTree);
                dfs(root.right, subTree);
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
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
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return "";

            final String encoded =
                root.val + "#" + encode(root.left, count, ans) + "#" + encode(root.right, count, ans);
            // 2. count 用 encoded 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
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
