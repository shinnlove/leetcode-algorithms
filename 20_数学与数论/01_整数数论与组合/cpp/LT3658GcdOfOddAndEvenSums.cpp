// LeetCode 3658 · 奇数和与偶数和的最大公约数 / GCD of Odd and Even Sums · Easy
// 配套笔记  ../LT_3658_数学与数论_奇数和与偶数和的最大公约数.md
// 手算样例 1（参数列表 → 参考结果）  [4] → 4
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1851
// https://leetcode.cn/problems/gcd-of-odd-and-even-sums/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3658.GCD%20of%20Odd%20and%20Even%20Sums/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 前 $n$ 个奇数之和为 $n^2$，前 $n$ 个偶数之和为 $n(n+1)$。二者的公约数至少含因子 $n$。 $n$ 与 $n+1$ 互质，故 $\gcd(n^2,n(n+1))=n$。无需枚举或调用通用 $\gcd$。 直接返回 $n$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3658.GCD%20of%20Odd%20and%20Even%20Sums/README.md
namespace method1 {
class Solution {
public:
    int gcdOfOddEvenSums(int n) {
        return n;
    }
};
}

using Solution = method1::Solution;
