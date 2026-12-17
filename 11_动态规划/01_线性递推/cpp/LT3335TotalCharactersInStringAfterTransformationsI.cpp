// LeetCode 3335 · 字符串转换后的长度 I / Total Characters in String After Transformations I · Medium
// 配套笔记  ../LT_3335_动态规划_字符串转换后的长度_I.md
// 手算样例 1（参数列表 → 参考结果）  ["abcyy",2] → 7
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1064
// https://leetcode.cn/problems/total-characters-in-string-after-transformations-i/
// 递推
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递推
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 每次把字母后移一位， $z$ 变成 $ab$。 $t ≤ 10^5$，不能对字符串本身模拟。 长度只依赖 $26$ 个字母的计数。令 $f[i][j]$ 为 $i$ 次变换后字母 $j$ 的个数： $z$ 贡献给 $a$ 与 $b$，其余由前一字母移来。 答案为 $f[t]$ 各维之和，并对 $10^9+7$ 取模。 我们定义 $f[i][j]$ 表示经过 $i$ 次转换后，字母表中第 $j$ 个字母的个数。初始时 $f[0][j]$ 为字符串 $s$ 中字母表中第 $j$ 个字母的个数。
// 时间复杂度 O(t／\Sigma／)，空间复杂度 O(t／\Sigma／)。其中 ／\Sigma／ 为字母表的大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
namespace method1 {
class Solution {
public:
    int lengthAfterTransformations(string s, int t) {
        const int mod = 1e9 + 7;
        vector<vector<int>> f(t + 1, vector<int>(26, 0));

        for (char c : s) {
            f[0][c - 'a']++;
        }

        for (int i = 1; i <= t; ++i) {
            f[i][0] = f[i - 1][25] % mod;
            f[i][1] = (f[i - 1][0] + f[i - 1][25]) % mod;
            for (int j = 2; j < 26; ++j) {
                f[i][j] = f[i - 1][j - 1] % mod;
            }
        }

        int ans = 0;
        for (int j = 0; j < 26; ++j) {
            ans = (ans + f[t][j]) % mod;
        }

        return ans;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(／s／ + log t)，空间 O(26^2 + 26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3335.%20Total%20Characters%20in%20String%20After%20Transformations%20I
namespace method2 {
class Solution {
 public:
  int lengthAfterTransformations(string s, int t) {
    // T[i][j] := the number of ways to transform ('a' + i) to ('a' + j)
    const vector<vector<int>> T = getTransformationMatrix();
    const vector poweredT = matrixPow(T, t);
    vector<int> count(26);
    // lengths[i] := the total length of ('a' + i) after t transformations
    vector<long> lengths(26);

    for (const char c : s)
      ++count[c - 'a'];

    for (int i = 0; i < 26; ++i)
      for (int j = 0; j < 26; ++j) {
        lengths[j] += static_cast<long>(count[i]) * poweredT[i][j];
        lengths[j] %= kMod;
      }

    return accumulate(lengths.begin(), lengths.end(), 0L) % kMod;
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  vector<vector<int>> getTransformationMatrix() {
    vector<vector<int>> T(26, vector<int>(26));
    // 'z' -> 'ab'
    T[25][0] = 1;
    T[25][1] = 1;
    // 'a' -> 'b', 'b' -> 'c', ..., 'y' -> 'z'
    for (int i = 0; i < 25; ++i)
      T[i][i + 1] = 1;
    return T;
  }

  vector<vector<int>> getIdentityMatrix(int sz) {
    vector<vector<int>> I(sz, vector<int>(sz));
    for (int i = 0; i < sz; ++i)
      I[i][i] = 1;
    return I;
  }

  // Returns A * B.
  vector<vector<int>> matrixMult(const vector<vector<int>>& A,
                                 const vector<vector<int>>& B) {
    const int sz = A.size();
    vector<vector<int>> C(sz, vector<int>(sz));
    for (int i = 0; i < sz; ++i)
      for (int j = 0; j < sz; ++j)
        for (int k = 0; k < sz; ++k)
          C[i][j] = (C[i][j] + static_cast<long>(A[i][k]) * B[k][j]) % kMod;
    return C;
  }

  // Returns M^n.
  vector<vector<int>> matrixPow(const vector<vector<int>>& M, int n) {
    if (n == 0)
      return getIdentityMatrix(M.size());
    if (n % 2 == 1)
      return matrixMult(M, matrixPow(M, n - 1));
    return matrixPow(matrixMult(M, M), n / 2);
  }
};
}

// 解法 3 · 预计算, 动态规划
// 时间 precompute: O(t + 26)，空间 O(t + 26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-characters-in-string-after-transformations-i.cpp
namespace method3 {
// Time:  precompute: O(t + 26)
//        runtime:    O(n)
// Space: O(t + 26)

// precompute, dp
const int MOD = 1e9 + 7;
const int MAX_T = 1e5;
vector<int> init() {
    vector<int> DP(MAX_T + 26);
    for (int i = 0; i < 26; ++i) {
        DP[i] = 1;
    }
    for (int i = 26; i < size(DP); ++i) {
        DP[i] = (DP[i - 26] + DP[(i - 26) + 1]) % MOD;
    }
    return DP;
}

const auto& DP = init();
class Solution {
public:
    int lengthAfterTransformations(string s, int t) {
        int result = 0;
        for (const auto& x : s) {
            result = (result + DP[(x - 'a') + t]) % MOD;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
