// LeetCode 172 · 阶乘后的零 / Factorial Trailing Zeroes · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #252
// https://leetcode.cn/problems/factorial-trailing-zeroes/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0172.Factorial%20Trailing%20Zeroes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 阶乘末尾零来自因子 $10=2× 5$，而 $2$ 的个数远多于 $5$，因此零的个数等于 $[1,n]$ 中 $5$ 的因子个数。直接算 $n!$ 在 $n≤ 10^4$ 都会溢出。进阶要对数时间：反复 $n≤ftarrow ⌊ n/5⌋$ 累加，分别计入 $5,5^2,5^3,\ldots$ 的贡献。 题目实际上是求 $[1,n]$ 中有多少个 $5$ 的因数。 我们以 $130$ 为例来分析： 1. 第 $1$ 次除以 $5$，得到 $26$，表示存在 $26$ 个包含因数 $5$ 的数； 1. 第 $2$ 次除以 $5$，得到 $5$，表示存在 $5$ 个包含因数 $5^2$ 的数； 1. 第 $3$ 次除以 $5$，得到 $1$，表示存在 $1$ 个包含因数 $5^3$ 的数； 1. 累加得到从 $[1,n]$ 中所有 $5$ 的因数的个数。
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0172.Factorial%20Trailing%20Zeroes/README.md
namespace method1 {
class Solution {
public:
    int trailingZeroes(int n) {
        int ans = 0;
        while (n) {
            n /= 5;
            ans += n;
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return n == 0 ? 0 : n / 5 + trailingZeroes(n / 5)` 给出了这一版最终取值的位置。
// 时间 O(log_5 n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/172.%20Factorial%20Trailing%20Zeroes
namespace method2 {
class Solution {
 public:
  int trailingZeroes(int n) {
    return n == 0 ? 0 : n / 5 + trailingZeroes(n / 5);
  }
};
}

using Solution = method1::Solution;
