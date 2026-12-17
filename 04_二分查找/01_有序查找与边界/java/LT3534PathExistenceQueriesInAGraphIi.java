package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 3534 · 针对图的路径存在性查询 II / Path Existence Queries in a Graph II · Hard
 * 配套笔记  ../LT_3534_二分查找_针对图的路径存在性查询_II.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[1,8,3,4,2],3,[[0,3],[2,4]]] → [1,1]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1111
 * https://leetcode.cn/problems/path-existence-queries-in-a-graph-ii/
 * 排序 + 二分倍增
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3534.Path%20Existence%20Queries%20in%20a%20Graph%20II/README.md
 */
public class LT3534PathExistenceQueriesInAGraphIi {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        return new Method1.Solution().pathExistenceQueries(n, nums, maxDiff, queries);
    }

    /**
     * 解法 1 · 排序 + 二分倍增
     * 上一题只问是否连通；此处还要最短路长度，且询问次数大。按值排序后，从较小值出发每步可跳到差值不超过 $maxDiff$ 的最远点，该贪心给出最短路。 双指针求出每点的一步最远跳，再倍增 $f[i][k]$。查询时先对齐较小值，用倍增累加跳跃次数，无法越过终点则返回 $-1$。
     * 时间复杂度 O(n log n + (n + q) log n)，空间复杂度 O(n log n)。其中 n 为节点数， q 为查询次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3534.Path%20Existence%20Queries%20in%20a%20Graph%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
                int[][] pairs = new int[n][2];
                for (int i = 0; i < n; i++) {
                    pairs[i][0] = nums[i];
                    pairs[i][1] = i;
                }
                Arrays.sort(pairs, (a, b) -> a[0] - b[0]);

                int m = 20;
                int[][] f = new int[n][m];
                int r = n - 1;
                for (int l = n - 1; l >= 0; l--) {
                    while (pairs[r][0] - pairs[l][0] > maxDiff) {
                        r--;
                    }
                    int i = pairs[l][1], j = pairs[r][1];
                    f[i][0] = j;
                    for (int k = 1; k < m; k++) {
                        f[i][k] = f[f[i][k - 1]][k - 1];
                    }
                }

                int[] ans = new int[queries.length];
                for (int t = 0; t < queries.length; t++) {
                    int i = queries[t][0], j = queries[t][1];
                    if (nums[i] > nums[j]) {
                        int tmp = i;
                        i = j;
                        j = tmp;
                    }
                    if (i == j) {
                        ans[t] = 0;
                        continue;
                    }
                    if (nums[i] == nums[j]) {
                        ans[t] = 1;
                        continue;
                    }
                    int d = 0;
                    for (int k = m - 1; k >= 0; k--) {
                        if (nums[f[i][k]] < nums[j]) {
                            d |= 1 << k;
                            i = f[i][k];
                        }
                    }
                    if (nums[f[i][0]] < nums[j]) {
                        ans[t] = -1;
                    } else {
                        ans[t] = d + 1;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序、位运算
     * 时间 O(qlog n)，空间 O(nlog n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3534.%20Path%20Existence%20Queries%20in%20a%20Graph%20II
     */
    public static class Method2 {
        public static class Solution {
          public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
            int[] ans = new int[queries.length];
            int[] indexMap = new int[n];
            int[] sortedNums = new int[n];
            Pair<Integer, Integer>[] sortedNumAndIndexes = new Pair[n];

            for (int i = 0; i < n; ++i)
              sortedNumAndIndexes[i] = new Pair<>(nums[i], i);

            // 先使 sortedNumAndIndexes 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(sortedNumAndIndexes, Comparator.comparingInt(Pair::getKey));

            for (int i = 0; i < n; ++i) {
              final int num = sortedNumAndIndexes[i].getKey();
              final int sortedIndex = sortedNumAndIndexes[i].getValue();
              sortedNums[i] = num;
              indexMap[sortedIndex] = i;
            }

            final int maxLevel = Integer.SIZE - Integer.numberOfLeadingZeros(n) + 1;
            // jump[i][j] := the index of the j-th ancestor of i
            int[][] jump = new int[n][maxLevel];

            int right = 0;
            for (int i = 0; i < n; ++i) {
              while (right + 1 < n && sortedNums[right + 1] - sortedNums[i] <= maxDiff)
                ++right;
              jump[i][0] = right;
            }

            for (int level = 1; level < maxLevel; ++level)
              for (int i = 0; i < n; ++i) {
                final int prevJump = jump[i][level - 1];
                jump[i][level] = jump[prevJump][level - 1];
              }

            for (int i = 0; i < queries.length; ++i) {
              final int u = queries[i][0];
              final int v = queries[i][1];
              final int uIndex = indexMap[u];
              final int vIndex = indexMap[v];
              final int start = Math.min(uIndex, vIndex);
              final int end = Math.max(uIndex, vIndex);
              final int res = minJumps(jump, start, end, maxLevel - 1);
              ans[i] = res == Integer.MAX_VALUE ? -1 : res;
            }

            return ans;
          }

          // Returns the minimum number of jumps from `start` to `end` using binary
          // lifting.
          private int minJumps(int[][] jump, int start, int end, int level) {
            if (start == end)
              return 0;
            if (jump[start][0] >= end)
              return 1;
            if (jump[start][level] < end)
              return Integer.MAX_VALUE;
            int j = level;
            for (; j >= 0; --j)
              if (jump[start][j] < end)
                break;
            return (1 << j) + minJumps(jump, jump[start][j], end, j);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3534, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3534,\"name\":\"pathExistenceQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[1,8,3,4,2],3,[[0,3],[2,4]]],\"expected\":[1,1]},{\"inputs\":[5,[5,3,1,9,10],2,[[0,1],[0,2],[2,3],[4,3]]],\"expected\":[1,2,-1,1]},{\"inputs\":[3,[3,6,1],1,[[0,0],[0,1],[1,2]]],\"expected\":[0,-1,-1]}]}";
}
