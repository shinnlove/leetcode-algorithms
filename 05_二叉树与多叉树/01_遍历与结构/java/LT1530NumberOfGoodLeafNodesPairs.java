package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.LinkedList;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.HashSet;
import java.util.List;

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
 * LeetCode 1530 · 好叶子节点对的数量 / Number of Good Leaf Nodes Pairs · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1169
 * https://leetcode.cn/problems/number-of-good-leaf-nodes-pairs/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
 */
public class LT1530NumberOfGoodLeafNodesPairs {
    /**
     * 解法 1 · 递归
     * 统计叶到叶距离不超过 $distance$ 的对数。若对每对叶子求 LCA，叶子数平方再乘树高，在最坏链状树上偏大。一对好叶子要么同在一侧子树，要么分属左右子树。 答案拆成左子树内部、右子树内部、以及跨越根的三部分。跨越部分只需左右两侧「到当前根距离为 $d$」的叶子计数，对距离之和不超过限制的桶做乘积。 $distance≤ 10$，桶很小，递归统计即可。
     * 时间复杂度 O(nd^2h)，空间复杂度 O(h)。其中 n 是二叉树的节点数，而 h 和 d 分别是二叉树的高度和距离限制。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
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
            public int countPairs(TreeNode root, int distance) {
                if (root == null) {
                    return 0;
                }
                int ans = countPairs(root.left, distance) + countPairs(root.right, distance);
                int[] cnt1 = new int[distance];
                int[] cnt2 = new int[distance];
                dfs(root.left, cnt1, 1);
                dfs(root.right, cnt2, 1);
                for (int i = 0; i < distance; ++i) {
                    for (int j = 0; j < distance; ++j) {
                        if (i + j <= distance) {
                            ans += cnt1[i] * cnt2[j];
                        }
                    }
                }
                return ans;
            }

            void dfs(TreeNode root, int[] cnt, int i) {
                if (root == null || i >= cnt.length) {
                    return;
                }
                if (root.left == null && root.right == null) {
                    ++cnt[i];
                    return;
                }
                dfs(root.left, cnt, i + 1);
                dfs(root.right, cnt, i + 1);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return r` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1530_number_of_good_leaf_nodes_pairs/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int countPairs(TreeNode root, int distance) {
                if (distance < 2) {
                    return 0;
                }
                return pairsAndLeaves(root, distance)[0];
            }

            private int[] pairsAndLeaves(TreeNode node, int distance) {
                int[] r = new int[distance];
                if (node == null) {
                    return r;
                }
                if (node.left == null && node.right == null) {
                    r[1] = 1;
                    return r;
                }
                int[] rl = pairsAndLeaves(node.left, distance);
                int[] rr = pairsAndLeaves(node.right, distance);
                for (int i = 2; i < distance; i++) {
                    r[i] = rl[i - 1] + rr[i - 1];
                }
                int pairs = rl[0] + rr[0];
                for (int dist = 2; dist <= distance; dist++) {
                    for (int leftToNodeDist = 1; leftToNodeDist < dist; leftToNodeDist++) {
                        pairs += rl[leftToNodeDist] * rr[dist - leftToNodeDist];
                    }
                }
                r[0] = pairs;
                return r;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、哈希集合、队列
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1530.java
     */
    public static class Method3 {
        public static class Solution {
        public int countPairs(TreeNode root, int distance) {
            Map<TreeNode, TreeNode> childToParentMap = new HashMap<>();
            List<TreeNode> leafNodes = new ArrayList();
            postOrderToFindAllLeavesAndBuildChildParentMap(root, childToParentMap, leafNodes);
            int pairs = 0;
            for (TreeNode leaf : leafNodes) {
                pairs += bfsToPossibleLeaves(leaf, distance, childToParentMap);
            }
            return pairs / 2;
        }

        private int bfsToPossibleLeaves(
                TreeNode leaf, int distance, Map<TreeNode, TreeNode> childToParentMap) {
            Queue<TreeNode> q = new LinkedList<>();
            q.offer(leaf);
            Set<TreeNode> visited = new HashSet<>();
            visited.add(leaf);
            int count = 0;
            while (!q.isEmpty() && distance >= 0) {
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    TreeNode curr = q.poll();
                    if (leaf != curr && curr.left == null && curr.right == null) {
                        count++;
                    }
                    if (curr.left != null && visited.add(curr.left)) {
                        q.offer(curr.left);
                    }
                    if (curr.right != null && visited.add(curr.right)) {
                        q.offer(curr.right);
                    }
                    if (childToParentMap.containsKey(curr)
                            && visited.add(childToParentMap.get(curr))) {
                        q.offer(childToParentMap.get(curr));
                    }
                }
                distance--;
            }
            return count;
        }

        private void postOrderToFindAllLeavesAndBuildChildParentMap(
                TreeNode node, Map<TreeNode, TreeNode> childToParentMap, List<TreeNode> leafNodes) {
            if (node == null) {
                return;
            }
            if (node.left != null) {
                childToParentMap.put(node.left, node);
            }
            if (node.right != null) {
                childToParentMap.put(node.right, node);
            }
            postOrderToFindAllLeavesAndBuildChildParentMap(node.left, childToParentMap, leafNodes);
            postOrderToFindAllLeavesAndBuildChildParentMap(node.right, childToParentMap, leafNodes);
            if (node.left == null && node.right == null) {
                leafNodes.add(node);
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1530, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1530,\"name\":\"countPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,null,4],3],\"expected\":1},{\"inputs\":[[1,2,3,4,5,6,7],3],\"expected\":2},{\"inputs\":[[7,1,4,6,null,5,3,null,null,null,null,null,2],3],\"expected\":1},{\"inputs\":[[100],1],\"expected\":0},{\"inputs\":[[1,1,1],2],\"expected\":1}]}";
}
