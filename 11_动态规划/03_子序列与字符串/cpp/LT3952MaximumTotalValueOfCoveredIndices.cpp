// LeetCode 3952 · 下标覆盖处的最大总和 / Maximum Total Value of Covered Indices · Medium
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
// 完整实现位于本题的 C++ 文件。返回处 `return ranges::max(dp)` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
namespace method2 {
class Solution {
public:
    long long maxTotal(vector<int>& nums, string s) {
        static const int64_t NEG_INF = numeric_limits<int64_t>::min();

        vector<int64_t> dp(2, NEG_INF);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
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
