// LeetCode 2435 · 矩阵中和能被 K 整除的路径 / Paths in Matrix Whose Sum Is Divisible by K · Hard
// 配套笔记  ../LT_2435_动态规划_矩阵中和能被_K_整除的路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[5,2,4],[3,0,5],[0,7,2]],3] → 2
// 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
// 11_动态规划 / 05_网格与路径 · 全局 #1603
// https://leetcode.cn/problems/paths-in-matrix-whose-sum-is-divisible-by-k/
// 动态规划、自顶向下、自底向上
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 只能向右或向下，路径数与格子乘积同阶， $m n ≤ 5× 10^4$、 $k ≤ 50$。需要的是路径和模 $k$ 为 $0$ 的条数，故把余数纳入状态。 令 $f[i][j][r]$ 为走到 $(i,j)$ 且和模 $K$ 为 $r$ 的方案，由上方或左方余数 $r-grid[i][j]$ 转移。起点单独置 $1$。
// 时间复杂度 O(mn × K)，空间复杂度 O(mn × K)。其中 m 和 n 分别是矩阵 grid 的行数和列数，而 K 是题目中的整数 k。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
namespace method1 {
class Solution {
public:
    int numberOfPaths(vector<vector<int>>& grid, int K) {
        const int mod = 1e9 + 7;
        int m = grid.size(), n = grid[0].size();
        vector<vector<vector<int>>> f(m, vector<vector<int>>(n, vector<int>(K)));
        f[0][0][grid[0][0] % K] = 1;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < K; ++k) {
                    int k0 = ((k - grid[i][j] % K) + K) % K;
                    if (i > 0) {
                        f[i][j][k] = (f[i][j][k] + f[i - 1][j][k0]) % mod;
                    }
                    if (j > 0) {
                        f[i][j][k] = (f[i][j][k] + f[i][j - 1][k0]) % mod;
                    }
                }
            }
        }
        // 需要交出的状态是 f[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m - 1][n - 1][0];
    }
};
}

// 解法 2 · 自顶向下
// 时间 O(mnk)，空间 O(mnk)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
namespace method2 {
class Solution {
 public:
  int numberOfPaths(vector<vector<int>>& grid, int k) {
    constexpr int kMod = 1'000'000'007;
    const int m = grid.size();
    const int n = grid[0].size();
    // dp[i][j][sum] : = the number of paths to(i, j), where the sum / k == sum
    vector<vector<vector<int>>> dp(m, vector<vector<int>>(n, vector<int>(k)));
    dp[0][0][grid[0][0] % k] = 1;

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        for (int sum = 0; sum < k; ++sum) {
          const int newSum = (sum + grid[i][j]) % k;
          if (i > 0)
            dp[i][j][newSum] += dp[i - 1][j][sum];
          if (j > 0)
            dp[i][j][newSum] += dp[i][j - 1][sum];
          dp[i][j][newSum] %= kMod;
        }

    // 需要交出的状态是 dp[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[m - 1][n - 1][0];
  }
};
}

// 解法 3 · 自底向上
// 时间 O(mnk)，空间 O(mnk)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
namespace method3 {
class Solution {
 public:
  int numberOfPaths(vector<vector<int>>& grid, int k) {
    vector<vector<vector<int>>> mem(
        grid.size(), vector<vector<int>>(grid[0].size(), vector<int>(k, -1)));
    return numberOfPaths(grid, 0, 0, 0, k, mem);
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  // Returns the number of paths to (i, j), where the sum / k == `sum`.
  int numberOfPaths(const vector<vector<int>>& grid, int i, int j, int sum,
                    int k, vector<vector<vector<int>>>& mem) {
    if (i == grid.size() || j == grid[0].size())
      return 0;
    if (i == grid.size() - 1 && j == grid[0].size() - 1)
      return (sum + grid[i][j]) % k == 0;
    if (mem[i][j][sum] != -1)
      // 需要交出的状态是 mem[i][j][sum]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[i][j][sum];
    const int newSum = (sum + grid[i][j]) % k;
    return mem[i][j][sum] = (numberOfPaths(grid, i + 1, j, newSum, k, mem) +
                             numberOfPaths(grid, i, j + 1, newSum, k, mem)) %
                            kMod;
  }
};
}

using Solution = method1::Solution;
