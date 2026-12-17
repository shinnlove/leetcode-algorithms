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
 * LeetCode 2673 · 使二叉树所有路径值相等的最小代价 / Make Costs of Paths Equal in a Binary Tree · Medium
 * 配套笔记  ../LT_2673_二叉树与多叉树_使二叉树所有路径值相等的最小代价.md
 * 手算样例 1（参数列表 → 参考结果）  [7,[1,5,2,2,3,3,1]] → 6
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1929
 * https://leetcode.cn/problems/make-costs-of-paths-equal-in-a-binary-tree/
 * 贪心、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2673.Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2673.%20Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree
 */
public class LT2673MakeCostsOfPathsEqualInABinaryTree {
    public int minIncrements(int n, int[] cost) {
        return new Method1.Solution().minIncrements(n, cost);
    }

    public int minIncrementsV2(int n, int[] cost) {
        return new Method2.Solution().minIncrements(n, cost);
    }

    /**
     * 解法 1 · 贪心
     * 只能增加节点值，使根到所有叶的路径和相等。自顶向下无法知道子树还差多少；路径和相等当且仅当每个内部节点的两棵子树叶路径和相等。 自底向上：左右孩子代价之差必须补在较小一侧，次数即绝对值；再把较大一侧累加到父节点，作为该子树统一叶路径和。完全二叉树可用下标遍历。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2673.Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minIncrements(int n, int[] cost) {
                int ans = 0;
                for (int i = n >> 1; i > 0; --i) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  6 → 4 → 2。
                    int l = i << 1, r = i << 1 | 1;
                    ans += Math.abs(cost[l - 1] - cost[r - 1]);
                    cost[i - 1] += Math.max(cost[l - 1], cost[r - 1]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 状态递推
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2673.%20Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public int minIncrements(int n, int[] cost) {
            int ans = 0;

            for (int i = n / 2 - 1; i >= 0; --i) {
              final int l = i * 2 + 1;
              final int r = i * 2 + 2;
              // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 6。
              ans += Math.abs(cost[l] - cost[r]);
              // Record the information in the parent from the children. So, there's need to actually
              // update the values in the children.
              cost[i] += Math.max(cost[l], cost[r]);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 中序
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2673.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution, although verbose and could be further optimized.
         * Practice makes perfect!
         */
        public static class TreeNodeWithCost {
            int val;
            int cost;
            int costSumFromRootToThisNode;
            int maxCostFromThisNodeToAllPossibleLeafNodes;
            TreeNodeWithCost left;
            TreeNodeWithCost right;

            public TreeNodeWithCost(int val, int cost) {
                this.val = val;
                this.cost = cost;
                this.costSumFromRootToThisNode = cost;
            }
        }

        int maxCostFromRootToLeaf = 0;
        int minIncs = 0;

        public int minIncrements(int n, int[] cost) {
            TreeNodeWithCost root = new TreeNodeWithCost(1, cost[0]);
            preOrderBuildTree(root, n, cost, 1);
            inOrderFindMaxCostPath(root);
            // in order to do the minimum increments, we want to increment as many times as possible
            // on the nodes as close to the root as possible
            // but to how many?
            // then we need to know the maximum cost of all paths from each node to all of its
            // possible leaf nodes
            // the difference is the number of increments we can do on this node
            postOrderFindMaxCostForEachNode(root);
            preOrderToIncrementCost(root);
            return minIncs;
        }

        private void preOrderToIncrementCost(TreeNodeWithCost root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return;
            }
            int incsNeeded = maxCostFromRootToLeaf - root.maxCostFromThisNodeToAllPossibleLeafNodes;
            minIncs += incsNeeded;
            if (incsNeeded > 0) {
                root.costSumFromRootToThisNode += incsNeeded;
                preOrderToUpdateCostSums(root, incsNeeded);
            }
            preOrderToIncrementCost(root.left);
            preOrderToIncrementCost(root.right);
        }

        private void preOrderToUpdateCostSums(TreeNodeWithCost root, int incsNeeded) {
            if (root == null) {
                return;
            }
            root.costSumFromRootToThisNode += incsNeeded;
            root.maxCostFromThisNodeToAllPossibleLeafNodes += incsNeeded;
            preOrderToUpdateCostSums(root.left, incsNeeded);
            preOrderToUpdateCostSums(root.right, incsNeeded);
        }

        private int postOrderFindMaxCostForEachNode(TreeNodeWithCost node) {
            // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (node == null) {
                return 0;
            }
            // 3. 样例 1 中，观察本行执行后 leftMaxCost 的变化（节选）  0 → 8 → 0 → 9。
            int leftMaxCost = postOrderFindMaxCostForEachNode(node.left);
            int rightMaxCost = postOrderFindMaxCostForEachNode(node.right);
            if (leftMaxCost == 0 && rightMaxCost == 0) {
                // this means this node is a leaf node
                node.maxCostFromThisNodeToAllPossibleLeafNodes = node.costSumFromRootToThisNode;
            } else {
                // if it's not leaf node, then we take the bigger one from left and right
                node.maxCostFromThisNodeToAllPossibleLeafNodes =
                        Math.max(leftMaxCost, rightMaxCost);
            }
            return node.maxCostFromThisNodeToAllPossibleLeafNodes;
        }

        private void inOrderFindMaxCostPath(TreeNodeWithCost root) {
            if (root == null) {
                return;
            }
            inOrderFindMaxCostPath(root.left);
            if (root.left == null && root.right == null) {
                maxCostFromRootToLeaf =
                        Math.max(maxCostFromRootToLeaf, root.costSumFromRootToThisNode);
            }
            inOrderFindMaxCostPath(root.right);
        }

        private int preOrderBuildTree(TreeNodeWithCost root, int n, int[] cost, int base) {
            if (root == null || base * 2 >= n) {
                return 0;
            }

            root.left = new TreeNodeWithCost(base * 2, cost[base * 2 - 1]);
            root.left.costSumFromRootToThisNode = root.left.cost + root.costSumFromRootToThisNode;
            root.right = new TreeNodeWithCost(base * 2 + 1, cost[base * 2]);
            root.right.costSumFromRootToThisNode = root.right.cost + root.costSumFromRootToThisNode;

            preOrderBuildTree(root.left, n, cost, base * 2);
            preOrderBuildTree(root.right, n, cost, base * 2 + 1);
            return root.costSumFromRootToThisNode;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2673, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2673,\"name\":\"minIncrements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[1,5,2,2,3,3,1]],\"expected\":6},{\"inputs\":[3,[5,3,3]],\"expected\":0}]}";
}
