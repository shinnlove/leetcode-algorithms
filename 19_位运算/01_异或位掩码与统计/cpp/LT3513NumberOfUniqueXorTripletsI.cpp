// LeetCode 3513 · 不同 XOR 三元组的数目 I / Number of Unique XOR Triplets I · Medium
// 配套笔记  ../LT_3513_位运算_不同_XOR_三元组的数目_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2]] → 2
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1613
// https://leetcode.cn/problems/number-of-unique-xor-triplets-i/
// 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3513.Number%20of%20Unique%20XOR%20Triplets%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// $nums$ 是 $[1,n]$ 的排列，下标可重复，三元组异或的取值集合固定。暴力枚举为 $O(n^3)$，与 $n$ 的规模不符。 $n ≤ 2$ 时结果即为 $n$。 $n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3513.Number%20of%20Unique%20XOR%20Triplets%20I/README.md
namespace method1 {
class Solution {
public:
    int uniqueXorTriplets(vector<int>& nums) {
        size_t n = nums.size();
        return n <= 2 ? n : 1 << bit_width(n);
    }
};
}

using Solution = method1::Solution;
