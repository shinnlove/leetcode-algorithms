// LeetCode 3336 · 最大公约数相等的子序列数量 / Find the Number of Subsequences With Equal GCD · Hard
// 配套笔记  ../LT_3336_动态规划_最大公约数相等的子序列数量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 10
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #963
// https://leetcode.cn/problems/find-the-number-of-subsequences-with-equal-gcd/
// 记忆化搜索、动态规划、自顶向下
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 以 dfs(i - 1, j, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 要统计两段不相交子序列 GCD 相等的方案。 $n,M ≤ 200$，按「下标、第一段 GCD、第二段 GCD」记忆化，状态约为 $n M^2$。 每个元素有三种去向：不选、进入第一段、进入第二段，GCD 用 $\gcd(nums[i], ·)$ 更新；空段的 GCD 约定为 $0$。 终点要求两段 GCD 相等。初始调用含两个空段，答案需减 $1$ 后再取模。 我们设计一个函数 $dfs(i, j, k)$，表示考虑数组下标 $0 \sim i$ 的元素，当前第一个子序列的 GCD 为 $j$、第二个子序列的 GCD 为 $k$ 时的方案数。约定空子序列的 GCD 为 $0$，且 $\gcd(x, 0) = x$。
// 时间复杂度 O(nm^2 log m)，空间复杂度 O(nm^2)。其中 n 是数组长度， m 是数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
namespace method1 {
class Solution {
public:
    int subsequencePairCount(vector<int>& nums) {
        const int MOD = 1e9 + 7;
        int n = nums.size();
        int m = ranges::max(nums);
        vector f(n, vector(m + 1, vector<int>(m + 1, -1)));
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> int {
            if (i < 0) {
                return j == k;
            }
            int& res = f[i][j][k];
            if (res < 0) {
                res = ((dfs(i - 1, j, k)
                           + dfs(i - 1, gcd(nums[i], j), k))
                              % MOD
                          + dfs(i - 1, j, gcd(nums[i], k)))
                    % MOD;
            }
            return res;
        };
        return (dfs(n - 1, 0, 0) - 1 + MOD) % MOD;
    }
};
}

// 解法 2 · 动态规划
// 方法一的递归深度与三维缓存带来额外常数。同一转移可写成滚动数组：处理 $x$ 时用新表 $g$ 接收三种去向。 空间从 $O(n M^2)$ 降为 $O(M^2)$，且避免递归开销。答案仍为对角元之和减 $1$。 跳过 $f[j][k]=0$ 的格子，实际常数往往更小。 我们可以将方法一的记忆化搜索改写为递推形式。 定义 $f[j][k]$ 表示已处理当前元素后，第一个子序列 GCD 为 $j$、第二个子序列 GCD 为 $k$ 的方案数。初始时 $f[0][0] = 1$。
// 时间复杂度 O(nm^2 log m)，空间复杂度 O(m^2)。其中 n 是数组长度， m 是数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
namespace method2 {
class Solution {
public:
    int subsequencePairCount(vector<int>& nums) {
        const int MOD = 1e9 + 7;
        int m = ranges::max(nums);
        vector f(m + 1, vector<int>(m + 1));
        f[0][0] = 1;
        for (int x : nums) {
            vector g(m + 1, vector<int>(m + 1));
            for (int j = 0; j <= m; ++j) {
                for (int k = 0; k <= m; ++k) {
                    if (f[j][k] == 0) {
                        continue;
                    }
                    int v = f[j][k];
                    g[j][k] = (g[j][k] + v) % MOD;
                    int gj = gcd(j, x), gk = gcd(k, x);
                    g[gj][k] = (g[gj][k] + v) % MOD;
                    g[j][gk] = (g[j][gk] + v) % MOD;
                }
            }
            f.swap(g);
        }
        long long ans = 0;
        for (int i = 0; i <= m; ++i) {
            // 本轮对 ans 的贡献是 f[i][i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f[i][i];
        }
        return (ans - 1 + MOD) % MOD;
    }
};
}

// 解法 3 · 自顶向下
// 时间 O(n · max(nums)^2)，空间 O(n · max(nums)^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
namespace method3 {
class Solution {
 public:
  int subsequencePairCount(vector<int>& nums) {
    constexpr int kMod = 1'000'000'007;
    const int n = nums.size();
    const int maxNum = ranges::max(nums);
    // dp[i][x][y] := the number of disjoint pairs `seq1` and `seq2` of
    // nums[0..i - 1], where GCD(seq1) == x and GCD(seq2) == y
    vector<vector<vector<int>>> dp(
        n + 1, vector<vector<int>>(maxNum + 1, vector<int>(maxNum + 1)));
    dp[0][0][0] = 1;

    for (int i = 0; i < n; ++i)
      for (int x = 0; x <= maxNum; ++x)
        for (int y = 0; y <= maxNum; ++y) {
          // 1. Skip nums[i].
          dp[i + 1][x][y] += dp[i][x][y];
          dp[i + 1][x][y] %= kMod;
          // 2. Pick nums[i] in the first subsequence.
          const int newX = gcd(x, nums[i]);
          dp[i + 1][newX][y] += dp[i][x][y];
          dp[i + 1][newX][y] %= kMod;
          // 3. Pick nums[i] in the second subsequence.
          const int newY = gcd(y, nums[i]);
          dp[i + 1][x][newY] += dp[i][x][y];
          dp[i + 1][x][newY] %= kMod;
        }

    int ans = 0;
    for (int g = 1; g <= maxNum; ++g) {
      // 本轮对 ans 的贡献是 dp[n][g][g]。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += dp[n][g][g];
      ans %= kMod;
    }
    return ans;
  }
};
}

using Solution = method1::Solution;
