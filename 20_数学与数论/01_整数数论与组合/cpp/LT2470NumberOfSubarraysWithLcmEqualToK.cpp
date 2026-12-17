// LeetCode 2470 · 最小公倍数等于 K 的子数组数目 / Number of Subarrays With LCM Equal to K · Medium
// 配套笔记  ../LT_2470_数学与数论_最小公倍数等于_K_的子数组数目.md
// 手算样例 1（参数列表 → 参考结果）  [[3,6,2,7,1],6] → 4
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1935
// https://leetcode.cn/problems/number-of-subarrays-with-lcm-equal-to-k/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n ≤ 1000$，可以从每个左端点向右扫描。某个元素不能整除 $k$ 时，包含它的连续段的最小公倍数也不可能是 $k$，因此立刻停止。停止之前，运行中的最小公倍数始终整除 $k$，从而不超过 $k$。若先把两数相乘再除以最大公约数， $a × b$ 会在真正的最小公倍数仍不超过 $2^{31}-1$ 时溢出，把本不是 $k$ 的段误判为答案。
// 时间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
namespace method1 {
class Solution {
public:
    int subarrayLCM(vector<int>& nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            int a = 1;
            for (int j = i; j < nums.size(); ++j) {
                if (k % nums[j] != 0) {
                    break;
                }
                a = lcm(a, nums[j]);
                ans += a == k;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(n * sqrt(k) * logk)，空间 O(sqrt(k))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-subarrays-with-lcm-equal-to-k.cpp
namespace method2 {
// Time:  O(n * sqrt(k) * logk)
// Space: O(sqrt(k))

// dp
class Solution {
public:
    int subarrayLCM(vector<int>& nums, int k) {
        int result = 0;
        unordered_map<int, int> dp;
        for (const auto& x: nums) {
            unordered_map<int, int> new_dp;
            if (k % x == 0) {
                ++dp[x];
                for (const auto& [l, cnt] : dp) {
                    new_dp[lcm(l, x)] += cnt;
                }
            }
            dp = new_dp;
            result += dp[k];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
