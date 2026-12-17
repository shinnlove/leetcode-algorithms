// LeetCode 3461 · 判断操作后字符串中的数字是否相等 I / Check If Digits Are Equal in String After Operations I · Easy
// 配套笔记  ../LT_3461_数学与数论_判断操作后字符串中的数字是否相等_I.md
// 手算样例 1（参数列表 → 参考结果）  ["3902"] → true
// 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
// 20_数学与数论 / 03_组合计数与模运算 · 全局 #912
// https://leetcode.cn/problems/check-if-digits-are-equal-in-string-after-operations-i/
// 模拟、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3461.Check%20If%20Digits%20Are%20Equal%20in%20String%20After%20Operations%20I/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/438/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 每次把相邻两数之和模 $10$ 写成新串，直到剩两位。 $n≤ 100$，直接模拟 $O(n^2)$ 即可。 不必保留历史串，原地把第 $i$ 位写成 $(t[i]+t[i+1])\bmod 10$，层数从 $n-1$ 降到 $2$。 最后比较 $t[0]$ 与 $t[1]$。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3461.Check%20If%20Digits%20Are%20Equal%20in%20String%20After%20Operations%20I/README.md
namespace method1 {
class Solution {
public:
    bool hasSameDigits(string s) {
        int n = s.size();
        string t = s;
        for (int k = n - 1; k > 1; --k) {
            for (int i = 0; i < k; ++i) {
                t[i] = (t[i] - '0' + t[i + 1] - '0') % 10 + '0';
            }
        }
        return t[0] == t[1];
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3461.%20Check%20If%20Digits%20Are%20Equal%20in%20String%20After%20Operations%20I
namespace method2 {
class Solution {
 public:
  bool hasSameDigits(const string& s) {
    const int n = s.length();
    int num1 = 0;
    int num2 = 0;

    for (int i = 0; i + 1 < n; ++i) {
      const int coefficient = nCkMod10(n - 2, i);
      num1 += (coefficient * (s[i] - '0')) % 10;
      num1 %= 10;
      num2 += (coefficient * (s[i + 1] - '0')) % 10;
      num2 %= 10;
    }

    return num1 == num2;
  }

 private:
  // Returns (n, k) % 10.
  int nCkMod10(int n, int k) {
    const int mod2 = lucasTheorem(n, k, 2);
    const int mod5 = lucasTheorem(n, k, 5);
    static constexpr int lookup[2][5] = {
        {0, 6, 2, 8, 4},  // mod2 == 0
        {5, 1, 7, 3, 9}   // mod2 == 1
    };
    return lookup[mod2][mod5];
  }

  // Returns (n, k) % prime.
  int lucasTheorem(int n, int k, int prime) {
    int res = 1;
    while (n > 0 || k > 0) {
      const int nMod = n % prime;
      const int kMod = k % prime;
      res *= nCk(nMod, kMod);
      res %= prime;
      n /= prime;
      k /= prime;
    }
    return res;
  }

  // Returns (n, k).
  int nCk(int n, int k) {
    int res = 1;
    for (int i = 0; i < k; ++i) {
      res *= (n - i);
      res /= (i + 1);
    }
    return res;
  }
};
}


using Solution = method1::Solution;
