package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1110 · 删点成林 / Delete Nodes And Return Forest · Medium
 * 配套笔记  ../LT_1110_二叉树与多叉树_删点成林.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],[3,5]] → [[1,2,null,4],[6],[7]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #572
 * https://leetcode.cn/problems/delete-nodes-and-return-forest/
 * DFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-nodes-and-return-forest.cpp
 */
public class LT1110DeleteNodesAndReturnForest {
    /**
     * 解法 1 · DFS
     * 删除若干结点后，原树裂成森林；新根是「自身未删，且父结点被删（或本为原根）」的结点。后序 DFS 先处理完左右子树，再决定当前结点是否删除：若删除，则仍然存活的孩子各自成为新树的根。 待删集合放入哈希表，判断为期望常数时间。根若未被删除，最后再加入答案。 我们先用哈希表或者一个长度为 $1001$ 的数组 $s$ 记录所有需要删除的节点。 接下来，设计一个函数 $dfs(root)$，它会返回以 $root$ 为根的子树中，删除所有需要删除的节点后的树的根节点。函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，那么我们返回空； - 否则，我们递归执行 $dfs(root.left)$ 和 $dfs(root.right)$，并将返回值分别赋给 $root.left$ 和 $root.right$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
     */
    public static class Method1 {
        public static class Solution {
            private boolean[] s = new boolean[1001];
            private List<TreeNode> ans = new ArrayList<>();

            public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
                // 删除若干结点后，原树裂成森林；新根是「自身未删，且父结点被删（或本为原根）」的结点。后序 DFS 先处理完左右子树，再决定当前结点是否删除：若删除，则仍然存活的孩子各自成为新树的根。 待删集合放入哈希表，判断为期望常数时间。根若未被删除，最后再加入答案。
                for (int x : to_delete) {
                    s[x] = true;
                }
                if (dfs(root) != null) {
                    ans.add(root);
                }
                return ans;
            }

            private TreeNode dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                root.left = dfs(root.left);
                root.right = dfs(root.right);
                if (!s[root.val]) {
                    return root;
                }
                if (root.left != null) {
                    ans.add(root.left);
                }
                if (root.right != null) {
                    ans.add(root.right);
                }
                return null;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n+d)，删除集合 O(d)，树高 h 的递归栈 O(h)，另计返回的森林。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1110.java
     */
    public static class Method2 {
        public static class Solution {
        // use DFS/Post-order traversal
        // key to recognize to apply post-order traversal: we need to handle subtree/children first
        // before handling the root.
        // it is in this case, handle children first in case children do not need to be removed and
        // the parent needs to be removed,
        // so we avoid the case of prematurely removing the parent before handling its children
        // credit: https://leetcode.com/problems/delete-nodes-and-return-forest/editorial/
        public List<TreeNode> delNodes(TreeNode root, int[] toDelete) {
            List<TreeNode> forest = new ArrayList<>();
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return forest;
            }
            Set<Integer> deleteSet = new HashSet<>();
            for (int d : toDelete) {
                // 2. 样例 1 中，观察本行执行后 deleteSet 的变化（节选）  [3] → [3,5]。
                deleteSet.add(d);
            }
            root = postOrder(root, deleteSet, forest);
            if (root != null) {
                forest.add(root);
            }
            return forest;
        }

        private TreeNode postOrder(TreeNode root, Set<Integer> deleteSet, List<TreeNode> forest) {
            if (root == null) {
                return null;
            }
            root.left = postOrder(root.left, deleteSet, forest);
            root.right = postOrder(root.right, deleteSet, forest);
            if (deleteSet.contains(root.val)) {
                if (root.left != null) {
                    forest.add(root.left);
                }
                if (root.right != null) {
                    forest.add(root.right);
                }
                // return null to its parent to delete the current node
                return null;
            }
            return root;
        }

        }
    }


    /**
     * 解法 3 · 哈希集合、队列
     * 时间 O(n+d)，删除集合 O(d)，树高 h 的递归栈 O(h)，另计返回的森林。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1101_1200/s1110_delete_nodes_and_return_forest/Solution.java
     */
    public static class Method3 {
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
            private Set<Integer> toDelete;
            private Queue<TreeNode> nodes = new LinkedList<>();

            private TreeNode deleteAndSplit(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                if (toDelete.contains(root.val)) {
                    if (root.left != null) {
                        nodes.add(root.left);
                    }
                    if (root.right != null) {
                        nodes.add(root.right);
                    }
                    return null;
                }
                root.left = deleteAndSplit(root.left);
                root.right = deleteAndSplit(root.right);
                return root;
            }

            public List<TreeNode> delNodes(TreeNode root, int[] localToDelete) {
                toDelete = new HashSet<>();
                for (int node : localToDelete) {
                    // 2. 样例 1 中，观察本行执行后 toDelete 的变化（节选）  [3] → [3,5]。
                    toDelete.add(node);
                }
                nodes.add(root);
                List<TreeNode> forests = new ArrayList<>();
                while (!nodes.isEmpty()) {
                    TreeNode node = nodes.poll();
                    node = deleteAndSplit(node);
                    if (node != null) {
                        forests.add(node);
                    }
                }
                return forests;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1110, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1110,\"name\":\"delNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7],[3,5]],\"expected\":[[1,2,null,4],[6],[7]]},{\"inputs\":[[1,2,4,null,3],[3]],\"expected\":[[1,2,4]]}]}";
}
