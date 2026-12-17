package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 364 · 嵌套列表加权和 II / Nested List Weight Sum II · Medium
 * 配套笔记  ../LT_0364_图与网格搜索_嵌套列表加权和_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],2,[1,1]]] → 8
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1240
 * https://leetcode.cn/problems/nested-list-weight-sum-ii/
 * DFS、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0364.Nested%20List%20Weight%20Sum%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/364.%20Nested%20List%20Weight%20Sum%20II
 */
public class LT0364NestedListWeightSumIi {
    /**
     * 解法 1 · DFS
     * 与 339 相反，权重为 $maxDepth-depth+1$。先求最大深度再二次遍历亦可。一次 DFS 同时累加所有整数之和 $s$ 与带深度加权和 $ws$。 目标为 $\sum a_i(maxDepth-d_i+1)=(maxDepth+1)s-ws$。DFS 更新 $maxDepth$，遇整数则累加 $s$ 与 $ws$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为整数的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0364.Nested%20List%20Weight%20Sum%20II/README.md
     */
    public static class Method1 {
        /**
         * // This is the interface that allows for creating nested lists.
         * // You should not implement it, or speculate about its implementation
         * public interface NestedInteger {
         *     // Constructor initializes an empty nested list.
         *     public NestedInteger();
         *
         *     // Constructor initializes a single integer.
         *     public NestedInteger(int value);
         *
         *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
         *     public boolean isInteger();
         *
         *     // @return the single integer that this NestedInteger holds, if it holds a single integer
         *     // Return null if this NestedInteger holds a nested list
         *     public Integer getInteger();
         *
         *     // Set this NestedInteger to hold a single integer.
         *     public void setInteger(int value);
         *
         *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
         *     public void add(NestedInteger ni);
         *
         *     // @return the nested list that this NestedInteger holds, if it holds a nested list
         *     // Return empty list if this NestedInteger holds a single integer
         *     public List<NestedInteger> getList();
         * }
         */
        public static class Solution {
            private int maxDepth;
            private int ws;
            private int s;

            public int depthSumInverse(List<NestedInteger> nestedList) {
                for (NestedInteger x : nestedList) {
                    dfs(x, 1);
                }
                return (maxDepth + 1) * s - ws;
            }

            private void dfs(NestedInteger x, int d) {
                // 1. maxDepth 是滚动维护的历史最大值。新候选 d 不能改进时保留原值。
                maxDepth = Math.max(maxDepth, d);
                if (x.isInteger()) {
                    ws += x.getInteger() * d;
                    // 2. 本轮对 s 的贡献是 x.getInteger()。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x.getInteger();
                } else {
                    for (NestedInteger y : x.getList()) {
                        dfs(y, d + 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/364.%20Nested%20List%20Weight%20Sum%20II
     */
    public static class Method2 {
        public static class Solution {
          public int depthSumInverse(List<NestedInteger> nestedList) {
            int ans = 0;
            int prevSum = 0;
            Queue<NestedInteger> q = new ArrayDeque<>(nestedList);

            while (!q.isEmpty()) {
              // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
              for (int sz = q.size(); sz > 0; --sz) {
                final NestedInteger ni = q.poll();
                if (ni.isInteger())
                  prevSum += ni.getInteger();
                else
                  q.addAll(ni.getList());
              }
              // 2. 本轮对 ans 的贡献是 prevSum。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += prevSum;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(364, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":364,\"name\":\"depthSumInverse\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],2,[1,1]]],\"expected\":8},{\"inputs\":[[1,[4,[6]]]],\"expected\":17}]}";
}
