package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;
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
 * LeetCode 863 · 二叉树中所有距离为 K 的结点 / All Nodes Distance K in Binary Tree · Medium
 * 配套笔记  ../LT_0863_二叉树与多叉树_二叉树中所有距离为_K_的结点.md
 * 加父边后做距离 K 的图遍历。
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,2] → [7,4,1]
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #202
 * https://leetcode.cn/problems/all-nodes-distance-k-in-binary-tree/
 * DFS + 哈希表、DFS、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-nodes-distance-k-in-binary-tree.cpp
 */
public class LT0863AllNodesDistanceKInBinaryTree {
    /**
     * 解法 1 · DFS + 哈希表
     * 在二叉树中找与 $target$ 距离为 $k$ 的结点。只有向下的孩子指针时，无法走向父结点。结点至多 $500$ 个，可先建父指针再从 $target$ 向外走 $k$ 步。 第一次 DFS 记下每个结点的父亲，第二次从 $target$ 向左、右、父三向扩展，避开来路，深度为 $0$ 时收集结点。 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<TreeNode, TreeNode> g = new HashMap<>();
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
                // 在二叉树中找与 target 距离为 k 的结点。只有向下的孩子指针时，无法走向父结点。结点至多 500 个，可先建父指针再从 target 向外走 k 步。 第一次 DFS 记下每个结点的父亲，第二次从 target 向左、右、父三向扩展，避开来路，深度为 0 时收集结点。
                dfs(root, null);
                dfs2(target, null, k);
                return ans;
            }

            private void dfs(TreeNode root, TreeNode fa) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                g.put(root, fa);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, root);
                dfs(root.right, root);
            }

            private void dfs2(TreeNode root, TreeNode fa, int k) {
                if (root == null) {
                    return;
                }
                if (k == 0) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [7] → [7,4] → [7,4,1]。
                    ans.add(root.val);
                    return;
                }
                for (TreeNode nxt : new TreeNode[] {root.left, root.right, g.get(root)}) {
                    if (nxt != fa) {
                        dfs2(nxt, root, k - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · DFS、哈希计数、哈希集合
     * 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
     * ；时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
     */
    public static class Method2 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            private Map<TreeNode, TreeNode> g = new HashMap<>();
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
                dfs(root, null);
                dfs2(target, null, k);
                return ans;
            }

            private void dfs(TreeNode root, TreeNode fa) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                g.put(root, fa);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, root);
                dfs(root.right, root);
            }

            private void dfs2(TreeNode root, TreeNode fa, int k) {
                if (root == null) {
                    return;
                }
                if (k == 0) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [7] → [7,4] → [7,4,1]。
                    ans.add(root.val);
                    return;
                }
                for (TreeNode nxt : new TreeNode[] {root.left, root.right, g.get(root)}) {
                    if (nxt != fa) {
                        dfs2(nxt, root, k - 1);
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0863_all_nodes_distance_k_in_binary_tree/Solution.java
     */
    public static class Method3 {
        /*
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            private void kFar(TreeNode root, int k, TreeNode visited, List<Integer> ls) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || k < 0 || root == visited) {
                    return;
                }
                if (k == 0) {
                    // 2. 样例 1 中，观察本行执行后 ls 的变化（节选）  [7] → [7,4] → [7,4,1]。
                    ls.add(root.val);
                    return;
                }
                kFar(root.left, k - 1, visited, ls);
                kFar(root.right, k - 1, visited, ls);
            }

            public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
                List<Integer> ls = new ArrayList<>();
                if (k == 0) {
                    ls.add(target.val);
                    return ls;
                }
                nodeToRoot(root, target, k, ls);
                return ls;
            }

            private int nodeToRoot(TreeNode root, TreeNode target, int k, List<Integer> ls) {
                if (root == null) {
                    return -1;
                }
                if (root.val == target.val) {
                    kFar(root, k, null, ls);
                    return 1;
                }
                int ld = nodeToRoot(root.left, target, k, ls);
                if (ld != -1) {
                    kFar(root, k - ld, root.left, ls);
                    return ld + 1;
                }
                int rd = nodeToRoot(root.right, target, k, ls);
                if (rd != -1) {
                    kFar(root, k - rd, root.right, ls);
                    return rd + 1;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(863, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":863,\"name\":\"distanceK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,2],\"expected\":[7,4,1]},{\"inputs\":[[1],1,3],\"expected\":[]}]}";
}
