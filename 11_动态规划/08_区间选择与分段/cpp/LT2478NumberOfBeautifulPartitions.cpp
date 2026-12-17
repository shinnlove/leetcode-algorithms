// LeetCode 2478 · 完美分割的方案数 / Number of Beautiful Partitions · Hard
// 配套笔记  ../LT_2478_动态规划_完美分割的方案数.md
// 手算样例 1（参数列表 → 参考结果）  ["23542185131",3,2] → 3
// 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
// 11_动态规划 / 08_区间选择与分段 · 全局 #1993
// https://leetcode.cn/problems/number-of-beautiful-partitions/
// 动态规划、记忆化、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 每段必须以质数数字开头、非质数结尾，长度至少 $minLength$，共 $k$ 段。 $n ≤ 1000$，令 $f[i][j]$ 为前 $i$ 个字符分成 $j$ 段的方案。仅当 $s[i-1]$ 可作段尾时， $f[i][j]$ 等于此前合法段尾的 $f[·][j-1]$ 之和。 用前缀和 $g$ 把求和变成 $g[i-minLength][j-1]$。首字符非质数或末字符为质数则无解。
// 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 和 k 分别是字符串 s 的长度和分割的段数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
namespace method1 {
class Solution {
public:
    int beautifulPartitions(string s, int k, int minLength) {
        int n = s.size();
        auto prime = [](char c) {
            return c == '2' || c == '3' || c == '5' || c == '7';
        };
        if (!prime(s[0]) || prime(s[n - 1])) return 0;
        vector<vector<int>> f(n + 1, vector<int>(k + 1));
        vector<vector<int>> g(n + 1, vector<int>(k + 1));
        f[0][0] = g[0][0] = 1;
        const int mod = 1e9 + 7;
        for (int i = 1; i <= n; ++i) {
            if (i >= minLength && !prime(s[i - 1]) && (i == n || prime(s[i]))) {
                for (int j = 1; j <= k; ++j) {
                    f[i][j] = g[i - minLength][j - 1];
                }
            }
            for (int j = 0; j <= k; ++j) {
                g[i][j] = (g[i - 1][j] + f[i][j]) % mod;
            }
        }
        // 需要交出的状态是 f[n][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][k];
    }
};
}

// 解法 2 · 记忆化、动态规划
// 时间 O(nk)，空间 O(nk)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
namespace method2 {
class Solution {
 public:
  int beautifulPartitions(string s, int k, int minLength) {
    if (!isPrime(s.front()) || isPrime(s.back()))
      return 0;
    vector<vector<int>> mem(s.length(), vector<int>(k, -1));
    return beautifulPartitions(s, minLength, k - 1, minLength, mem);
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  // Returns the number of beautiful partitions of s[i..n) with k bars (|) left.
  int beautifulPartitions(const string& s, int i, int k, int minLength,
                          vector<vector<int>>& mem) {
    if (i <= s.length() && k == 0)
      return 1;
    if (i >= s.length())
      return 0;
    if (mem[i][k] != -1)
      // 需要交出的状态是 mem[i][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[i][k];

    // Don't split between s[i - 1] and s[i].
    int res = beautifulPartitions(s, i + 1, k, minLength, mem) % kMod;

    // Split between s[i - 1] and s[i].
    if (isPrime(s[i]) && !isPrime(s[i - 1]))
      res += beautifulPartitions(s, i + minLength, k - 1, minLength, mem);

    return mem[i][k] = res % kMod;
  }

  bool isPrime(char c) {
    return c == '2' || c == '3' || c == '5' || c == '7';
  }
};
}

// 解法 3 · 哈希集合实现
// 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(n * k)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-beautiful-partitions.cpp
namespace method3 {
// Time:  O(n * k)
// Space: O(n)

// dp
class Solution {
public:
    int beautifulPartitions(string s, int k, int minLength) {
        static const int MOD = 1e9 + 7;
        static const unordered_set<char> PRIMES = {'2', '3', '5', '7'};
        // 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(size(s));  // dp[i] at j : number of j beautiful partitions in s[:i+1] 
        for (int i = 0; i < size(s); ++i) {
            if (PRIMES.count(s[0]) && !PRIMES.count(s[i])) {
                dp[i] = 1;
            }
        }
        for (int j = 2; j <= k; ++j) {
            vector<int> new_dp(size(s));
            for (int i = j * minLength - 1, curr = 0; i < size(s); ++i) {
                if (PRIMES.count(s[i - minLength + 1])) {
                    curr = (curr + dp[i - minLength]) % MOD;
                }
                if (!PRIMES.count(s[i])) {
                    new_dp[i] = curr;
                }
            }
            dp = move(new_dp);
        }
        return dp.back();
    }
};
}

using Solution = method1::Solution;
