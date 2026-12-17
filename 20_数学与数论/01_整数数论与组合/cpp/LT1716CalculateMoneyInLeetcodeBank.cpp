// LeetCode 1716 · 计算力扣银行的钱 / Calculate Money in Leetcode Bank · Easy
// 配套笔记  ../LT_1716_数学与数论_计算力扣银行的钱.md
// 手算样例 1（参数列表 → 参考结果）  [4] → 10
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1080
// https://leetcode.cn/problems/calculate-money-in-leetcode-bank/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1716.Calculate%20Money%20in%20Leetcode%20Bank/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 第 $k$ 周每天比上一周多存 $1$，完整周与零头都是等差数列。 $n≤ 1000$ 虽可逐日累加，闭式求和更直接。 $k=⌊ n/7⌋$ 个完整周的首周和为 $28$，公差 $7$；余下 $b=n\bmod 7$ 天从 $k+1$ 起连续递增。 两段分别用等差求和公式，相加即总存款。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1716.Calculate%20Money%20in%20Leetcode%20Bank/README.md
namespace method1 {
class Solution {
public:
    int totalMoney(int n) {
        int k = n / 7, b = n % 7;
        int s1 = (28 + 28 + 7 * (k - 1)) * k / 2;
        int s2 = (k + 1 + k + 1 + b - 1) * b / 2;
        return s1 + s2;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1716.%20Calculate%20Money%20in%20Leetcode%20Bank
namespace method2 {
class Solution {
 public:
  int totalMoney(int n) {
    const int weeks = n / 7;
    const int firstWeek = trapezoid(1, 7);
    const int lastFullWeek = trapezoid(1 + weeks - 1, 7 + weeks - 1);
    const int remainingDays = trapezoid(1 + weeks, n % 7 + weeks);
    return (firstWeek + lastFullWeek) * weeks / 2 + remainingDays;
  }

  // Returns sum(a..b).
  int trapezoid(int a, int b) {
    return (a + b) * (b - a + 1) / 2;
  }
};
}

using Solution = method1::Solution;
