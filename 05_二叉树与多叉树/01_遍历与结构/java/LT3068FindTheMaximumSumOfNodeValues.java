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
 * LeetCode 3068 · 最大节点价值之和 / Find the Maximum Sum of Node Values · Hard
 * 配套笔记  ../LT_3068_二叉树与多叉树_最大节点价值之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1],3,[[0,1],[0,2]]] → 6
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1430
 * https://leetcode.cn/problems/find-the-maximum-sum-of-node-values/
 * 动态规划、深度优先搜索、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3068.Find%20the%20Maximum%20Sum%20of%20Node%20Values/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
 */
public class LT3068FindTheMaximumSumOfNodeValues {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        return new Method1.Solution().maximumValueSum(nums, k, edges);
    }

    public long maximumValueSumV2(int[] nums, int k, int[][] edges) {
        return new Method2.Solution().maximumValueSum(nums, k, edges);
    }

    public long maximumValueSumV3(int[] nums, int k, int[][] edges) {
        return new Method3.Solution().maximumValueSum(nums, k, edges);
    }

    /**
     * 解法 1 · 动态规划
     * 树上对一条路径的全部边异或 $k$，等价于只改变路径两端。任意操作后被改的结点个数必为偶数。 边集可以忽略，问题化为：选偶数个元素异或 $k$，使总和最大。 用 $f_0,f_1$ 表示已选偶数/奇数个时的最大和，对每个 $x$ 在「保持」与「异或 $k$」之间转移，最后取偶数状态。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3068.Find%20the%20Maximum%20Sum%20of%20Node%20Values/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumValueSum(int[] nums, int k, int[][] edges) {
                long f0 = 0, f1 = -0x3f3f3f3f;
                for (int x : nums) {
                    long tmp = f0;
                    // 样例 1 中，观察本行执行后 f0 的变化（节选）  1 → 3 → 6。
                    f0 = Math.max(f0 + x, f1 + (x ^ k));
                    f1 = Math.max(f1 + x, tmp + (x ^ k));
                }
                return f0;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * 以 dfs(0, -1, nums, k, adj) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * A key insight is that applying XOR with `k` on an edge affects both endpoints. If we apply the operation on the same edge twice, the effects cancel out. This means we can effectively choose any pair of nodes to XOR (not just adjacent ones) by applying operations along the path between them. For each node, we have two choices: keep its original value or XOR it with `k`. However, since each operation affects two nodes simulta…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
     */
    public static class Method2 {
        public static class Solution {
            public long maximumValueSum(int[] nums, int k, int[][] edges) {
                int n = nums.length;
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    adj[edge[1]].add(edge[0]);
                }

                return dfs(0, -1, nums, k, adj)[0];
            }

            private long[] dfs(int node, int parent, int[] nums, int k, List<Integer>[] adj) {
                long[] res = { nums[node], nums[node] ^ k };
                for (int child : adj[node]) {
                    if (child == parent) continue;

                    long[] cur = dfs(child, node, nums, k, adj);
                    long[] tmp = new long[2];
                    tmp[0] = Math.max(res[0] + cur[0], res[1] + cur[1]);
                    tmp[1] = Math.max(res[1] + cur[0], res[0] + cur[1]);
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  [3,4] → [6,5]。
                    res = tmp;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 以 dfs(0, 0, nums, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Since we must XOR an even number of nodes, we can ignore the tree structure entirely and treat this as a selection problem. For each node, we decide whether to XOR it or not, while tracking whether we have selected an odd or even count so far. This naturally leads to a DP formulation where the state is the current index and the parity of nodes XORed.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
     */
    public static class Method3 {
        public static class Solution {
            private long[][] dp;

            public long maximumValueSum(int[] nums, int k, int[][] edges) {
                int n = nums.length;
                dp = new long[n + 1][2];
                for (long[] row : dp) Arrays.fill(row, Long.MIN_VALUE);
                dp[n][0] = 0;
                dp[n][1] = Integer.MIN_VALUE;

                return dfs(0, 0, nums, k);
            }

            private long dfs(int i, int xorCnt, int[] nums, int k) {
                if (dp[i][xorCnt] != Long.MIN_VALUE) {
                    return dp[i][xorCnt];
                }

                // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 3 → -2147483647 → 4。
                long res = nums[i] + dfs(i + 1, xorCnt, nums, k);
                res = Math.max(res, (nums[i] ^ k) + dfs(i + 1, xorCnt ^ 1, nums, k));

                return dp[i][xorCnt] = res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3068, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3068,\"name\":\"maximumValueSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1],3,[[0,1],[0,2]]],\"expected\":6},{\"inputs\":[[2,3],7,[[0,1]]],\"expected\":9},{\"inputs\":[[7,7,7,7,7,7],3,[[0,1],[0,2],[0,3],[0,4],[0,5]]],\"expected\":42}]}";
}
