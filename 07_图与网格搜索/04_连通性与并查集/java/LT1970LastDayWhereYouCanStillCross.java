package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1970 · 你能穿过矩阵的最后一天 / Last Day Where You Can Still Cross · Hard
 * 配套笔记  ../LT_1970_图与网格搜索_你能穿过矩阵的最后一天.md
 * 手算样例 1（参数列表 → 参考结果）  [2,2,[[1,1],[2,1],[1,2],[2,2]]] → 2
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #771
 * https://leetcode.cn/problems/last-day-where-you-can-still-cross/
 * 二分查找 + BFS、并查集、BFS、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
 */
public class LT1970LastDayWhereYouCanStillCross {
    public int latestDayToCross(int row, int col, int[][] cells) {
        return new Method1.Solution().latestDayToCross(row, col, cells);
    }

    public int latestDayToCrossV2(int row, int col, int[][] cells) {
        return new Method2.Solution().latestDayToCross(row, col, cells);
    }

    public int latestDayToCrossV3(int row, int col, int[][] cells) {
        return new Method3.Solution().latestDayToCross(row, col, cells);
    }

    /**
     * 解法 1 · 二分查找 + BFS
     * 陆地逐日变成水域，能从首行走到末行的天数具有单调性：第 $k$ 天可行则更早也可行。 $mn$ 达 $2× 10^4$，可对天数二分再用 BFS 判定。 对中点 $k$ 把前 $k$ 格填成水，从第一行所有陆地出发四向扩展，能抵达最后一行则增大 $k$。 二分次数为对数，每次 BFS 线性于格子数。 我们注意到，如果我们能在第 $k$ 天从最上面一行走到最下面一行，那么对于任意 $0 \lt k' \lt k$，我们也能在第 $k'$ 天从最上面一行走到最下面一行。这存在着单调性，因此，我们可以使用二分查找，找到最大的 $k$，使得我们能在第 $k$ 天从最上面一行走到最下面一行。 我们定义二分查找的左边界 $l = 1$，右边界 $r = |cells|$，其中 $|cells|$ 表示数组 $cells$ 的长度。
     * 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] cells;
            private int m;
            private int n;

            public int latestDayToCross(int row, int col, int[][] cells) {
                // 陆地逐日变成水域，能从首行走到末行的天数具有单调性：第 k 天可行则更早也可行。 mn 达 2\times 10^4，可对天数二分再用 BFS 判定。 对中点 k 把前 k 格填成水，从第一行所有陆地出发四向扩展，能抵达最后一行则增大 k。 二分次数为对数，每次 BFS 线性于格子数。
                int l = 1, r = cells.length;
                this.cells = cells;
                this.m = row;
                this.n = col;
                while (l < r) {
                    // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 2。
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private boolean check(int k) {
                int[][] g = new int[m][n];
                for (int i = 0; i < k; i++) {
                    g[cells[i][0] - 1][cells[i][1] - 1] = 1;
                }
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                Deque<int[]> q = new ArrayDeque<>();
                for (int j = 0; j < n; j++) {
                    if (g[0][j] == 0) {
                        q.offer(new int[] {0, j});
                        g[0][j] = 1;
                    }
                }
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int x = p[0], y = p[1];
                    if (x == m - 1) {
                        return true;
                    }
                    for (int i = 0; i < 4; i++) {
                        int nx = x + dirs[i], ny = y + dirs[i + 1];
                        if (nx >= 0 && nx < m && ny >= 0 && ny < n && g[nx][ny] == 0) {
                            q.offer(new int[] {nx, ny});
                            g[nx][ny] = 1;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 二分每次重建网格并搜索，常数偏大。倒序把水域变回陆地，用并查集把相邻陆地连通，并增设顶、底两个虚拟结点。 某天恢复后若顶底连通，则前一天仍可穿过，即为最晚日期。只需一次线性扫描。 我们可以先将所有的陆地格子初始化为 $1$，然后倒序遍历数组 $cells$，将每个格子对应的陆地格子变成 $0$，并将其与上下左右的陆地格子合并。我们还需要维护两个虚拟节点 $s$ 和 $t$，分别表示最上面一行和最下面一行的虚拟节点。如果 $s$ 和 $t$ 在并查集中连通，那么说明我们可以在第 $i$ 天从最上面一行走到最下面一行。
     * 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数，而 α 表示 Ackermann 函数的反函数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // 二分每次重建网格并搜索，常数偏大。倒序把水域变回陆地，用并查集把相邻陆地连通，并增设顶、底两个虚拟结点。 某天恢复后若顶底连通，则前一天仍可穿过，即为最晚日期。只需一次线性扫描。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int latestDayToCross(int row, int col, int[][] cells) {
                int mn = cells.length;
                UnionFind uf = new UnionFind(mn + 2);
                int s = mn, t = mn + 1;
                int[][] g = new int[row][col];
                for (int[] e : g) {
                    Arrays.fill(e, 1);
                }
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                for (int i = mn - 1;; --i) {
                    int x = cells[i][0] - 1, y = cells[i][1] - 1;
                    g[x][y] = 0;
                    for (int j = 0; j < 4; ++j) {
                        // 3. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 1 → 2 → 1。
                        int nx = x + dirs[j], ny = y + dirs[j + 1];
                        if (nx >= 0 && nx < row && ny >= 0 && ny < col && g[nx][ny] == 0) {
                            uf.union(x * col + y, nx * col + ny);
                        }
                    }
                    if (x == 0) {
                        uf.union(s, x * col + y);
                    }
                    if (x == row - 1) {
                        uf.union(t, x * col + y);
                    }
                    if (uf.find(s) == uf.find(t)) {
                        return i;
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · BFS、二分查找
     * 时间 O(row · col · log (row · col))，空间 O(row · col)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
     */
    public static class Method3 {
        public static class Solution {
          public int latestDayToCross(int row, int col, int[][] cells) {
            int ans = 0;
            int l = 1;
            // r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = cells.length - 1;

            while (l <= r) {
              final int m = (l + r) / 2;
              if (canWalk(m, row, col, cells)) {
                ans = m;
                l = m + 1;
              } else {
                r = m - 1;
              }
            }

            return ans;
          }

          private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

          private boolean canWalk(int day, int row, int col, int[][] cells) {
            int[][] matrix = new int[row][col];
            for (int i = 0; i < day; ++i) {
              final int x = cells[i][0] - 1;
              final int y = cells[i][1] - 1;
              matrix[x][y] = 1;
            }

            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

            for (int j = 0; j < col; ++j)
              if (matrix[0][j] == 0) {
                q.offer(new Pair<>(0, j));
                matrix[0][j] = 1;
              }

            while (!q.isEmpty()) {
              final int i = q.peek().getKey();
              final int j = q.poll().getValue();
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == row || y < 0 || y == col)
                  continue;
                if (matrix[x][y] == 1)
                  continue;
                if (x == row - 1)
                  return true;
                q.offer(new Pair<>(x, y));
                matrix[x][y] = 1;
              }
            }

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1970, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1970,\"name\":\"latestDayToCross\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,2,[[1,1],[2,1],[1,2],[2,2]]],\"expected\":2},{\"inputs\":[2,2,[[1,1],[1,2],[2,1],[2,2]]],\"expected\":1},{\"inputs\":[3,3,[[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]],\"expected\":3}]}";
}
