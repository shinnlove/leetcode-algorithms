// LeetCode 372 · 超级次方 / Super Pow · Medium
// 配套笔记  ../LT_0372_数组与哈希_超级次方.md
// 手算样例 1（参数列表 → 参考结果）  [2,[3]] → 8
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1484
// https://leetcode.cn/problems/super-pow/
// 快速幂
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 快速幂
// $a$ 的指数是大整数 $b$ 的十进制数组，求 $a^b \bmod 1337$。直接把 $b$ 拼成整数再幂在语言限制下不便。按位展开 $b=…+e_i· 10^i$。 自低位向高位：答案乘 $a^{e}$，再把底数换成 $a^{10}$。快速幂取模保证每步 $O(log e)$。
// 时间复杂度 O(Σ_{i=0}^{n-1} log b_i)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
namespace method1 {
class Solution {
public:
    int superPow(int a, vector<int>& b) {
        using ll = long long;
        const int mod = 1337;
        ll ans = 1;
        auto qpow = [&](ll a, int n) {
            ll ans = 1;
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return (int) ans;
        };
        for (int i = b.size() - 1; ~i; --i) {
            ans = ans * qpow(a, b[i]) % mod;
            a = qpow(a, 10);
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/372.%20Super%20Pow
namespace method2 {
class Solution {
 public:
  int superPow(int a, vector<int>& b) {
    int ans = 1;

    a %= kMod;
    for (const int i : b)
      ans = modPow(ans, 10) * modPow(a, i) % kMod;

    return ans;
  }

 private:
  static constexpr int kMod = 1337;

  long modPow(long x, long n) {
    if (n == 0)
      return 1;
    if (n % 2 == 1)
      return x * modPow(x % kMod, (n - 1)) % kMod;
    return modPow(x * x % kMod, (n / 2)) % kMod;
  }
};
}

using Solution = method1::Solution;
