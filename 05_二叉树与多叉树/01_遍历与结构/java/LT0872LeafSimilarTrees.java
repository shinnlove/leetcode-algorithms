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
 * LeetCode 872 · 叶子相似的树 / Leaf-Similar Trees · Easy
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #329
 * https://leetcode.cn/problems/leaf-similar-trees/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0872.Leaf-Similar%20Trees/README.md
 */
public class LT0872LeafSimilarTrees {
    /**
     * 解法 1 · DFS
     * 比较两棵树从左到右的叶值序列。树很小，分别 DFS 收集叶子再比较即可。 左右皆空视为叶子。两棵树各收集一次，序列相等则为相似。 我们可以使用深度优先搜索来遍历两棵树的叶子节点，分别将叶子节点的值存储在两个列表 $l_1$ 和 $l_2$ 中，最后比较两个列表是否相等。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0872.Leaf-Similar%20Trees/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean leafSimilar(TreeNode root1, TreeNode root2) {
                List<Integer> l1 = new ArrayList<>();
                List<Integer> l2 = new ArrayList<>();
                dfs(root1, l1);
                dfs(root2, l2);
                return l1.equals(l2);
            }

            private void dfs(TreeNode root, List<Integer> nums) {
                if (root.left == root.right) {
                    nums.add(root.val);
                    return;
                }
                if (root.left != null) {
                    dfs(root.left, nums);
                }
                if (root.right != null) {
                    dfs(root.right, nums);
                }
            }
        }
    }


    /**
     * 解法 2 · 迭代 深度优先搜索
     * Rather than collecting all leaves first, we can compare leaves one at a time using two parallel iterative traversals. Each tree maintains its own stack. We advance each stack until we find the next leaf, compare the two leaves, and continue. This approach can exit early if a mismatch is found without traversing the entire trees.
     * 时间: O(n + m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/leaf-similar-trees.md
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
            public boolean leafSimilar(TreeNode root1, TreeNode root2) {
                Stack<TreeNode> stack1 = new Stack<>();
                Stack<TreeNode> stack2 = new Stack<>();
                stack1.push(root1);
                stack2.push(root2);

                while (!stack1.isEmpty() && !stack2.isEmpty()) {
                    if (getPathLeaf(stack1) != getPathLeaf(stack2)) {
                        return false;
                    }
                }
                return stack1.isEmpty() && stack2.isEmpty();
            }

            private int getPathLeaf(Stack<TreeNode> stack) {
                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();
                    if (node.right != null) {
                        stack.push(node.right);
                    }
                    if (node.left != null) {
                        stack.push(node.left);
                    }
                    if (node.left == null && node.right == null) {
                        return node.val;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(872, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":872,\"name\":\"leafSimilar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,9,8,null,null,7,4],[3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]],\"expected\":true},{\"inputs\":[[1,2,3],[1,3,2]],\"expected\":false}]}";
}
