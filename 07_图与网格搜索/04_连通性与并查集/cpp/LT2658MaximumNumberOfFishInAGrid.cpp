// LeetCode 2658 · 网格图中鱼的最大数目 / Maximum Number of Fish in a Grid · Medium
// 配套笔记  ../LT_2658_图与网格搜索_网格图中鱼的最大数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,2,1,0],[4,0,0,3],[1,0,0,4],[0,3,2,0]]] → 7
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1125
// https://leetcode.cn/problems/maximum-number-of-fish-in-a-grid/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 一次出发只能在四连通水域内走遍并累加鱼数。网格至多 $10 × 10$，枚举起点并对每个连通块 DFS/BFS 即可，陆地隔开不同块。 访问过的水域置 $0$ 以免重复，块内和的最大值即答案；没有水域则为 $0$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格图的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
namespace method1 {
class Solution {
public:
    int findMaxFish(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int ans = 0;
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            int cnt = grid[i][j];
            grid[i][j] = 0;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            int dirs[5] = {-1, 0, 1, 0, -1};
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y]) {
                    cnt += dfs(x, y);
                }
            }
            return cnt;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j]) {
                    // 2. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                    ans = max(ans, dfs(i, j));
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索
// 时间 O(m * n)，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-fish-in-a-grid.cpp
namespace method2 {
// Time:  O(m * n)
// Space: O(m + n)

// bfs
class Solution {
public:
    int findMaxFish(vector<vector<int>>& grid) {
        static const vector<pair<int, int>> DIRECTIONS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        const auto& bfs = [&](int i, int j) {
            int result = grid[i][j];
            grid[i][j] = 0;
            vector<pair<int ,int>> q = {{i, j}};
            while (!empty(q)) {
                vector<pair<int, int>> new_q;
                for (const auto& [i, j] : q) {
                    for (const auto& [di, dj] : DIRECTIONS) {
                        const int ni = i + di, nj = j + dj;
                        if (!(0 <= ni && ni < size(grid) &&
                              0 <= nj && nj < size(grid[0]) &&
                              grid[ni][nj])) {
                            continue;
                        }
                        result += grid[ni][nj];
                        grid[ni][nj] = 0;
                        new_q.emplace_back(ni, nj);
                    }
                }
                q = move(new_q);
            }
            return result;
        };

        int result = 0;
        for (int i = 0; i < size(grid); ++i) {
            for (int j = 0; j < size(grid[0]); ++j) {
                if (grid[i][j]) {
                    // result 是滚动维护的历史最大值。新候选 bfs(i, j) 不能改进时保留原值。
                    result = max(result, bfs(i, j));
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
