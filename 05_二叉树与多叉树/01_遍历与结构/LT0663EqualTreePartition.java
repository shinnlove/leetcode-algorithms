package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 663 · 均匀树划分 / Equal Tree Partition · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1708
 * https://leetcode.cn/problems/equal-tree-partition/
 * 题解实现、DFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0663.Equal%20Tree%20Partition/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/663.%20Equal%20Tree%20Partition
 */
public class LT0663EqualTreePartition {
    /**
     * 解法 1 · 收集子树和并查找总和的一半
     * 删一条边使两棵子树节点和相等。枚举每条边再分别求和是平方级。 一次后序得到整树和 $s$；若 $s$ 为奇数则不可能。记下除根以外的所有子树和，存在 $s/2$ 即说明可在该子树处切开。
     * 保存各子树和并检查总和一半。时间与辅助空间 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0663.Equal%20Tree%20Partition/README.md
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
            private List<Integer> seen;

            public boolean checkEqualTree(TreeNode root) {
                seen = new ArrayList<>();
                int s = sum(root);
                if (s % 2 != 0) {
                    return false;
                }
                seen.remove(seen.size() - 1);
                return seen.contains(s / 2);
            }

            private int sum(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int l = sum(root.left);
                int r = sum(root.right);
                int s = l + r + root.val;
                seen.add(s);
                return s;
            }
        }
    }

    /**
     * 解法 2 · DFS、哈希集合
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/663.%20Equal%20Tree%20Partition
     */
    public static class Method2 {
        public static class Solution {
          public boolean checkEqualTree(TreeNode root) {
            if (root == null)
              return false;

            Set<Integer> seen = new HashSet<>();
            final int sum = root.val + dfs(root.left, seen) + dfs(root.right, seen);
            return sum % 2 == 0 && seen.contains(sum / 2);
          }

          private int dfs(TreeNode root, Set<Integer> seen) {
            if (root == null)
              return 0;

            final int sum = root.val + dfs(root.left, seen) + dfs(root.right, seen);
            seen.add(sum);
            return sum;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 代码使用散列表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_663.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * The idea is that we use a map to store the sum of each node, then in the end,
         * we check if any node has a sum that is exactly half of total sum.
         */
        public boolean checkEqualTree(TreeNode root) {
            Map<TreeNode, Integer> map = new HashMap<>();
            int totalSum = sumForEachNode(root, map);
            if (totalSum % 2 != 0 || map.size() < 2) {
                return false;
            }
            for (TreeNode key : map.keySet()) {
                if (map.get(key) == totalSum / 2) {
                    return true;
                }
            }
            return false;
        }

        private int sumForEachNode(TreeNode root, Map<TreeNode, Integer> map) {
            if (root == null) {
                return 0;
            }
            if (root.left == null && root.right == null) {
                map.put(root, root.val);
                return root.val;
            }
            int leftVal = 0;
            if (root.left != null) {
                leftVal = sumForEachNode(root.left, map);
            }
            int rightVal = 0;
            if (root.right != null) {
                rightVal = sumForEachNode(root.right, map);
            }
            int val = root.val + leftVal + rightVal;
            map.put(root, val);
            return val;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(663, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":663,\"name\":\"checkEqualTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,10,10,null,null,2,3]],\"expected\":true},{\"inputs\":[[1,2,10,null,null,2,20]],\"expected\":false}]}";
}
