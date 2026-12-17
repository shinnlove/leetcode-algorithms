// LeetCode 3952 · 下标覆盖处的最大总和 / Maximum Total Value of Covered Indices · Medium
// 配套笔记  ../LT_3952_动态规划_下标覆盖处的最大总和.md
// 手算样例 1（参数列表 → 参考结果）  [[9,2,6,1],"0101"] → 15
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1727
// https://leetcode.cn/problems/maximum-total-value-of-covered-indices/
// 连续段贪心
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 连续段贪心
// 每一段连续的 1 连同左邻下标共同竞争位置。最优解仅损失其中最小值；首段没有左邻时用 0 表示空位。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
namespace method1 {
// Time:  O(n)
// Space: O(1)

// greedy
class Solution {
public:
    long long maxTotal(vector<int>& nums, string s) {
        int64_t result = 0;
        for (int i = 0; i < size(nums);) {
            if (s[i] == '0') {
                ++i;
                continue;
            }
            result += (i - 1 >= 0) ? nums[i - 1] : 0;
            int mn = (i - 1 >= 0) ? nums[i - 1] : 0;
            int j = i;
            for (; j < size(nums) && s[j] == '1'; ++j) {
                result += nums[j];
                // mn 是滚动维护的历史最小值。新候选 nums[j] 不能改进时保留原值。
                mn = min(mn, nums[j]);
            }
            result -= mn;
            i = j;
        }
        return result;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
namespace method2 {
class Solution {
public:
    long long maxTotal(vector<int>& nums, string s) {
        static const int64_t NEG_INF = numeric_limits<int64_t>::min();

        vector<int64_t> dp(2, NEG_INF);
        dp[0] = 0;
        for (int i = 0; i < size(nums); ++i) {
            vector<int64_t> new_dp(2, NEG_INF);
            if (s[i] == '0') {
                new_dp[0] = ranges::max(dp);
            } else {
                new_dp[1] = ranges::max(dp) + nums[i];
                if (i - 1 >= 0) {
                    if (dp[0] != NEG_INF) {
                        new_dp[0] = dp[0] + nums[i - 1];
                    }
                }
            }
            dp = move(new_dp);
        }
        return ranges::max(dp);
    }
};
}

using Solution = method1::Solution;
