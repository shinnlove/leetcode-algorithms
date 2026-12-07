// LeetCode 2267 · 检查是否有合法括号字符串路径 /  Check if There Is a Valid Parentheses String Path · Hard
// 11_动态规划 / 05_网格与路径 · 全局 #1602
// https://leetcode.cn/problems/check-if-there-is-a-valid-parentheses-string-path/
// DFS + 剪枝、记忆化、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 剪枝
// 只向右或向下走，路径括号序列必须合法。 $m,n ≤ 100$，路径长度固定为 $m+n-1$。长度为奇数、起点是右括号或终点是左括号时必不合法。其余情况若搜索全部路径则指数过多，但合法前缀的平衡 $k$ 有上界：后面剩下的格子数必须还能把 $k$ 降到 $0$。 记忆化 $dfs(i,j,k)$：先按当前格更新 $k$，若 $k<0$ 或 $k$ 大于剩余步数则剪枝；终点要求 $k=0$。状态数 $O(mn(m+n))$。
// 时间复杂度 O(mn(m + n))，空间复杂度 O(mn(m + n))。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
namespace method1 {
class Solution {
public:
    bool hasValidPath(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        if ((m + n - 1) % 2 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false;
        }
        bool vis[m][n][m + n];
        memset(vis, false, sizeof(vis));
        int dirs[3] = {1, 0, 1};
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> bool {
            if (vis[i][j][k]) {
                return false;
            }
            vis[i][j][k] = true;
            k += grid[i][j] == '(' ? 1 : -1;
            if (k < 0 || k > m - i + n - j) {
                return false;
            }
            if (i == m - 1 && j == n - 1) {
                return k == 0;
            }
            for (int d = 0; d < 2; ++d) {
                int x = i + dirs[d], y = j + dirs[d + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && dfs(x, y, k)) {
                    return true;
                }
            }
            return false;
        };
        return dfs(0, 0, 0);
    }
};
}

// 解法 2 · 记忆化、动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return mem[i][j][k] = hasValidPath(grid, i + 1, j, k, mem) |` 给出了这一版最终取值的位置。
// 时间 O(mn(m + n))，空间 O(mn(m + n))
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
namespace method2 {
class Solution {
 public:
  bool hasValidPath(vector<vector<char>>& grid) {
    const int m = grid.size();
    const int n = grid[0].size();
    vector<vector<vector<int>>> mem(
        m, vector<vector<int>>(n, vector<int>(m + n, -1)));
    return hasValidPath(grid, 0, 0, 0, mem);
  }

 private:
  // Returns true if there's a path from grid[i][j] to grid[m - 1][n - 1], where
  // the number of '(' - the number of ')' == k.
  bool hasValidPath(const vector<vector<char>>& grid, int i, int j, int k,
                    vector<vector<vector<int>>>& mem) {
    if (i == grid.size() || j == grid[0].size())
      return false;
    k += grid[i][j] == '(' ? 1 : -1;
    if (k < 0)
      return false;
    if (i == grid.size() - 1 && j == grid[0].size() - 1)
      return k == 0;
    if (mem[i][j][k] != -1)
      return mem[i][j][k];
    return mem[i][j][k] = hasValidPath(grid, i + 1, j, k, mem) |
                          hasValidPath(grid, i, j + 1, k, mem);
  }
};
}

// 解法 3 · 动态规划 with bitsets
// 完整实现位于本题的 C++ 文件。返回处 `return dp.back().first == 0` 给出了这一版最终取值的位置。
// 时间 O((m * n) * (m + n) / 32)，空间 O(n * (m + n) / 32)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-there-is-a-valid-parentheses-string-path.cpp
namespace method3 {
// Time:  O((m * n) * (m + n) / 32)
// Space: O(n * (m + n) / 32)

// dp with bitsets
class Solution {
public:
    bool hasValidPath(vector<vector<char>>& grid) {
        if ((size(grid) + size(grid[0]) - 1) % 2 == 1) {
            return false;
        }
        vector<bitset<100>> dp(size(grid[0]) + 1);
        for (int i = 0; i < size(grid); ++i) {
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0][0] = !i;
            for (int j = 0; j < size(grid[0]); ++j) {
                dp[j + 1] = (grid[i][j] == '(') ? (dp[j] | dp[j + 1]) << 1: (dp[j] | dp[j + 1]) >> 1;
            }
        }
        return dp.back()[0];
    }
};

// Time:  O(m * n)
// Space: O(n)
// dp, optimized from solution1 (wrong answer)
class Solution_WA {
public:
    bool hasValidPath(vector<vector<char>>& grid) {
        const int MAX_M = 100;
        const int MAX_N = 100;;
        if ((size(grid) + size(grid[0]) - 1) % 2 == 1) {
            return false;
        }
        vector<pair<int, int>> dp(size(grid[0]) + 1, {MAX_M + MAX_N, -(MAX_M + MAX_N)});
        for (int i = 0; i < size(grid); ++i) {
            dp[0] = !i ? pair(0, 0) : pair(MAX_M + MAX_N, -(MAX_M + MAX_N));
            for (int j = 0; j < size(grid[0]); ++j) {
                const int d = (grid[i][j] == '(') ? 1 : -1;
                dp[j + 1] = {min(dp[j + 1].first, dp[j].first) + d, max(dp[j + 1].second, dp[j].second) + d};
                // bitset pattern is like xxx1010101xxxx (in fact, it is not always true in this problem where some paths are invalid)
                if (dp[j + 1].second < 0) {
                    dp[j + 1] = {MAX_M + MAX_N, -(MAX_M + MAX_N)};
                } else {
                    dp[j + 1].first = max(dp[j + 1].first, dp[j + 1].second % 2);
                }
            }
        }
        return dp.back().first == 0;
    }
};
}

using Solution = method1::Solution;
