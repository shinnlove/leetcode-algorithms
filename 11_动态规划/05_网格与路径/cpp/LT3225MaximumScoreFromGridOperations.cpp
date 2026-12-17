// LeetCode 3225 · 网格图操作后的最大分数 / Maximum Score From Grid Operations · Hard
// 配套笔记  ../LT_3225_动态规划_网格图操作后的最大分数.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]] → 11
// 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
// 11_动态规划 / 05_网格与路径 · 全局 #1226
// https://leetcode.cn/problems/maximum-score-from-grid-operations/
// 动态规划 + 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3225.Maximum%20Score%20From%20Grid%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 前缀和
// 每列自上而下连续染黑，白格仅当左右邻列有黑格时计分。 $n≤ 100$，若枚举全部高度序列则 $(n+1)^n$ 不可行。第 $j$ 列贡献只依赖本列高度与左右高度，可用列间 DP。 $f[h_1][h_2]$ 表示当前列高度 $h_1$、前一列高度 $h_2$ 的最大分。转移枚举下一列高度时， $max(h_2,h_p)$ 使加成分段，用 $h_2$ 的前缀/后缀最大值把每列从 $O(n^3)$ 降到 $O(n^2)$。列前缀和预先算出白格区间和。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为网格边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3225.Maximum%20Score%20From%20Grid%20Operations/README.md
namespace method1 {
class Solution {
public:
    long long maximumScore(vector<vector<int>>& grid) {
        int n = grid.size();
        const long long inf = LLONG_MIN / 2;
        vector<vector<long long>> s(n, vector<long long>(n + 1));
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < n; ++i) {
                s[j][i + 1] = s[j][i] + grid[i][j];
            }
        }
        vector<vector<long long>> f(n + 1, vector<long long>(n + 1, inf));
        for (int h = 0; h <= n; ++h) {
            f[h][0] = 0;
        }
        for (int j = 0; j < n - 1; ++j) {
            vector<vector<long long>> g(n + 1, vector<long long>(n + 1, inf));
            for (int h1 = 0; h1 <= n; ++h1) {
                vector<long long> pre(n + 2, inf), suf(n + 2, inf);
                pre[0] = f[h1][0];
                for (int h2 = 1; h2 <= n; ++h2) {
                    pre[h2] = max(pre[h2 - 1], f[h1][h2]);
                }
                for (int h2 = n; h2 >= 0; --h2) {
                    long long v = f[h1][h2] == inf ? inf : f[h1][h2] + max(0LL, s[j][h2] - s[j][h1]);
                    suf[h2] = max(suf[h2 + 1], v);
                }
                for (int hp = 0; hp <= n; ++hp) {
                    long long add = max(0LL, s[j][hp] - s[j][h1]);
                    long long v1 = pre[hp] == inf ? inf : pre[hp] + add;
                    g[hp][h1] = max(v1, suf[hp + 1]);
                }
            }
            f.swap(g);
        }
        long long ans = 0;
        for (int h1 = 0; h1 <= n; ++h1) {
            for (int h2 = 0; h2 <= n; ++h2) {
                if (f[h1][h2] != inf) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, f[h1][h2] + max(0LL, s[n - 1][h2] - s[n - 1][h1]));
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n^3)，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3225.%20Maximum%20Score%20From%20Grid%20Operations
namespace method2 {
class Solution {
 public:
  long long maximumScore(vector<vector<int>>& grid) {
    const int n = grid.size();
    // prefix[j][i] := the sum of the first i elements in the j-th column
    vector<vector<long>> prefix(n, vector<long>(n + 1));
    // prevPick[i] := the maximum achievable score up to the previous column,
    // where the bottommost selected element in that column is in row (i - 1)
    vector<long> prevPick(n + 1);
    // prevSkip[i] := the maximum achievable score up to the previous column,
    // where the bottommost selected element in the column before the previous
    // one is in row (i - 1)
    vector<long> prevSkip(n + 1);

    for (int j = 0; j < n; ++j)
      for (int i = 0; i < n; ++i)
        prefix[j][i + 1] = prefix[j][i] + grid[i][j];

    for (int j = 1; j < n; ++j) {
      vector<long> currPick(n + 1);
      vector<long> currSkip(n + 1);
      // Consider all possible combinations of the number of current and
      // previous selected elements.
      for (int curr = 0; curr <= n; ++curr)
        for (int prev = 0; prev <= n; ++prev)
          // 边界自测  令 curr 恰好等于 prev，不会进入这一分支。若改变比较符号，最小反例是什么？
          if (curr > prev) {
            // 1. The current bottom is deeper than the previous bottom.
            // Get the score of grid[prev..curr)[j - 1] for pick and skip.
            const long score = prefix[j - 1][curr] - prefix[j - 1][prev];
            currPick[curr] = max(currPick[curr], prevSkip[prev] + score);
            currSkip[curr] = max(currSkip[curr], prevSkip[prev] + score);
          } else {
            // 2. The previous bottom is deeper than the current bottom.
            // Get the score of grid[curr..prev)[j] for pick only.
            const long score = prefix[j][prev] - prefix[j][curr];
            currPick[curr] = max(currPick[curr], prevPick[prev] + score);
            currSkip[curr] = max(currSkip[curr], prevPick[prev]);
          }
      prevPick = std::move(currPick);
      prevSkip = std::move(currSkip);
    }

    return ranges::max(prevPick);
  }
};
}

// 解法 3 · 前缀和, 动态规划
// 时间 O(n^3)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-score-from-grid-operations.cpp
namespace method3 {
// Time:  O(n^3)
// Space: O(n)

// prefix sum, dp
class Solution {
public:
    long long maximumScore(vector<vector<int>>& grid) {
        vector<int64_t> prefix(size(grid)+ 1);
        for (int i = 0; i < size(grid); ++i) {
            prefix[i + 1] = prefix[i] + grid[i][0];
        }
        // dp[0][i]: the maximum score from 0 to the current column, and the current column has i black cells, without scoring the white cells of the current column
        // dp[1][i]: the maximum score from 0 to the current column, and the current column has i black cells, with scoring the white cells of the current column
        vector<vector<int64_t>> dp(2, vector<int64_t>(size(grid) + 1));
        for (int j = 1; j < size(grid[0]); ++j) {
            vector<int64_t> new_prefix(size(grid)+ 1);
            for (int i = 0; i < size(grid); ++i) {
                new_prefix[i + 1] = new_prefix[i] + grid[i][j];
            }
            vector<vector<int64_t>> new_dp(2, vector<int64_t>(size(grid) + 1));
            for (int i = 0; i <= size(grid); ++i) {
                for (int k = 0; k < i + 1; ++k) {
                    new_dp[0][i] = max(new_dp[0][i], (prefix[i] - prefix[k]) + dp[0][k]);
                }
                new_dp[0][i] = max(new_dp[0][i], ranges::max(dp[1]));
                for (int k = i + 1; k <= size(grid); ++k) {
                    new_dp[1][i] = max(new_dp[1][i], dp[1][k] + (new_prefix[k] - new_prefix[i]));
                }
                new_dp[1][i] = max(new_dp[1][i], new_dp[0][i]);
            }
            dp = move(new_dp);
            prefix = move(new_prefix);
        }
        return ranges::max(dp[1]);
    }
};
}

using Solution = method1::Solution;
