package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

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
 * LeetCode 1305 · 两棵二叉搜索树中的所有元素 / All Elements in Two Binary Search Trees · Medium
 * 配套笔记  ../LT_1305_二叉树与多叉树_两棵二叉搜索树中的所有元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,4],[1,0,3]] → [0,1,1,2,3,4]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1118
 * https://leetcode.cn/problems/all-elements-in-two-binary-search-trees/
 * DFS + 归并
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1305.All%20Elements%20in%20Two%20Binary%20Search%20Trees/README.md
 */
public class LT1305AllElementsInTwoBinarySearchTrees {
    /**
     * 解法 1 · DFS + 归并
     * 两棵 BST 的全部节点值需要排成非递减序列。收集后整体排序为 $O((n+m) log(n+m))$，没有用到有序性。中序遍历一棵 BST 已得到有序序列，因此分别中序得到 $a$、 $b$，再按归并两路有序数组的方式合并，线性即可完成。
     * 时间复杂度 O(n+m)，空间复杂度 O(n+m)。其中 n 和 m 分别是两棵树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1305.All%20Elements%20in%20Two%20Binary%20Search%20Trees/README.md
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
            public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
                List<Integer> a = new ArrayList<>();
                List<Integer> b = new ArrayList<>();
                dfs(root1, a);
                dfs(root2, b);
                int m = a.size(), n = b.size();
                int i = 0, j = 0;
                List<Integer> ans = new ArrayList<>();
                while (i < m && j < n) {
                    if (a.get(i) <= b.get(j)) {
                        ans.add(a.get(i++));
                    } else {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [0] → [0,1,1] → [0,1,1,2,3]。
                        ans.add(b.get(j++));
                    }
                }
                while (i < m) {
                    ans.add(a.get(i++));
                }
                while (j < n) {
                    ans.add(b.get(j++));
                }
                return ans;
            }

            private void dfs(TreeNode root, List<Integer> nums) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, nums);
                nums.add(root.val);
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right, nums);
            }
        }
    }


    /**
     * 解法 2 · 中序、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1305_all_elements_in_two_binary_search_trees/Solution.java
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
            public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
                List<Integer> list1 = getAllNodes(root1);
                List<Integer> list2 = getAllNodes(root2);
                List<Integer> merged = new ArrayList<>();
                merged.addAll(list1);
                merged.addAll(list2);
                Collections.sort(merged);
                return merged;
            }

            private List<Integer> getAllNodes(TreeNode root) {
                List<Integer> list = new ArrayList<>();
                return inorder(root, list);
            }

            private List<Integer> inorder(TreeNode root, List<Integer> result) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return result;
                }
                inorder(root.left, result);
                // 2. 样例 1 中，观察本行执行后 result 的变化（节选）  [1] → [1,2] → [1,2,4] → [0]。
                result.add(root.val);
                return inorder(root.right, result);
            }
        }
    }

    /**
     * 解法 3 · 排序、递归
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/11-Binary-Tree/3-Advance/1305-all-elements-in-two-binary-search-trees/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
                List<Integer> res = new ArrayList<>();
                dfs(root1, res);
                dfs(root2, res);

                Collections.sort(res);
                return res;
            }

            private void dfs(TreeNode node, List<Integer> nums) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, nums);
                nums.add(node.val);
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.right, nums);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1305, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1305,\"name\":\"getAllElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,4],[1,0,3]],\"expected\":[0,1,1,2,3,4]},{\"inputs\":[[1,null,8],[8,1]],\"expected\":[1,1,8,8]}]}";
}
