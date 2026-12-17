// LeetCode 1979 · 找出数组的最大公约数 / Find Greatest Common Divisor of Array · Easy
// 配套笔记  ../LT_1979_数组与哈希_找出数组的最大公约数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,6,9,10]] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1209
// https://leetcode.cn/problems/find-greatest-common-divisor-of-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 数组的最大公约数等于最大元与最小元的公约数，其余元素不必参与。一遍求两端再调用 $\gcd$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
namespace method1 {
class Solution {
public:
    int findGCD(vector<int>& nums) {
        auto [min, max] = ranges::minmax_element(nums);
        return gcd(*min, *max);
    }
};
}

using Solution = method1::Solution;
