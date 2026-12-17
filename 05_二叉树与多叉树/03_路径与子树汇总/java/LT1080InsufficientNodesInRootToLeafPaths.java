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
 * LeetCode 1080 · 根到叶路径上的不足节点 / Insufficient Nodes in Root to Leaf Paths · Medium
 * 配套笔记  ../LT_1080_二叉树与多叉树_根到叶路径上的不足节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14],1] → [1,2,3,4,null,null,7,8,9,null,14]
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1273
 * https://leetcode.cn/problems/insufficient-nodes-in-root-to-leaf-paths/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
 */
public class LT1080InsufficientNodesInRootToLeafPaths {
    /**
     * 解法 1 · 递归
     * 要删掉所有根到叶路径和小于 $limit$ 的节点。从叶往上：一条路径的合法性在叶子才能判定，父节点仅当左右都删光时才失去存在意义。 $n≤ 5000$，一次后序即可。 下行时把 $limit$ 减去当前值。叶子在剩余 $limit>0$ 时删除。内部节点先处理左右孩子，若两边都空则自身也删。 返回新的子树根，可能为空。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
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
            public TreeNode sufficientSubset(TreeNode root, int limit) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                // 2. 样例 1 中，观察本行执行后 limit 的变化（节选）  0 → -2 → -6 → -14。
                limit -= root.val;
                if (root.left == null && root.right == null) {
                    return limit > 0 ? null : root;
                }
                root.left = sufficientSubset(root.left, limit);
                root.right = sufficientSubset(root.right, limit);
                return root.left == null && root.right == null ? null : root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1080, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1080,\"name\":\"sufficientSubset\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14],1],\"expected\":[1,2,3,4,null,null,7,8,9,null,14]},{\"inputs\":[[5,4,8,11,null,17,4,7,1,null,null,5,3],22],\"expected\":[5,4,8,11,null,17,4,7,null,null,null,5]},{\"inputs\":[[1,2,-3,-5,null,4,null],-1],\"expected\":[1,null,-3,4]}]}";
}
