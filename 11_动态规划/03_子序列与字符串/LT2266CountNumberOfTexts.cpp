// LeetCode 2266 · 统计打字方案数 / Count Number of Texts · Medium
// 11_动态规划 / 03_子序列与字符串 · 全局 #1628
// https://leetcode.cn/problems/count-number-of-texts/
// 分组 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分组 + 动态规划
// 连续相同按键可分成若干长度不超过该键字母数的段，求解码方案数。 $n ≤ 10^5$，按整串搜索不可行。不同字符的段互相独立，方案数相乘。一段长度为 $m$ 的相同按键，等价于爬楼梯：普通键一步 $1..3$，键 $7$、 $9$ 一步 $1..4$。 预先打表 $f[i]$、 $g[i]$ 到 $10^5$，再按 $groupby$ 分段相乘取模。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 pressedKeys 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
namespace method1 {
const int mod = 1e9 + 7;
const int n = 1e5 + 10;
long long f[n], g[n];

int init = []() {
    f[0] = g[0] = 1;
    f[1] = g[1] = 1;
    f[2] = g[2] = 2;
    f[3] = g[3] = 4;
    for (int i = 4; i < n; ++i) {
        f[i] = (f[i - 1] + f[i - 2] + f[i - 3]) % mod;
        g[i] = (g[i - 1] + g[i - 2] + g[i - 3] + g[i - 4]) % mod;
    }
    return 0;
}();

class Solution {
public:
    int countTexts(string pressedKeys) {
        long long ans = 1;
        for (int i = 0, n = pressedKeys.length(); i < n; ++i) {
            char c = pressedKeys[i];
            int j = i;
            while (j + 1 < n && pressedKeys[j + 1] == c) {
                ++j;
            }
            int cnt = j - i + 1;
            ans = c == '7' || c == '9' ? ans * g[cnt] : ans * f[cnt];
            ans %= mod;
            i = j;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return true` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2266.%20Count%20Number%20of%20Texts
namespace method2 {
class Solution {
 public:
  int countTexts(string pressedKeys) {
    constexpr int kMod = 1'000'000'007;
    const int n = pressedKeys.length();
    // dp[i] := the number of possible text messages of pressedKeys[i..n)
    vector<long> dp(n + 1);
    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
    dp[n] = 1;  // ""

    for (int i = n - 1; i >= 0; --i) {
      dp[i] = dp[i + 1];
      if (isSame(pressedKeys, i, 2))
        dp[i] += dp[i + 2];
      if (isSame(pressedKeys, i, 3))
        dp[i] += dp[i + 3];
      if ((pressedKeys[i] == '7' || pressedKeys[i] == '9') &&
          isSame(pressedKeys, i, 4))
        dp[i] += dp[i + 4];
      dp[i] %= kMod;
    }

    return dp[0];
  }

 private:
  // Returns true if s[i..i + k) are the same digits.
  bool isSame(const string& s, int i, int k) {
    if (i + k > s.length())
      return false;
    for (int j = i + 1; j < i + k; ++j)
      if (s[j] != s[i])
        return false;
    return true;
  }
};
}

using Solution = method1::Solution;
