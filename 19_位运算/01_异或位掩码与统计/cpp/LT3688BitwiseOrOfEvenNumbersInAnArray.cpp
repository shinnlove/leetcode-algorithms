// LeetCode 3688 · 偶数的按位或运算 / Bitwise OR of Even Numbers in an Array · Easy
// 配套笔记  ../LT_3688_位运算_偶数的按位或运算.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 6
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1902
// https://leetcode.cn/problems/bitwise-or-of-even-numbers-in-an-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 只对偶数做按位或。没有偶数时答案为 $0$，与或的单位元一致。 过滤偶数后 $reduce$ 求或，初值 $0$。 $n≤ 100$，一次遍历。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int evenNumberBitwiseORs(vector<int>& nums) {
        int ans = 0;
        for (int x : nums) {
            if (x % 2 == 0) {
                ans |= x;
            }
        }
        return ans;
    }
};
}

// 解法 2 · array
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/bitwise-or-of-even-numbers-in-an-array.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// array
class Solution {
public:
    int evenNumberBitwiseORs(vector<int>& nums) {
        return accumulate(cbegin(nums), cend(nums), 0, [](const auto& total, const auto& x) {
            return total | (x % 2 == 0 ? x : 0);
        });
    }
};
}

using Solution = method1::Solution;
