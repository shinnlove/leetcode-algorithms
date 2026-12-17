// LeetCode 1922 · 统计好数字的数目 / Count Good Numbers · Medium
// 配套笔记  ../LT_1922_数学与数论_统计好数字的数目.md
// 奇偶位置独立选择后做模快速幂。
// 手算样例 1（参数列表 → 参考结果）  [1] → 5
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #490
// https://leetcode.cn/problems/count-good-numbers/
// 快速幂、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1922.Count%20Good%20Numbers/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1922.%20Count%20Good%20Numbers
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 快速幂
// 偶下标 $5$ 种选择、奇下标 $4$ 种选择，各位独立相乘。 $n≤ 10^{15}$，不能按位循环累乘。 好数字个数为 $5^{⌈ n/2⌉}· 4^{⌊ n/2⌋}$。快速幂在模 $10^9+7$ 下于对数时间内求出。 长度为 $n$ 的好数字，偶数下标一共有 $⌈ \frac{n}{2} ⌉ = ⌊ \frac{n + 1}{2} ⌋$ 位，偶数下标可以填入 $5$ 种数字（ $0, 2, 4, 6, 8$）；奇数下标一共有 $⌊ \frac{n}{2} ⌋$ 位，奇数下标可以填入 $4$ 种数字（ $2, 3, 5, 7$）。因此长度为 $n$ 的好数字的个数为： $$ ans = 5^{⌈ \frac{n}{2} ⌉} × 4^{⌊ \frac{n}{2} ⌋} $$
// 我们可以使用快速幂来计算 5^{⌈ \frac{n}{2} ⌉} 和 4^{⌊ \frac{n}{2} ⌋}，时间复杂度为 O(log n)，空间复杂度为 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1922.Count%20Good%20Numbers/README.md
namespace method1 {
class Solution {
public:
    int countGoodNumbers(long long n) {
        const int mod = 1e9 + 7;
        auto qpow = [](long long x, long long n) -> long long {
            long long res = 1;
            while (n) {
                if ((n & 1) == 1) {
                    res = res * x % mod;
                }
                x = x * x % mod;
                n >>= 1;
            }
            return res;
        };
        return qpow(5, (n + 1) >> 1) * qpow(4, n >> 1) % mod;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(log n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1922.%20Count%20Good%20Numbers
namespace method2 {
class Solution {
 public:
  int countGoodNumbers(long long n) {
    return modPow(4 * 5, n / 2) * (n % 2 == 0 ? 1 : 5) % kMod;
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  long modPow(long x, long n) {
    if (n == 0)
      return 1;
    if (n % 2 == 1)
      return x * modPow(x, n - 1) % kMod;
    return modPow(x * x % kMod, n / 2);
  }
};
}

using Solution = method1::Solution;
