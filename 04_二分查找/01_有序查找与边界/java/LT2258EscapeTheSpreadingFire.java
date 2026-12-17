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
 * LeetCode 2258 · 逃离火灾 / Escape the Spreading Fire · Hard
 * 配套笔记  ../LT_2258_二分查找_逃离火灾.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]] → 3
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1457
 * https://leetcode.cn/problems/escape-the-spreading-fire/
 * 二分查找 + BFS、BFS、二分查找、二分答案
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2258.Escape%20the%20Spreading%20Fire/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2258.%20Escape%20the%20Spreading%20Fire
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/77/d/2258.md
 */
public class LT2258EscapeTheSpreadingFire {
    public int maximumMinutes(int[][] grid) {
        return new Method1.Solution().maximumMinutes(grid);
    }

    public int maximumMinutesV2(int[][] grid) {
        return new Method2.Solution().maximumMinutes(grid);
    }

    public int maximumMinutesV3(int[][] grid) {
        return new Method3.Solution().maximumMinutes(grid);
    }

    /**
     * 解法 1 · 二分查找 + BFS
     * 人先停留 $t$ 分钟再出发，火每分钟向四向蔓延，问最大可行 $t$。网格至多约 $2× 10^4$ 格。若 $t$ 可行，更短的停留也可行，答案单调，适合二分。 对候选 $t$，先让火蔓延 $t$ 分钟；若起点已着火则失败。再让人与火同步 BFS：人只走进尚未着火的空地，每走完一层火再蔓延一次。人先于火到达终点（或与火同时到达终点）则成功。上界取 $mn$，若连上界都成功则返回 $10^9$。
     * 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2258.Escape%20the%20Spreading%20Fire/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] grid;
            private boolean[][] fire;
            private boolean[][] vis;
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private int m;
            private int n;

            public int maximumMinutes(int[][] grid) {
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                fire = new boolean[m][n];
                vis = new boolean[m][n];
                int l = -1, r = m * n;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  16 → 7 → 4 → 3。
                        r = mid - 1;
                    }
                }
                return l == m * n ? 1000000000 : l;
            }

            private boolean check(int t) {
                for (int i = 0; i < m; ++i) {
                    Arrays.fill(fire[i], false);
                    Arrays.fill(vis[i], false);
                }
                Deque<int[]> q1 = new ArrayDeque<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            q1.offer(new int[] {i, j});
                            fire[i][j] = true;
                        }
                    }
                }
                for (; t > 0 && !q1.isEmpty(); --t) {
                    q1 = spread(q1);
                }
                if (fire[0][0]) {
                    return false;
                }
                Deque<int[]> q2 = new ArrayDeque<>();
                q2.offer(new int[] {0, 0});
                vis[0][0] = true;
                for (; !q2.isEmpty(); q1 = spread(q1)) {
                    for (int d = q2.size(); d > 0; --d) {
                        int[] p = q2.poll();
                        if (fire[p[0]][p[1]]) {
                            continue;
                        }
                        for (int k = 0; k < 4; ++k) {
                            int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && !vis[x][y]
                                && grid[x][y] == 0) {
                                if (x == m - 1 && y == n - 1) {
                                    return true;
                                }
                                vis[x][y] = true;
                                q2.offer(new int[] {x, y});
                            }
                        }
                    }
                }
                return false;
            }

            private Deque<int[]> spread(Deque<int[]> q) {
                Deque<int[]> nq = new ArrayDeque<>();
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    for (int k = 0; k < 4; ++k) {
                        int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && grid[x][y] == 0) {
                            fire[x][y] = true;
                            nq.offer(new int[] {x, y});
                        }
                    }
                }
                return nq;
            }
        }
    }

    /**
     * 解法 2 · BFS、二分查找
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2258.%20Escape%20the%20Spreading%20Fire
     */
    public static class Method2 {
        public static class Solution {
          public int maximumMinutes(int[][] grid) {
            final int MAX = grid.length * grid[0].length;
            int[][] fireMinute = new int[grid.length][grid[0].length];
            Arrays.stream(fireMinute).forEach(A -> Arrays.fill(A, -1));
            buildFireGrid(grid, fireMinute);

            int ans = -1;
            int l = 0;
            int r = MAX;

            while (l <= r) {
              final int m = (l + r) / 2;
              if (canStayFor(grid, fireMinute, m)) {
                ans = m;
                // 1. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
              } else {
                // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  16 → 7 → 4 → 3。
                r = m - 1;
              }
            }

            return ans == MAX ? 1_000_000_000 : ans;
          }

          private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

          private void buildFireGrid(int[][] grid, int[][] fireMinute) {
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

            for (int i = 0; i < grid.length; ++i)
              for (int j = 0; j < grid[0].length; ++j)
                if (grid[i][j] == 1) { // the fire
                  q.offer(new Pair<>(i, j));
                  fireMinute[i][j] = 0;
                }

            for (int minuteFromFire = 1; !q.isEmpty(); ++minuteFromFire)
              for (int sz = q.size(); sz > 0; --sz) {
                final int i = q.peek().getKey();
                final int j = q.poll().getValue();
                for (int[] dir : DIRS) {
                  final int x = i + dir[0];
                  final int y = j + dir[1];
                  if (x < 0 || x == grid.length || y < 0 || y == grid[0].length)
                    continue;
                  if (grid[x][y] == 2) // the wall
                    continue;
                  if (fireMinute[x][y] != -1)
                    continue;
                  fireMinute[x][y] = minuteFromFire;
                  q.offer(new Pair<>(x, y));
                }
              }
          }

