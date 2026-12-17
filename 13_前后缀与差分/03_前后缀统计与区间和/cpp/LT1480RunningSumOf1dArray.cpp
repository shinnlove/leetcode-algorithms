// LeetCode 1480 · 一维数组的动态和 / Running Sum of 1d Array · Easy
// 配套笔记  ../LT_1480_前后缀与差分_一维数组的动态和.md
// 直接累计得到每个前缀。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [1,3,6,10]
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #330
// https://leetcode.cn/problems/running-sum-of-1d-array/
// 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1480.Running%20Sum%20of%201d%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 输出每个前缀的和。 $n≤ 1000$，一次 `accumulate` 即可。 我们直接遍历数组，对于当前元素 $nums[i]$，我们将其与前缀和 $nums[i-1]$ 相加，即可得到当前元素的前缀和 $nums[i]$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1480.Running%20Sum%20of%201d%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> runningSum(vector<int>& nums) {
        for (int i = 1; i < nums.size(); ++i) nums[i] += nums[i - 1];
        return nums;
    }
};
}

using Solution = method1::Solution;
