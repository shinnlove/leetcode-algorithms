// LeetCode 3651 · 带传送的最小路径成本 / Minimum Cost Path with Teleportations · Hard
// 配套笔记  ../LT_3651_动态规划_带传送的最小路径成本.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3,3],[2,5,4],[4,3,5]],2] → 7
// 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
// 11_动态规划 / 05_网格与路径 · 全局 #1049
// https://leetcode.cn/problems/minimum-cost-path-with-teleportations/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 除向右、向下付格子代价外，还可从值较大的格子传送到值较小的格子，至多 $k$ 次。状态须带剩余传送次数。 $f[t][i][j]$ 为使用 $t$ 次传送到达 $(i,j)$ 的最小代价。 $t=0$ 时只做网格转移。传送要求起点值不小于终点，按值从大到小扫描，把上一层到达同值或更大值格子的最小代价赋给本层。 赋值后再做一次右下转移，使传送后仍可继续走路。答案取各 $t$ 下终点代价的最小者。 我们定义 $f[t][i][j]$ 表示使用了 $t$ 次传送到达单元格 $(i, j)$ 的最小成本，初始时 $f[0][0][0] = 0$，其余状态均为无穷大。 接下来，我们需要初始化 $f[0][i][j]$，在没有使用传送的情况下，我们只能通过向右或向下移动到达单元格 $(i, j)$。
// 时间复杂度 O(mn(k + log mn))，空间复杂度 O(kmn)。其中 m 和 n 分别是网格的行数和列数，而 k 是允许的最大传送次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
namespace method1 {
class Solution {
public:
    int minCost(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        int inf = INT_MAX / 2;

        vector<vector<vector<int>>> f(k + 1, vector<vector<int>>(m, vector<int>(n, inf)));

        f[0][0][0] = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i > 0) {
                    // 1. 写入 f[0][i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[0][i][j] = min(f[0][i][j], f[0][i - 1][j] + grid[i][j]);
                }
                if (j > 0) {
                    f[0][i][j] = min(f[0][i][j], f[0][i][j - 1] + grid[i][j]);
                }
            }
        }

        unordered_map<int, vector<pair<int, int>>> g;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int x = grid[i][j];
                g[x].push_back({i, j});
            }
        }

        vector<int> keys;
        keys.reserve(g.size());
        for (auto& e : g) {
            keys.push_back(e.first);
        }
        sort(keys.begin(), keys.end(), greater<int>());

        for (int t = 1; t <= k; t++) {
            // 2. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int mn = inf;
            for (int key : keys) {
                auto& pos = g[key];
                for (auto& p : pos) {
                    // 3. mn 是滚动维护的历史最小值。新候选 f[t - 1][p.first][p.second] 不能改进时保留原值。
                    mn = min(mn, f[t - 1][p.first][p.second]);
                }
                for (auto& p : pos) {
                    f[t][p.first][p.second] = mn;
                }
            }
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (i > 0) {
                        f[t][i][j] = min(f[t][i][j], f[t][i - 1][j] + grid[i][j]);
                    }
                    if (j > 0) {
                        f[t][i][j] = min(f[t][i][j], f[t][i][j - 1] + grid[i][j]);
                    }
                }
            }
        }

        int ans = inf;
        for (int t = 0; t <= k; t++) {
            ans = min(ans, f[t][m - 1][n - 1]);
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划, 前缀和
// 推演 dp[r][c] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(k * (m * n + r))，空间 O(m * n + r)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-path-with-teleportations.cpp
namespace method2 {
// Time:  O(k * (m * n + r))
// Space: O(m * n + r)

// dp, prefix sum
class Solution {
public:
    int minCost(vector<vector<int>>& grid, int k) {
        static const int INF = numeric_limits<int>::max();

        const int m = size(grid), n = size(grid[0]);
        int mx = 0;
        for (const auto& row: grid) {
            const auto& v = ranges::max(row);
            if (v > mx) {
                mx = v;
            }
        }
        vector<vector<int>> dp(m, vector<int>(n, INF));
        dp[m - 1][n - 1]= 0;
        vector<int> prefix(mx + 1, INF);
        for (int i = 0; i <= k; ++i) {
            for (int r = m - 1; r >= 0; --r) {
                for (int c = n - 1; c >= 0; --c) {
                    if (r + 1 < m) {
                        if (dp[r + 1][c] + grid[r + 1][c] < dp[r][c]) {
                            dp[r][c] = dp[r + 1][c] + grid[r + 1][c];
                        }
                    }
                    if (c + 1 < n) {
                        if (dp[r][c + 1] + grid[r][c + 1] < dp[r][c]) {
                            dp[r][c] = dp[r][c + 1] + grid[r][c + 1];
                        }
                    }
                    if (prefix[grid[r][c]] < dp[r][c]) {
                        dp[r][c] = prefix[grid[r][c]];
                    }
                }
            }
            for (int r = 0; r < m; ++r) {
                for (int c = 0; c < n; ++c) {
                    if (dp[r][c] < prefix[grid[r][c]]) {
                        prefix[grid[r][c]] = dp[r][c];
                    }
                }
            }
            for (int i = 0; i + 1 <= mx; ++i) {
                if (prefix[i] < prefix[i + 1]) {
                    prefix[i + 1] = prefix[i];
                }
            }
        }
        // 需要交出的状态是 dp[0][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[0][0];
    }
};
}

using Solution = method1::Solution;
