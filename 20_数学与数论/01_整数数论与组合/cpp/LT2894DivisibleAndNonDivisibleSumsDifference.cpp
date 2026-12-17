// LeetCode 2894 · 分类求和并作差 / Divisible and Non-divisible Sums Difference · Easy
// 配套笔记  ../LT_2894_数学与数论_分类求和并作差.md
// 手算样例 1（参数列表 → 参考结果）  [10,3] → 19
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #812
// https://leetcode.cn/problems/divisible-and-non-divisible-sums-difference/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2894.Divisible%20and%20Non-divisible%20Sums%20Difference/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n$ 不大，遍历 $[1,n]$：能被 $m$ 整除则从答案中减去，否则加上，即 $num_1-num_2$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2894.Divisible%20and%20Non-divisible%20Sums%20Difference/README.md
namespace method1 {
class Solution {
public:
    int differenceOfSums(int n, int m) {
        int ans = 0;
        for (int i = 1; i <= n; ++i) {
            ans += i % m ? i : -i;
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2894.%20Divisible%20and%20Non-divisible%20Sums%20Difference
namespace method2 {
class Solution {
 public:
  int differenceOfSums(int n, int m) {
    const int sum = (1 + n) * n / 2;
    const int num2 = getDivisibleSum(n, m);
    const int num1 = sum - num2;
    return num1 - num2;
  }

 private:
  // Returns the sum of all the integers in [1, n] that are divisible by m.
  int getDivisibleSum(int n, int m) {
    const int last = n / m * m;
    if (last == 0)
      return 0;
    const int first = m;
    const int count = (last - first) / m + 1;
    return (first + last) * count / 2;
  }
};
}

using Solution = method1::Solution;
