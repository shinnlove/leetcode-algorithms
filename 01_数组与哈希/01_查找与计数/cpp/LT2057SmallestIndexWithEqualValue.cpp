// LeetCode 2057 · 值相等的最小索引 / Smallest Index With Equal Value · Easy
// 配套笔记  ../LT_2057_数组与哈希_值相等的最小索引.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,2]] → 0
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1469
// https://leetcode.cn/problems/smallest-index-with-equal-value/
// 遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2057.Smallest%20Index%20With%20Equal%20Value/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历
// $n ≤ 100$，从左到右找最小 $i$ 满足 $i \bmod 10 = nums[i]$。不存在则 $-1$。 一次遍历即可，无需预处理。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2057.Smallest%20Index%20With%20Equal%20Value/README.md
namespace method1 {
class Solution {
public:
    int smallestEqual(vector<int>& nums) {
        for (int i = 0; i < nums.size(); ++i) {
            if (i % 10 == nums[i]) {
                return i;
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
