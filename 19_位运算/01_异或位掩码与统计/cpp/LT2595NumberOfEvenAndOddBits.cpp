// LeetCode 2595 · 奇偶位数 / Number of Even and Odd Bits · Easy
// 配套笔记  ../LT_2595_位运算_奇偶位数.md
// 手算样例 1（参数列表 → 参考结果）  [50] → [1,2]
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1675
// https://leetcode.cn/problems/number-of-even-and-odd-bits/
// 枚举、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n$ 的范围不超过 $10^3$，从低位到高位逐位检查即可。下标奇偶用 $i\oplus 1$ 翻转，该位为 $1$ 则对应计数加一。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
namespace method1 {
class Solution {
public:
    vector<int> evenOddBit(int n) {
        vector<int> ans(2);
        for (int i = 0; n > 0; n >>= 1, i ^= 1) {
            ans[i] += n & 1;
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 方法一位数与 $log n$ 成正比。偶数下标的位恰好是掩码 `0x5555`，与 $n$ 按位与后统计 $1$ 的个数即偶数位；奇数位用补掩码同样处理，常数时间。
// 时间复杂度 O(1)，空间复杂度 O(1)。其中 n 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
namespace method2 {
class Solution {
public:
    vector<int> evenOddBit(int n) {
        int mask = 0x5555;
        int even = __builtin_popcount(n & mask);
        int odd = __builtin_popcount(n & ~mask);
        return {even, odd};
    }
};
}

using Solution = method1::Solution;
