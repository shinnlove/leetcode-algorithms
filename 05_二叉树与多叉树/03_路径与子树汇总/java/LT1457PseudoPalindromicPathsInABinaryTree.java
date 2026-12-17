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
 * LeetCode 1457 · 二叉树中的伪回文路径 / Pseudo-Palindromic Paths in a Binary Tree · Medium
 * 配套笔记  ../LT_1457_二叉树与多叉树_二叉树中的伪回文路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1,3,1,null,1]] → 2
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1713
 * https://leetcode.cn/problems/pseudo-palindromic-paths-in-a-binary-tree/
 * DFS + 位运算、显式栈 + 位运算、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
 */
public class LT1457PseudoPalindromicPathsInABinaryTree {
    /**
     * 解法 1 · DFS + 位运算
     * 路径可重排成回文，当且仅当奇数次字符至多一个。节点值在 $1$～ $9$， $n≤ 10^5$，用 $10$ 位掩码的异或记录奇偶。 走到叶子时若 $mask$ 至多一位为 $1$（即 $mask\&(mask-1)=0$）则计一条。DFS 下传掩码，左右子树方案相加。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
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
            public int pseudoPalindromicPaths(TreeNode root) {
                return dfs(root, 0);
            }

            private int dfs(TreeNode root, int mask) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 样例 1 中，观察本行执行后 mask 的变化（节选）  4 → 12 → 4 → 14。
                mask ^= 1 << root.val;
                if (root.left == null && root.right == null) {
                    return (mask & (mask - 1)) == 0 ? 1 : 0;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return dfs(root.left, mask) + dfs(root.right, mask);
            }
        }
    }

    /**
     * 解法 2 · 显式栈 + 位运算
     * 一条从根到叶子的路径能重排成回文，当且仅当奇数次出现的数字至多一个。结点值只在 $1$ 到 $9$， $n$ 可以到 $10^5$，用一个 $10$ 位掩码的异或记下每个数字出现次数的奇偶。 走到叶子时检查掩码，再把左右子树的方案数相加，递归就能数完。搜索先进入左孩子，一条左链的长度可以到 $n$，调用栈会在叶子判定之前溢出。掩码只依赖从根到当前结点的路径，左右孩子互不影响。 因此把结点和到达它之前的掩码放进显式栈。弹出后把当前值异或进掩码；叶子上若 $mask \& (mask-1) = 0$ 就计一条，否则先压右孩子再压左孩子，都带上更新后的掩码。 每个结点入栈一次，叶子上的计数之和就是伪回文路径的条数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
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
            public int pseudoPalindromicPaths(TreeNode root) {
                int ans = 0;
                Deque<TreeNode> nodes = new ArrayDeque<>();
                Deque<Integer> masks = new ArrayDeque<>();
                if (root != null) {
                    nodes.push(root);
                    masks.push(0);
                }
                while (!nodes.isEmpty()) {
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(2) → 树节点(3) → 树节点(3) → 树节点(1)。
                    TreeNode node = nodes.pop();
                    int mask = masks.pop() ^ (1 << node.val);
                    if (node.left == null && node.right == null) {
                        if ((mask & (mask - 1)) == 0) {
                            ++ans;
                        }
                    } else {
                        if (node.right != null) {
                            nodes.push(node.right);
                            masks.push(mask);
                        }
                        if (node.left != null) {
                            nodes.push(node.left);
                            masks.push(mask);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * A path can form a palindrome if at most one digit has an odd count (that digit would go in the middle). As we traverse from root to leaf, we track the count of each digit and maintain a running count of how many digits have odd frequency. At each leaf, we check if the odd count is at most `1`.
     * 时间: O(n) 空间: O(h) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
     */
    public static class Method3 {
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
            public int pseudoPalindromicPaths(TreeNode root) {
                Map<Integer, Integer> count = new HashMap<>();
                int[] odd = new int[1];

                return dfs(root, count, odd);
            }

            private int dfs(TreeNode cur, Map<Integer, Integer> count, int[] odd) {
                // 1. 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (cur == null) return 0;

                // 2. 查 count 时，键 cur.val 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                count.put(cur.val, count.getOrDefault(cur.val, 0) + 1);
                int odd_change = (count.get(cur.val) % 2 == 1) ? 1 : -1;
                odd[0] += odd_change;

                int res;
                if (cur.left == null && cur.right == null) {
                    // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 0 → 1。
                    res = (odd[0] <= 1) ? 1 : 0;
                } else {
                    res = dfs(cur.left, count, odd) + dfs(cur.right, count, odd);
                }

                odd[0] -= odd_change;
                count.put(cur.val, count.get(cur.val) - 1);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1457, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1457,\"name\":\"pseudoPalindromicPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1,3,1,null,1]],\"expected\":2},{\"inputs\":[[2,1,1,1,3,null,null,null,null,null,1]],\"expected\":1},{\"inputs\":[[9]],\"expected\":1}]}";
}
