// LeetCode 778 · 水位上升的泳池中游泳 / Swim in Rising Water · Hard
// 配套笔记  ../LT_0778_图与网格搜索_水位上升的泳池中游泳.md
// 给定水位后判断起终点连通。
// 手算样例 1（参数列表 → 参考结果）  [[[0,2],[1,3]]] → 3
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #466
// https://leetcode.cn/problems/swim-in-rising-water/
// 并查集、深度优先搜索、二分查找 + DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0778.Swim%20in%20Rising%20Water/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 水位随时间上涨，时刻 $t$ 只能走高度 $≤ t$ 的格子，求从左上到右下的最早时刻。高度是 $0..n^2-1$ 的排列，可按高度从低到高加入格子。 加入高度为 $t$ 的格并与已加入的四邻连通后，若起点与终点连通，则 $t$ 就是答案。并查集维护连通。 先把高度映射到坐标，再按 $t$ 递增合并。时间 $O(n^2 \alpha)$。 我们可以将每个位置 $(i, j)$ 映射为一个编号 $id = i × n + j$，并使用并查集维护连通分量。 我们首先用一个一维数组 $hi$ 记录每个高度对应的位置编号，即 $hi[h]$ 表示高度为 $h$ 的位置编号。 然后我们从高度 $0$ 开始遍历到高度 $n^2 - 1$，对于每个高度 $t$，我们将位置 $hi[t]$ 与其四个相邻且高度不超过 $t$ 的位置进行合并。如果合并后，位置 $0$ 和位置 $n^2 - 1$ 连通了，那么我们就找到了最小的时间 $t$，返回 $t$ 即可。
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 是矩阵的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0778.Swim%20in%20Rising%20Water/README.md
namespace method1 {
class Solution {
public:
    int swimInWater(vector<vector<int>>& grid) {
        int n = grid.size();
        int m = n * n;
        vector<int> p(m);
        iota(p.begin(), p.end(), 0);

        auto find = [&](this auto&& find, int x) -> int {
            if (p[x] != x) {
                // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };

        vector<int> hi(m);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                hi[grid[i][j]] = i * n + j;
            }
        }

        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        array<int, 5> dirs{-1, 0, 1, 0, -1};

        for (int t = 0; t < m; ++t) {
            int id = hi[t];
            int x = id / n, y = id % n;
            for (int k = 0; k < 4; ++k) {
                int nx = x + dirs[k], ny = y + dirs[k + 1];
                if (nx >= 0 && nx < n && ny >= 0 && ny < n && grid[nx][ny] <= t) {
                    int a = find(x * n + y);
                    int b = find(nx * n + ny);
                    p[a] = b;
                }
            }
            if (find(0) == find(m - 1)) {
                return t;
            }
        }
        return 0;
    }
};
}

// 解法 2 · 深度优先搜索
// 以 dfs(grid, visit, 0, 0, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Here we turn the problem into a yes/no question: > “If the water level is `t`, can I reach the bottom-right?” At water level `t`, you are only allowed to step on cells with `grid[r][c] <= t`. So we try a DFS that only walks through “allowed” cells. Then we increase `t` gradually from the smallest possible height to the largest, and return the first `t` where reaching the end becomes possible.
// 时间: O(n ^ 4) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
namespace method2 {
class Solution {
public:
    int swimInWater(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<vector<bool>> visit(n, vector<bool>(n, false));
        int minH = grid[0][0], maxH = grid[0][0];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                // maxH 是滚动维护的历史最大值。新候选 grid[row][col] 不能改进时保留原值。
                maxH = max(maxH, grid[row][col]);
                minH = min(minH, grid[row][col]);
            }
        }

        for (int t = minH; t < maxH; t++) {
            if (dfs(grid, visit, 0, 0, t)) {
                return t;
            }
            for (int r = 0; r < n; r++) {
                fill(visit[r].begin(), visit[r].end(), false);
            }
        }
        return maxH;
    }

private:
    bool dfs(vector<vector<int>>& grid, vector<vector<bool>>& visit,
                                        int r, int c, int t) {
        if (r < 0 || c < 0 || r >= grid.size() ||
            c >= grid.size() || visit[r][c] || grid[r][c] > t) {
            return false;
        }
        if (r == grid.size() - 1 && c == grid.size() - 1) {
            return true;
        }
        visit[r][c] = true;
        return dfs(grid, visit, r + 1, c, t) ||
               dfs(grid, visit, r - 1, c, t) ||
               dfs(grid, visit, r, c + 1, t) ||
               dfs(grid, visit, r, c - 1, t);
    }
};
}

// 解法 3 · 二分查找 + DFS
// 以 dfs(grid, visit, 0, 0, m) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Instead of trying every water level `t` one by one, we binary search the answer. Key idea: - If you can reach the bottom-right at water level `t`, then you can also reach it at any higher level (`t+1, t+2, ...`). - If you cannot reach at `t`, you also cannot reach at any lower level. So the condition “reachable at `t`” is monotonic → perfect for binary search. To test a fixed `t`, run a DFS from `(0,0)` and only move throug…
// 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
namespace method3 {
class Solution {
public:
    int swimInWater(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<vector<bool>> visit(n, vector<bool>(n, false));
        int minH = grid[0][0], maxH = grid[0][0];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                // maxH 是滚动维护的历史最大值。新候选 grid[row][col] 不能改进时保留原值。
                maxH = max(maxH, grid[row][col]);
                minH = min(minH, grid[row][col]);
            }
        }

        int l = minH, r = maxH;
        while (l < r) {
            int m = (l + r) >> 1;
            if (dfs(grid, visit, 0, 0, m)) {
                r = m;
            } else {
                l = m + 1;
            }
            for (int row = 0; row < n; row++) {
                fill(visit[row].begin(), visit[row].end(), false);
            }
        }
        return r;
    }

private:
    bool dfs(vector<vector<int>>& grid, vector<vector<bool>>& visit,
                                        int r, int c, int t) {
        if (r < 0 || c < 0 || r >= grid.size() ||
            c >= grid.size() || visit[r][c] || grid[r][c] > t) {
            return false;
        }
        if (r == grid.size() - 1 && c == grid.size() - 1) {
            return true;
        }
        visit[r][c] = true;
        return dfs(grid, visit, r + 1, c, t) ||
               dfs(grid, visit, r - 1, c, t) ||
               dfs(grid, visit, r, c + 1, t) ||
               dfs(grid, visit, r, c - 1, t);
    }
};
}

using Solution = method1::Solution;
