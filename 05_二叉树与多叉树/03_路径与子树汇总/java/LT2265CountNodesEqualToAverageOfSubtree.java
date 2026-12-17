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
 * LeetCode 2265 · 统计值等于子树平均值的节点数 / Count Nodes Equal to Average of Subtree · Medium
 * 配套笔记  ../LT_2265_二叉树与多叉树_统计值等于子树平均值的节点数.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,8,5,0,1,null,6]] → 5
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #790
 * https://leetcode.cn/problems/count-nodes-equal-to-average-of-subtree/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2265.Count%20Nodes%20Equal%20to%20Average%20of%20Subtree/README.md
 */
public class LT2265CountNodesEqualToAverageOfSubtree {
    /**
     * 解法 1 · DFS
     * 统计子树平均值（向下取整）等于自身值的节点。 $n ≤ 10^3$，对每个节点再扫一遍子树会重复。一次后序遍历即可带回子树和与节点数。 $dfs$ 返回 $(s, n)$，当前节点的平均为 $⌊ s/n ⌋$，与 $root.val$ 比较后累加答案。空树返回 $(0,0)$。 我们设计一个函数 $dfs$，它的作用是计算以当前节点为根的子树的和以及节点个数。 函数 $dfs$ 的执行过程如下： - 如果当前节点为空，返回 $(0, 0)$。 - 否则，我们递归计算左右子树的和以及节点个数，分别记为 $(ls, \ln)$ 和 $(rs, rn)$。那么，以当前节点为根的子树的和 $s$ 和节点个数 $n$ 分别为 $ls + rs + root.val$ 和 $\ln + rn + 1$。如果 $s / n = root.val$，则说明当前节点满足题目要求，我们将答案 $ans$ 自增 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2265.Count%20Nodes%20Equal%20to%20Average%20of%20Subtree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;

            public int averageOfSubtree(TreeNode root) {
                // 统计子树平均值（向下取整）等于自身值的节点。 n \le 10^3，对每个节点再扫一遍子树会重复。一次后序遍历即可带回子树和与节点数。 dfs 返回 (s, n)，当前节点的平均为 \lfloor s/n \rfloor，与 root.val 比较后累加答案。空树返回 (0,0)。
                dfs(root);
                return ans;
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[2];
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int[] l = dfs(root.left);
                int[] r = dfs(root.right);
                // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  0 → 1 → 9 → 6。
                int s = l[0] + r[0] + root.val;
                int n = l[1] + r[1] + 1;
                if (s / n == root.val) {
                    ++ans;
                }
                return new int[] {s, n};
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2265.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * When it comes to process all subtrees first, and then process the root, it's a good candidate to use post-order traversal recursion.
         * Credit: https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/editorial/
         */

        int count;

        public int averageOfSubtree(TreeNode root) {
            postOrder(root);
            return count;
        }

        private int[] postOrder(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return new int[2];
            }
            int[] left = postOrder(root.left);
            int[] right = postOrder(root.right);
            // 2. 样例 1 中，观察本行执行后 nodeSum 的变化（节选）  0 → 1 → 9 → 6。
            int nodeSum = left[0] + right[0] + root.val;
            int nodeCount = left[1] + right[1] + 1;
            if (root.val == nodeSum / nodeCount) {
                count++;
            }
            return new int[] {nodeSum, nodeCount};
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2265, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2265,\"name\":\"averageOfSubtree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,8,5,0,1,null,6]],\"expected\":5},{\"inputs\":[[1]],\"expected\":1}]}";
}
