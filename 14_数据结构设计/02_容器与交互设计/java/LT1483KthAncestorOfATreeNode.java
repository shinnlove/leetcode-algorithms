package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1483 · 树节点的第 K 个祖先 / Kth Ancestor of a Tree Node · Hard
 * 配套笔记  ../LT_1483_数据结构设计_树节点的第_K_个祖先.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1171
 * https://leetcode.cn/problems/kth-ancestor-of-a-tree-node/
 * 动态规划 + 倍增、动态规划、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1483.Kth%20Ancestor%20of%20a%20Tree%20Node/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1483.%20Kth%20Ancestor%20of%20a%20Tree%20Node
 */
public class LT1483KthAncestorOfATreeNode {
    /**
     * 解法 1 · 动态规划 + 倍增
     * $n$ 与查询次数均为 $5× 10^4$，沿父指针走 $k$ 步单次可达 $O(n)$。预处理 $p[i][j]$ 为 $i$ 向上 $2^j$ 步的祖先， $p[i][j]=p[p[i][j-1]][j-1]$。 查询时按 $k$ 的二进制位跳跃，每位 $O(1)$，共 $O(log n)$。
     * 题目要我们寻找节点 node 的第 k 个祖先节点，如果暴力求解，需要从 node 开始向上遍历 k 次，时间复杂度为 O(k)，显然会超时。 时间复杂度方面，初始化为 O(n log n)，查询为 O(log n)。空间复杂度 O(n log n)。其中 n 为树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1483.Kth%20Ancestor%20of%20a%20Tree%20Node/README.md
     */
    public static class Method1 {
        public static class TreeAncestor {
            private int[][] p;

            public TreeAncestor(int n, int[] parent) {
                p = new int[n][18];
                for (var e : p) {
                    Arrays.fill(e, -1);
                }
                for (int i = 0; i < n; ++i) {
                    p[i][0] = parent[i];
                }
                for (int j = 1; j < 18; ++j) {
                    for (int i = 0; i < n; ++i) {
                        if (p[i][j - 1] == -1) {
                            continue;
                        }
                        p[i][j] = p[p[i][j - 1]][j - 1];
                    }
                }
            }

            public int getKthAncestor(int node, int k) {
                for (int i = 17; i >= 0; --i) {
                    if (((k >> i) & 1) == 1) {
                        // 样例 1 中，观察本行执行后 node 的变化（节选）  1 → 0 → 0 → -1。
                        node = p[node][i];
                        if (node == -1) {
                            break;
                        }
                    }
                }
                return node;
            }
        }

        /**
         * Your TreeAncestor object will be instantiated and called as such:
         * TreeAncestor obj = new TreeAncestor(n, parent);
         * int param_1 = obj.getKthAncestor(node,k);
         */
    }

    /**
     * 解法 2 · 动态规划、位运算
     * 时间 O(nlog n)，空间 O(nlog n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1483.%20Kth%20Ancestor%20of%20a%20Tree%20Node
     */
    public static class Method2 {
        public static class TreeAncestor {
          public TreeAncestor(int n, int[] parent) {
            this.maxLevel = 32 - Integer.numberOfLeadingZeros(n);
            this.dp = new int[n][maxLevel];

            // Node i's 2^0 ancestor is its direct parent.
            for (int i = 0; i < n; ++i)
              dp[i][0] = parent[i];

            for (int j = 1; j < maxLevel; ++j)
              for (int i = 0; i < n; ++i)
                if (dp[i][j - 1] == -1) // There's no such ancestor.
                  dp[i][j] = -1;
                else // A(i, 2^j) = A(A(i, 2^{j - 1}), 2^{j - 1})
                  dp[i][j] = dp[dp[i][j - 1]][j - 1];
          }

          public int getKthAncestor(int node, int k) {
            for (int j = 0; j < maxLevel && node != -1; ++j)
              if ((k >> j & 1) == 1)
                node = dp[node][j];
            return node;
          }

          private final int maxLevel;
          private int[][] dp; // dp[i][j] := node i's 2^j-th ancestor
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1483, new Class<?>[]{Method1.TreeAncestor.class, Method2.TreeAncestor.class}, CASES);
    }

    private static final String CASES = "{\"id\":1483,\"name\":\"TreeAncestor\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"TreeAncestor\",\"getKthAncestor\",\"getKthAncestor\",\"getKthAncestor\"],[[7,[-1,0,0,1,1,2,2]],[3,1],[5,2],[6,3]]],\"expected\":[null,1,0,-1]}]}";
}
