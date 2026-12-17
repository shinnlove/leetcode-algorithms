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
 * LeetCode 339 · 嵌套列表加权和 / Nested List Weight Sum · Medium
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #519
 * https://leetcode.cn/problems/nested-list-weight-sum/
 * 广度优先搜索
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
 */
public class LT0339NestedListWeightSum {
    /**
     * 解法 1 · 广度优先搜索
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
     */
    public static class Method1 {
        public static class Solution {
          public int depthSum(List<NestedInteger> nestedList) {
            dfs(nestedList, 1);
            return ans;
          }

          private int ans = 0;

          private void dfs(final List<NestedInteger> nestedList, int depth) {
            for (final NestedInteger ni : nestedList)
              if (ni.isInteger())
                ans += ni.getInteger() * depth;
              else
                dfs(ni.getList(), depth + 1);
          }
        }
    }


    /**
     * 解法 2 · 深度优先搜索
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int depthSum(List<NestedInteger> nestedList) {
            int ans = 0;
            int depth = 0;
            Queue<NestedInteger> q = new ArrayDeque<>();

            addIntegers(q, nestedList);

            while (!q.isEmpty()) {
              ++depth;
              for (int sz = q.size(); sz > 0; --sz) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                final NestedInteger ni = q.poll();
                if (ni.isInteger())
                  ans += ni.getInteger() * depth;
                else
                  addIntegers(q, ni.getList());
              }
            }

            return ans;
          }

          private void addIntegers(Queue<NestedInteger> q, List<NestedInteger> nestedList) {
            for (final NestedInteger ni : nestedList)
              q.offer(ni);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(339, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":339,\"name\":\"depthSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],2,[1,1]]],\"expected\":10},{\"inputs\":[[1,[4,[6]]]],\"expected\":27},{\"inputs\":[[0]],\"expected\":0}]}";
}
