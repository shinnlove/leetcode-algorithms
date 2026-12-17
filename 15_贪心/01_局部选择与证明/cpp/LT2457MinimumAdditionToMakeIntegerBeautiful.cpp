// LeetCode 2457 · 美丽整数的最小增量 / Minimum Addition to Make Integer Beautiful · Medium
// 配套笔记  ../LT_2457_贪心_美丽整数的最小增量.md
// 手算样例 1（参数列表 → 参考结果）  [16,6] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1850
// https://leetcode.cn/problems/minimum-addition-to-make-integer-beautiful/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2457.Minimum%20Addition%20to%20Make%20Integer%20Beautiful/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// $n ≤ 10^{12}$，要加尽可能小的 $x$ 使数位和 $≤ target$。把最低非零位进位到更高位，数位和会下降，相当于把后缀变成 $0$ 并入上一位。 循环：若 $n+x$ 的数位和仍大，找到最低非零位所在十幂 $p$，令 $x$ 变为「该位以上加一再乘 $p$」减去 $n$。直至数位和合格。
// 时间复杂度 O(log^2 n)，空间复杂度 O(1)。其中 n 给题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2457.Minimum%20Addition%20to%20Make%20Integer%20Beautiful/README.md
namespace method1 {
class Solution {
public:
    long long makeIntegerBeautiful(long long n, int target) {
        using ll = long long;
        auto f = [](ll x) {
            int y = 0;
            while (x) {
                y += x % 10;
                x /= 10;
            }
            return y;
        };

        ll x = 0;
        while (f(n + x) > target) {
            ll y = n + x;
            ll p = 10;
            while (y % 10 == 0) {
                y /= 10;
                p *= 10;
            }
            x = (y / 10 + 1) * p - n;
        }
        return x;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(nlog nlog n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2457.%20Minimum%20Addition%20to%20Make%20Integer%20Beautiful
namespace method2 {
class Solution {
 public:
  long long makeIntegerBeautiful(long long n, int target) {
    long ans = 0;
    long power = 1;

    // e.g. n = 123. After tunning off the last bit by adding 7, n = 130.
    // Effectively, we can think n as 13. That's why we do n = (n / 10) + 1.
    while (sum(n) > target) {
      // the cost to turn off the last digit
      ans += power * (10 - n % 10);
      n = n / 10 + 1;
      power *= 10;
    }

    return ans;
  }

 private:
  int sum(long n) {
    int res = 0;
    // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
    while (n > 0) {
      res += n % 10;
      n /= 10;
    }
    return res;
  }
};
}

using Solution = method1::Solution;
