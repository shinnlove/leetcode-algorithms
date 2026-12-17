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
 * LeetCode 1612 · 检查两棵二叉表达式树是否等价 / Check If Two Expression Trees are Equivalent · Medium
 * 配套笔记  ../LT_1612_二叉树与多叉树_检查两棵二叉表达式树是否等价.md
 * 手算样例 1（参数列表 → 参考结果）  [["+","a","b"],["+","b","a"]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1794
 * https://leetcode.cn/problems/check-if-two-expression-trees-are-equivalent/
 * 递归、递归（系数向量）、morris traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-two-expression-trees-are-equivalent.cpp
 */
public class LT1612CheckIfTwoExpressionTreesAreEquivalent {
    /**
     * 解法 1 · 递归
     * 树中只有加法与字母叶结点，加法满足交换律与结合律，表达式等价当且仅当两侧字母的出现次数相同。结点可达约 $5000$，一次遍历即可统计。 对第一棵树把字母计数加一，对第二棵减一，最后所有计数为零则等价。 DFS 忽略 `+` 结点，只在叶子上更新计数器 $cnt$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉表达式树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * class Node {
         *     char val;
         *     Node left;
         *     Node right;
         *     Node() {this.val = ' ';}
         *     Node(char val) { this.val = val; }
         *     Node(char val, Node left, Node right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            private int[] cnt = new int[26];

            public boolean checkEquivalence(Node root1, Node root2) {
                dfs(root1, 1);
                dfs(root2, -1);
                for (int x : cnt) {
                    if (x != 0) {
                        return false;
                    }
                }
                return true;
            }

            private void dfs(Node root, int v) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (root.val != '+') {
                    cnt[root.val - 'a'] += v;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, v);
                dfs(root.right, v);
            }
        }
    }

    /**
     * 解法 2 · 递归（系数向量）
     * 方法一只处理加法。进阶若出现减法，字母不再是无符号计数，而应视为整数系数。 对每棵树递归得到长度为 $26$ 的系数向量：叶子置 $1$，`+` 相加，`-` 将右子树取反后相加，两向量相等则等价。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉表达式树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
     */
    public static class Method2 {
        /**
         * Definition for a binary tree node.
         * class Node {
         *     char val;
         *     Node left;
         *     Node right;
         *     Node() {this.val = ' ';}
         *     Node(char val) { this.val = val; }
         *     Node(char val, Node left, Node right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            public boolean checkEquivalence(Node root1, Node root2) {
                int[] cnt1 = dfs(root1);
                int[] cnt2 = dfs(root2);
                for (int i = 0; i < 26; ++i) {
                    if (cnt1[i] != cnt2[i]) {
                        return false;
                    }
                }
                return true;
            }

            private int[] dfs(Node root) {
                int[] cnt = new int[26];
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return cnt;
                }
                if (root.val == '+' || root.val == '-') {
                    // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    int[] l = dfs(root.left);
                    int[] r = dfs(root.right);
                    int k = root.val == '+' ? 1 : -1;
                    for (int i = 0; i < 26; ++i) {
                        cnt[i] += l[i] + r[i] * k;
                    }
                } else {
                    cnt[root.val - 'a']++;
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 3 · morris traversal
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1612.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean checkEquivalence(Node root1, Node root2) {
            Map<Character, Integer> map1 = new HashMap<>();
            inorder(root1, map1);
            Map<Character, Integer> map2 = new HashMap<>();
            inorder(root2, map2);
            return map1.equals(map2);
        }

        private Map<Character, Integer> inorder(Node root, Map<Character, Integer> map) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return map;
            }
            inorder(root.left, map);
            if (root.left == null && root.right == null && root.val != '+') {
                // 2. 查 map 时，键 (char)root.val 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put((char)root.val, map.getOrDefault((char)root.val, 0) + 1);
            }
            inorder(root.right, map);
            return map;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1612, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1612,\"name\":\"checkEquivalence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"+\",\"a\",\"b\"],[\"+\",\"b\",\"a\"]],\"expected\":true},{\"inputs\":[[\"+\",\"a\",\"a\"],[\"+\",\"b\",\"a\"]],\"expected\":false}]}";
}
