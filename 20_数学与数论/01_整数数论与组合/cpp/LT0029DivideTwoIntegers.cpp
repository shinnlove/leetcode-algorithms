// LeetCode 29 · 两数相除 / Divide Two Integers · Medium
// 配套笔记  ../LT_0029_数学与数论_两数相除.md
// 用倍增加速减法，唯一溢出组合需处理。
// 手算样例 1（参数列表 → 参考结果）  [10,3] → 3
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #289
// https://leetcode.cn/problems/divide-two-integers/
// 模拟 + 快速幂
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0029.Divide%20Two%20Integers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟 + 快速幂
// 除法可以看成反复减法，但若每次只从被除数中减去 $1$ 倍除数、商加 $1$，当 $|a|$ 接近 $2^{31}$ 时循环次数过大，无法通过。题目同时禁止乘法、除法与取余运算。 在剩余量仍够的前提下将除数不断左移加倍，即可一次扣掉 $2^k$ 倍，商按二进制累加。这与快速幂的思想一致。左移时还需防止溢出：若再翻倍会超出 $32$ 位范围，则停止倍增。 注意到环境只能存储 $32$ 位有符号整数，将负数取相反数可能溢出（例如 $a=-2^{31}$）。因此符号单独记录，运算全程在负数上进行；并特判 $b=1$，以及 $a=-2^{31}$ 且 $b=-1$ 时返回 $2^{31}-1$。 除法本质上就是减法，题目要求我们计算出两个数相除之后的取整结果，其实就是计算被除数是多少个除数加上一个小于除数的数构成的。但是一次循环只能做一次减法，效率太低会导致超时，可借助快速幂的思想进行优化。
// 假设被除数为 a，除数为 b，则时间复杂度为 O(log a log b)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0029.Divide%20Two%20Integers/README.md
namespace method1 {
class Solution {
public:
    int divide(int a, int b) {
        if (b == 1) {
            return a;
        }
        if (a == INT_MIN && b == -1) {
            return INT_MAX;
        }
        bool sign = (a > 0 && b > 0) || (a < 0 && b < 0);
        a = a > 0 ? -a : a;
        b = b > 0 ? -b : b;
        int ans = 0;
        while (a <= b) {
            int x = b;
            int cnt = 1;
            while (x >= -(1 << 30) && a <= x + x) {
                x += x;
                cnt <<= 1;
            }
            // 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt;
            a -= x;
        }
        return sign ? ans : -ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(log^2 n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/29.%20Divide%20Two%20Integers
namespace method2 {
class Solution {
 public:
  int divide(int dividend, int divisor) {
    // -2^{31} / -1 = 2^31 will overflow, so return 2^31 - 1.
    if (dividend == INT_MIN && divisor == -1)
      return INT_MAX;

    const int sign = dividend > 0 ^ divisor > 0 ? -1 : 1;
    long ans = 0;
    long dvd = labs(dividend);
    long dvs = labs(divisor);

    while (dvd >= dvs) {
      long k = 1;
      while (k * 2 * dvs <= dvd)
        k *= 2;
      dvd -= k * dvs;
      // 本轮对 ans 的贡献是 k。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += k;
    }

    return sign * ans;
  }
};
}

using Solution = method1::Solution;
