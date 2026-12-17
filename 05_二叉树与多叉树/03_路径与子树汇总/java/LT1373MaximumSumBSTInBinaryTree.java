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
 * LeetCode 1373 · 二叉搜索子树的最大键值和 / Maximum Sum BST in Binary Tree · Hard
 * 配套笔记  ../LT_1373_二叉树与多叉树_二叉搜索子树的最大键值和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]] → 20
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #637
 * https://leetcode.cn/problems/maximum-sum-bst-in-binary-tree/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1373.Maximum%20Sum%20BST%20in%20Binary%20Tree/README.md
 */
public class LT1373MaximumSumBSTInBinaryTree {
    /**
     * 解法 1 · DFS
     * 求任意子树中，本身为 BST 的那些子树的最大节点和。自顶向下验证 BST 会对同一子树重复判断。后序返回四元组：是否为 BST、最小、最大、子树和。左右都是 BST 且 $l_{mx}<root.val<r_{mi}$ 时，当前树合法，用其和更新答案。空树视为合法，最小为正无穷、最大为负无穷。 判断一棵树是否是二叉搜索树，需要满足以下四个条件： - 左子树是二叉搜索树； - 右子树是二叉搜索树； - 左子树的最大值小于根节点的值； - 右子树的最小值大于根节点的值。 因此，我们设计一个函数 $dfs(root)$，函数的返回值是一个四元组 $(bst, mi, mx, s)$，其中： - 数字 $bst$ 表示以 $root$ 为根的树是否是二叉搜索树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1373.Maximum%20Sum%20BST%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;
            private final int inf = 1 << 30;

            public int maxSumBST(TreeNode root) {
                // 求任意子树中，本身为 BST 的那些子树的最大节点和。自顶向下验证 BST 会对同一子树重复判断。后序返回四元组：是否为 BST、最小、最大、子树和。左右都是 BST 且 l_{mx}<root.val<r_{mi} 时，当前树合法，用其和更新答案。空树视为合法，最小为正无穷、最大为负无穷。
                dfs(root);
                return ans;
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[] {1, inf, -inf, 0};
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int[] l = dfs(root.left);
                int[] r = dfs(root.right);
                int v = root.val;
                if (l[0] == 1 && r[0] == 1 && l[2] < v && r[1] > v) {
                    int s = v + l[3] + r[3];
                    // 3. ans 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
                    ans = Math.max(ans, s);
                    return new int[] {1, Math.min(l[1], v), Math.max(r[2], v), s};
                }
                return new int[4];
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1373_maximum_sum_bst_in_binary_tree/Solution.java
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
        @SuppressWarnings("java:S1700")
        public static class Solution {
            public int maxSumBST(TreeNode root) {
                IsBST temp = checkBST(root);
                return Math.max(temp.maxSum, 0);
            }

            private static class IsBST {
                // 1. 给 max 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;
                boolean isBst = true;
                int sum = 0;
                // 2. 给 maxSum 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int maxSum = Integer.MIN_VALUE;
            }

            private IsBST checkBST(TreeNode root) {
                // 3. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new IsBST();
                }
                IsBST lp = checkBST(root.left);
                IsBST rp = checkBST(root.right);
                IsBST mp = new IsBST();
                mp.max = Math.max(root.val, Math.max(lp.max, rp.max));
                mp.min = Math.min(root.val, Math.min(lp.min, rp.min));
                mp.sum = lp.sum + rp.sum + root.val;
                boolean check = root.val > lp.max && root.val < rp.min;
                if (lp.isBst && rp.isBst && check) {
                    mp.isBst = true;
                    int tempMax = Math.max(mp.sum, Math.max(lp.sum, rp.sum));
                    mp.maxSum = Math.max(tempMax, Math.max(lp.maxSum, rp.maxSum));
                } else {
                    mp.isBst = false;
                    mp.maxSum = Math.max(lp.maxSum, rp.maxSum);
                }
                return mp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1373, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1373,\"name\":\"maxSumBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]],\"expected\":20},{\"inputs\":[[4,3,null,1,2]],\"expected\":2},{\"inputs\":[[-4,-2,-5]],\"expected\":0}]}";
}
