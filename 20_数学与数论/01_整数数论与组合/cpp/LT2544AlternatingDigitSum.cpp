// LeetCode 2544 · 交替数字和 / Alternating Digit Sum · Easy
// 配套笔记  ../LT_2544_数学与数论_交替数字和.md
// 手算样例 1（参数列表 → 参考结果）  [521] → 4
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1531
// https://leetcode.cn/problems/alternating-digit-sum/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 从最高位起正负交替求和。位数很少，转成十进制字符串后按下标奇偶加权即可。
// 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为给定数字。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
namespace method1 {
class Solution {
public:
    int alternateDigitSum(int n) {
        int ans = 0, sign = 1;
        for (char c : to_string(n)) {
            int x = c - '0';
            ans += sign * x;
            sign *= -1;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
