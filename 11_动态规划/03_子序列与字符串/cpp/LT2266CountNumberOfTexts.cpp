// LeetCode 2266 · 统计打字方案数 / Count Number of Texts · Medium
// 配套笔记  ../LT_2266_动态规划_统计打字方案数.md
// 手算样例 1（参数列表 → 参考结果）  ["22233"] → 8
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1628
// https://leetcode.cn/problems/count-number-of-texts/
// 分组 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分组 + 动态规划
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 连续相同按键可分成若干长度不超过该键字母数的段，求解码方案数。 $n ≤ 10^5$，按整串搜索不可行。不同字符的段互相独立，方案数相乘。一段长度为 $m$ 的相同按键，等价于爬楼梯：普通键一步 $1..3$，键 $7$、 $9$ 一步 $1..4$。 预先打表 $f[i]$、 $g[i]$ 到 $10^5$，再按 $groupby$ 分段相乘取模。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 pressedKeys 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
namespace method1 {
const int mod = 1e9 + 7;
const int n = 1e5 + 10;
// 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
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

    // 1. 需要交出的状态是 dp[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[0];
  }

 private:
  // Returns true if s[i..i + k) are the same digits.
  bool isSame(const string& s, int i, int k) {
    if (i + k > s.length())
      return false;
    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
    for (int j = i + 1; j < i + k; ++j)
      if (s[j] != s[i])
        return false;
    return true;
  }
};
}

using Solution = method1::Solution;