          boolean canStayFor(int[][] grid, int[][] fireMinute, int minute) {
            Queue<Pair<Integer, Integer>> q =
                new ArrayDeque<>(List.of(new Pair<>(0, 0))); // the start position
            boolean[][] seen = new boolean[grid.length][grid[0].length];
            seen[0][0] = true;

            while (!q.isEmpty()) {
              ++minute;
              for (int sz = q.size(); sz > 0; --sz) {
                final int i = q.peek().getKey();
                final int j = q.poll().getValue();
                for (int[] dir : DIRS) {
                  final int x = i + dir[0];
                  final int y = j + dir[1];
                  if (x < 0 || x == grid.length || y < 0 || y == grid[0].length)
                    continue;
                  if (grid[x][y] == 2) // the wall
                    continue;
                  if (x == grid.length - 1 && y == grid[0].length - 1) {
                    if (fireMinute[x][y] != -1 && fireMinute[x][y] < minute)
                      continue;
                    return true;
                  }
                  if (fireMinute[x][y] != -1 && fireMinute[x][y] <= minute)
                    continue;
                  if (seen[x][y])
                    continue;
                  q.offer(new Pair<>(x, y));
                  seen[x][y] = true;
                }
              }
            }

            return false;
          }
        }
    }

    /**
     * 解法 3 · 二分答案
     * 首先明确题意：人在到达安全屋之前，如果人移动到某个格子，火也移动到这个格子，那么人就被火烧到了。但是，允许人和火同时到达安全屋，这种情况不算人被火烧到。 如果人可以在初始位置停留 $t$ 分钟，那么肯定也可以停留少于 $t$ 分钟；如果人不能在初始位置停留 $t$ 分钟，那么肯定也不能停留超过 $t$ 分钟。 例如示例 1，人可以在初始位置停留 $3$ 分钟，那同样也可以在初始位置停留 $0,1,2$ 分钟；人不能在初始位置停留 $4$ 分钟，那同样也不能在初始位置停留 $5,6,7,…$ 分钟。 这样我们就可以二分猜答案（最长停留时间）了。不了解二分答案的同学，可以先看这篇【图解】一图掌握二分答案！四种写法！附题单！ 二分答案前，先估计一下二分的上界。 如图，火可能要绕很多圈才能到达左上角，人可以在被火烧到的前一分钟出发。 所以粗略估计，就用 $mn$ 当作二分的上界。 假设当前二分的答案为 $t$。
     * 每次可行性搜索 O(mn)，二分等待时间 O(log(mn+1)) 轮，总 O(mn log(mn+1))；火到达时间、队列和访问标记 O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/77/d/2258.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

            public int maximumMinutes(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                // 这里我用开区间二分（其它写法也可以）
                int left = -1, right = m * n + 1;
                while (left + 1 < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (check(grid, mid)) {
                        left = mid;
                    } else {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    }
                }
                return left < m * n ? left : 1_000_000_000;
            }

            // 返回能否在初始位置停留 t 分钟，并安全到达安全屋
            private boolean check(int[][] grid, int t) {
                int m = grid.length, n = grid[0].length;
                boolean[][] onFire = new boolean[m][n];
                List<int[]> f = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        if (grid[i][j] == 1) {
                            onFire[i][j] = true; // 标记着火的位置
                            f.add(new int[]{i, j});
                        }
                    }
                }
                while (t-- > 0 && !f.isEmpty()) { // 如果火无法扩散就提前退出
                    f = spreadFire(grid, onFire, f); // 火扩散
                }
                if (onFire[0][0]) {
                    return false; // 起点着火，寄
                }

                // 人的 BFS
                boolean[][] vis = new boolean[m][n];
                vis[0][0] = true;
                List<int[]> q = List.of(new int[]{0, 0});
                while (!q.isEmpty()) {
                    List<int[]> tmp = q;
                    q = new ArrayList<>();
                    for (int[] p : tmp) {
                        if (onFire[p[0]][p[1]]) { // 人走到这个位置后，火也扩散到了这个位置
                            continue;
                        }
                        for (int[] d : DIRS) { // 枚举上下左右四个方向
                            int x = p[0] + d[0], y = p[1] + d[1];
                            if (0 <= x && x < m && 0 <= y && y < n && !onFire[x][y] && !vis[x][y] && grid[x][y] == 0) {
                                if (x == m - 1 && y == n - 1) {
                                    return true; // 我们安全了…暂时。
                                }
                                vis[x][y] = true; // 避免反复访问同一个位置
                                q.add(new int[]{x, y});
                            }
                        }
                    }
                    f = spreadFire(grid, onFire, f); // 火扩散
                }
                return false; // 人被火烧到，或者没有可以到达安全屋的路
            }

            // 火的 BFS
            private List<int[]> spreadFire(int[][] grid, boolean[][] fire, List<int[]> f) {
                int m = grid.length, n = grid[0].length;
                List<int[]> tmp = f;
                f = new ArrayList<>();
                for (int[] p : tmp) {
                    for (int[] d : DIRS) { // 枚举上下左右四个方向
                        int x = p[0] + d[0], y = p[1] + d[1];
                        if (0 <= x && x < m && 0 <= y && y < n && !fire[x][y] && grid[x][y] == 0) {
                            fire[x][y] = true; // 标记着火的位置
                            f.add(new int[]{x, y});
                        }
                    }
                }
                return f;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2258, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2258,\"name\":\"maximumMinutes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]],\"expected\":3},{\"inputs\":[[[0,0,0,0],[0,1,2,0],[0,2,0,0]]],\"expected\":-1},{\"inputs\":[[[0,0,0],[2,2,0],[1,2,0]]],\"expected\":1000000000}]}";
}
