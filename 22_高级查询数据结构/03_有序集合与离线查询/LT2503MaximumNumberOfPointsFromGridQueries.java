package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 2503 · 矩阵查询可获得的最大分数 / Maximum Number of Points From Grid Queries · Hard
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1213
 * https://leetcode.cn/problems/maximum-number-of-points-from-grid-queries/
 * 离线查询 + BFS + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
 */
public class LT2503MaximumNumberOfPointsFromGridQueries {
    public int[] maxPoints(int[][] grid, int[] queries) {
        return new Method1.Solution().maxPoints(grid, queries);
    }

    /**
     * 解法 1 · 离线查询 + BFS + 优先队列（小根堆）
     * 每个查询要求从左上角出发，只能进入值严格小于查询值的格子，统计可达格数。若对每个查询单独做搜索， $k$ 与网格规模同阶时会重复访问大量格子。 查询相互独立且对阈值单调：阈值更大时可达集合只会扩张。将查询离线排序后，用小根堆维护当前边界上最小的格子，阈值升高时弹出所有小于该阈值的格子并扩展四邻。每个格子入堆一次，答案按原下标写回。
     * 时间复杂度 O(k log k + mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数，而 k 为查询的个数。我们需要对 queries 数组进行排序，时间复杂度为 O(k log k)。矩阵中的每个单元格最多只会被访问一次，每一次入队和出队的时间复杂度为 O(log(mn))。因此，总时间复杂度为 O(k log k + mn log(mn))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxPoints(int[][] grid, int[] queries) {
                int k = queries.length;
                int[][] qs = new int[k][2];
                for (int i = 0; i < k; ++i) {
                    qs[i] = new int[] {queries[i], i};
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(qs, (a, b) -> a[0] - b[0]);
                int[] ans = new int[k];
                int m = grid.length, n = grid[0].length;
                boolean[][] vis = new boolean[m][n];
                vis[0][0] = true;
                PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                q.offer(new int[] {grid[0][0], 0, 0});
                int[] dirs = new int[] {-1, 0, 1, 0, -1};
                int cnt = 0;
                for (var e : qs) {
                    int v = e[0];
                    k = e[1];
                    while (!q.isEmpty() && q.peek()[0] < v) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        var p = q.poll();
                        ++cnt;
                        for (int h = 0; h < 4; ++h) {
                            int x = p[1] + dirs[h], y = p[2] + dirs[h + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                                vis[x][y] = true;
                                q.offer(new int[] {grid[x][y], x, y});
                            }
                        }
                    }
                    ans[k] = cnt;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 堆、排序
     * 代码使用前缀或后缀表、双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2503.%20Maximum%20Number%20of%20Points%20From%20Grid%20Queries
     */
    public static class Method2 {
        public static class Solution {
          public int[] maxPoints(int[][] grid, int[] queries) {
            record T(int i, int j, int val) {}
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = grid.length;
            final int n = grid[0].length;
            int[] ans = new int[queries.length];
            Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::val));
            boolean[][] seen = new boolean[m][n];

            minHeap.offer(new T(0, 0, grid[0][0]));
            seen[0][0] = true;
            int accumulate = 0;

            for (IndexedQuery indexedQuery : getIndexedQueries(queries)) {
              final int queryIndex = indexedQuery.queryIndex;
              final int query = indexedQuery.query;
              while (!minHeap.isEmpty()) {
                final int i = minHeap.peek().i;
                final int j = minHeap.peek().j;
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                final int val = minHeap.poll().val;
                if (val >= query) {
                  // The smallest neighbor is still larger than `query`, so no need to
                  // keep exploring. Re-push (i, j, grid[i][j]) back to the `minHeap`.
                  minHeap.offer(new T(i, j, val));
                  break;
                }
                ++accumulate;
                for (int[] dir : DIRS) {
                  final int x = i + dir[0];
                  final int y = j + dir[1];
                  if (x < 0 || x == m || y < 0 || y == n)
                    continue;
                  if (seen[x][y])
                    continue;
                  minHeap.offer(new T(x, y, grid[x][y]));
                  seen[x][y] = true;
                }
              }
              ans[queryIndex] = accumulate;
            }

            return ans;
          }

          private record IndexedQuery(int queryIndex, int query) {}

          private IndexedQuery[] getIndexedQueries(int[] queries) {
            IndexedQuery[] indexedQueries = new IndexedQuery[queries.length];
            for (int i = 0; i < queries.length; ++i)
              indexedQueries[i] = new IndexedQuery(i, queries[i]);
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(indexedQueries, Comparator.comparingInt(IndexedQuery::query));
            return indexedQueries;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2503, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2503,\"name\":\"maxPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[2,5,7],[3,5,1]],[5,6,2]],\"expected\":[5,8,1]},{\"inputs\":[[[5,2,1],[1,1,2]],[3]],\"expected\":[0]}]}";
}
