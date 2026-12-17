package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 1026 · 节点与其祖先之间的最大差值 / Maximum Difference Between Node and Ancestor · Medium
 * 配套笔记  ../LT_1026_二叉树与多叉树_节点与其祖先之间的最大差值.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,3,10,1,6,null,14,null,null,4,7,13]] → 7
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1139
 * https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
 */
public class LT1026MaximumDifferenceBetweenNodeAndAncestor {
    /**
     * 解法 1 · DFS
     * 对每个节点向上收集全部祖先再求最大差， $n≤ 5000$ 时路径重复、时间偏大。路径上真正用到的只有祖先的最小值与最大值。 下行时把当前路径的 $mi,mx$ 传给子节点，在每个节点用 $|val-mi|$ 与 $|val-mx|$ 更新全局答案，再把本节点纳入区间后继续。 一次 DFS 遍历整棵树即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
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
            private int ans;

            public int maxAncestorDiff(TreeNode root) {
                dfs(root, root.val, root.val);
                return ans;
            }

            private void dfs(TreeNode root, int mi, int mx) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                int x = Math.max(Math.abs(mi - root.val), Math.abs(mx - root.val));
                // 2. ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                ans = Math.max(ans, x);
                mi = Math.min(mi, root.val);
                // 3. mx 是滚动维护的历史最大值。新候选 root.val 不能改进时保留原值。
                mx = Math.max(mx, root.val);
                dfs(root.left, mi, mx);
                dfs(root.right, mi, mx);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1026_maximum_difference_between_node_and_ancestor/Solution.java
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
            private int max = 0;

            public int maxAncestorDiff(TreeNode root) {
                traverse(root, -1, -1);
                return max;
            }

            private void traverse(TreeNode root, int maxAncestor, int minAncestor) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (maxAncestor == -1) {
                    traverse(root.left, root.val, root.val);
                    traverse(root.right, root.val, root.val);
                }
                if (maxAncestor != -1) {
                    // 2. max 是滚动维护的历史最大值。新候选 Math.abs(maxAncestor - root.val) 不能改进时保留原值。
                    max = Math.max(max, Math.abs(maxAncestor - root.val));
                    max = Math.max(max, Math.abs(minAncestor - root.val));

                    traverse(root.left, Math.max(root.val, maxAncestor), Math.min(root.val, minAncestor));
                    traverse(root.right, Math.max(root.val, maxAncestor), Math.min(root.val, minAncestor));
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1026, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1026,\"name\":\"maxAncestorDiff\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,3,10,1,6,null,14,null,null,4,7,13]],\"expected\":7},{\"inputs\":[[1,null,2,null,0,3]],\"expected\":3}]}";
}
