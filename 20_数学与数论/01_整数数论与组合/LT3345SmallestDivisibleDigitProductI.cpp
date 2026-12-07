// LeetCode 3345 · 最小可整除数位乘积 I / Smallest Divisible Digit Product I · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #855
// https://leetcode.cn/problems/smallest-divisible-digit-product-i/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3345.Smallest%20Divisible%20Digit%20Product%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 求不小于 $n$ 且数位积能被 $t$ 整除的最小整数。 $n ≤ 100$、 $t ≤ 10$，每十个数中必出现带 $0$ 的数，其数位积为 $0$，一定被 $t$ 整除。 因此从 $n$ 起连续检查，步数被常数上限住，不必构造特殊数。 对每个候选拆位求积，遇到 $p \bmod t = 0$ 即返回。
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3345.Smallest%20Divisible%20Digit%20Product%20I/README.md
namespace method1 {
class Solution {
public:
    int smallestNumber(int n, int t) {
        for (int i = n;; ++i) {
            int p = 1;
            for (int x = i; x > 0; x /= 10) {
                p *= (x % 10);
            }
            if (p % t == 0) {
                return i;
            }
        }
    }
};
}

// 解法 2 · 递归调用实现
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return digitProd` 给出了这一版最终取值的位置。
// 时间 O(10log n) = O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3345.%20Smallest%20Divisible%20Digit%20Product%20I
namespace method2 {
class Solution {
 public:
  int smallestNumber(int n, int t) {
    for (int num = n; num < n + 10; ++num)
      if (getDigitProd(num) % t == 0)
        return num;
    throw;
  }

 private:
  int getDigitProd(int num) {
    int digitProd = 1;
    while (num > 0) {
      digitProd *= num % 10;
      num /= 10;
    }
    return digitProd;
  }
};
}

using Solution = method1::Solution;
