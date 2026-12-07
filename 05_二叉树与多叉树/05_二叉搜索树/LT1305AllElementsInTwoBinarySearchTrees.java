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
                if (root == null) {
                    return;
                }
                dfs(root.left, nums);
                nums.add(root.val);
                dfs(root.right, nums);
            }
        }
    }


    /**
     * 解法 2 · 中序、排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(merged);
                return merged;
            }

            private List<Integer> getAllNodes(TreeNode root) {
                List<Integer> list = new ArrayList<>();
                return inorder(root, list);
            }

            private List<Integer> inorder(TreeNode root, List<Integer> result) {
                if (root == null) {
                    return result;
                }
                inorder(root.left, result);
                result.add(root.val);
                return inorder(root.right, result);
            }
        }
    }

    /**
     * 解法 3 · 排序、递归
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/11-Binary-Tree/3-Advance/1305-all-elements-in-two-binary-search-trees/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
                List<Integer> res = new ArrayList<>();
                dfs(root1, res);
                dfs(root2, res);

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(res);
                return res;
            }

            private void dfs(TreeNode node, List<Integer> nums) {
                if (node == null) {
                    return;
                }
                dfs(node.left, nums);
                nums.add(node.val);
                dfs(node.right, nums);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1305, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1305,\"name\":\"getAllElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,4],[1,0,3]],\"expected\":[0,1,1,2,3,4]},{\"inputs\":[[1,null,8],[8,1]],\"expected\":[1,1,8,8]}]}";
}
