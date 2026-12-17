// LeetCode 3370 · 仅含置位位的最小整数 / Smallest Number With All Set Bits · Easy
// 配套笔记  ../LT_3370_位运算_仅含置位位的最小整数.md
// 手算样例 1（参数列表 → 参考结果）  [5] → 7
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1463
// https://leetcode.cn/problems/smallest-number-with-all-set-bits/
// 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 求不小于 $n$ 的最小「全 $1$」二进制数，即形如 $2^p-1$。 $n ≤ 1000$，左移找最小的 $2^p>n$ 即可。 从 $x=1$ 不断左移，直到 $x-1 ≥ n$，此时 $x-1$ 的每一位都是 $1$。
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
namespace method1 {
class Solution {
public:
    int smallestNumber(int n) {
        int x = 1;
        while (x - 1 < n) {
            x <<= 1;
        }
        return x - 1;
    }
};
}

using Solution = method1::Solution;
