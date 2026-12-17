package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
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
 * LeetCode 637 · 二叉树的层平均值 / Average of Levels in Binary Tree · Easy
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #271
 * https://leetcode.cn/problems/average-of-levels-in-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
 */
public class LT0637AverageOfLevelsInBinaryTree {
    /**
     * 解法 1 · BFS
     * 按层求平均值，自然按层遍历。节点数可达 $10^4$，一次 BFS 即可。 队列每次取出整层，累加后除以层大小，并把孩子入队。 我们可以使用广度优先搜索的方法，遍历每一层的节点，计算每一层的平均值。 具体地，我们定义一个队列 $q$，初始时将根节点加入队列。每次将队列中的所有节点取出，计算这些节点的平均值，加入答案数组中，并将这些节点的子节点加入队列。重复这一过程，直到队列为空。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Double> averageOfLevels(TreeNode root) {
                List<Double> ans = new ArrayList<>();
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    int n = q.size();
                    long s = 0;
                    for (int i = 0; i < n; ++i) {
                        root = q.pollFirst();
                        s += root.val;
                        if (root.left != null) {
                            q.offer(root.left);
                        }
                        if (root.right != null) {
                            q.offer(root.right);
                        }
                    }
                    ans.add(s * 1.0 / n);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * BFS 需要队列。DFS 按深度累加 $(\text{和}, \text{个数})$，最后再相除，不显式分层，结果相同。 我们也可以使用深度优先搜索的方法，来计算每一层的平均值。 具体地，我们定义一个数组 $s$，其中 $s[i]$ 是一个二元组，表示第 $i$ 层的节点值之和以及节点个数。我们对树进行深度优先搜索，对于每一个节点，我们将节点的值加到对应的 $s[i]$ 中，并将节点个数加一。最后，对于每一个 $s[i]$，我们计算平均值，加入答案数组中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Long> s = new ArrayList<>();
            private List<Integer> cnt = new ArrayList<>();

            public List<Double> averageOfLevels(TreeNode root) {
                dfs(root, 0);
                List<Double> ans = new ArrayList<>();
                for (int i = 0; i < s.size(); ++i) {
                    ans.add(s.get(i) * 1.0 / cnt.get(i));
                }
                return ans;
            }

            private void dfs(TreeNode root, int i) {
                if (root == null) {
                    return;
                }
                if (s.size() == i) {
                    s.add((long) root.val);
                    cnt.add(1);
                } else {
                    s.set(i, s.get(i) + root.val);
                    cnt.set(i, cnt.get(i) + 1);
                }
                dfs(root.left, i + 1);
                dfs(root.right, i + 1);
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0637_average_of_levels_in_binary_tree/Solution.java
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
            public List<Double> averageOfLevels(TreeNode root) {
                Map<Integer, Double[]> map = new HashMap<>();
                helper(root, map, 0);
                List<Double> result = new ArrayList<>();
                for (Double[] pair : map.values()) {
                    double avg = pair[1] / pair[0];
                    result.add(avg);
                }
                return result;
            }

            private void helper(TreeNode root, Map<Integer, Double[]> map, int level) {
                if (root == null) {
                    return;
                }
                Double[] pair = map.containsKey(level) ? map.get(level) : new Double[] {0.0, 0.0};
                pair[0] += 1;
                pair[1] += root.val;
                map.put(level, pair);
                helper(root.left, map, level + 1);
                helper(root.right, map, level + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(637, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":637,\"name\":\"averageOfLevels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[3.0,14.5,11.0]},{\"inputs\":[[3,9,20,15,7]],\"expected\":[3.0,14.5,11.0]}]}";
}
