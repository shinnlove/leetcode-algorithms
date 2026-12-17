// LeetCode 2945 · 找到最大非递减数组的长度 / Find Maximum Non-decreasing Array Length · Hard
// 配套笔记  ../LT_2945_二分查找_找到最大非递减数组的长度.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,2]] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1126
// https://leetcode.cn/problems/find-maximum-non-decreasing-array-length/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和与二分更新最后一段
// 每次把一段相邻元素合并为它们的和，最终数组须非递减，求最多段数。 $n ≤ 10^5$，不能枚举所有分割。设 $f[i]$ 为前 $i$ 个元素的最多段数，且最后一段之和应尽量小以便后续衔接；记该最后一段的起点相关信息于 $pre$。 前缀和 $s$ 上，下一段之和至少为上一段之和，故用二分查找最小的 $j$ 满足 $s[j]-s[i] ≥ s[i]-s[pre[i]]$，并允许 $pre$ 取前缀最大以继承更优起点。一次扫描加二分得到 $f[n]$。
// 有前缀和、动态规划及二分定位，每个下标一次 O(log n) 查找，总 O(n log n)，辅助 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
namespace method1 {
class Solution {
public:
    int findMaximumLength(vector<int>& nums) {
        int n = nums.size();
        int f[n + 1];
        int pre[n + 2];
        long long s[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        memset(f, 0, sizeof(f));
        memset(pre, 0, sizeof(pre));
        for (int i = 1; i <= n; ++i) {
            pre[i] = max(pre[i], pre[i - 1]);
            f[i] = f[pre[i]] + 1;
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(s, s + n + 1, s[i] * 2 - s[pre[i]]) - s;
            pre[j] = i;
        }
        return f[n];
    }
};
}

// 解法 2 · 动态规划, 贪心, 前缀和, 单调栈, 双指针
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-maximum-non-decreasing-array-length.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// dp, greedy, prefix sum, mono stack, two pointers
class Solution {
public:
    int findMaximumLength(vector<int>& nums) {
        int dp = 0;
        int64_t prefix = 0;
        vector<vector<int64_t>> stk = {{0, 0, 0}};
        for (int right = 0, left = 0; right < size(nums); ++right) {
            prefix += nums[right];
            for (; left + 1 < size(stk) && stk[left+1][0] <= prefix; ++left);
            const int last = prefix - stk[left][1];
            dp = stk[left][2] + 1;
            while (!empty(stk) && stk.back()[0] >= last + prefix) {
                stk.pop_back();
            }
            stk.push_back({last + prefix, prefix, dp});
            // left 是滚动维护的历史最小值。新候选 static_cast<int>(size(stk) - 1) 不能改进时保留原值。
            left = min(left, static_cast<int>(size(stk) - 1));
        }
        return dp;
    }
};
}

// 解法 3 · 动态规划, 贪心, 前缀和, 二分查找
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-maximum-non-decreasing-array-length.cpp
namespace method3 {
class Solution {
public:
    int findMaximumLength(vector<int>& nums) {
        vector<int64_t> prefix(size(nums) + 1);
        for (int i = 0; i < size(nums); ++i) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        vector<int64_t> dp(size(nums) + 1, numeric_limits<int>::max());
        dp[0] = 0;
        vector<int> prev(size(nums) + 1, -1);
        for (int right = 0, left = -1; right < size(nums); ++right) {
            // left 是滚动维护的历史最大值。新候选 prev[right] 不能改进时保留原值。
            left = max(left, prev[right]);
            dp[right + 1] = dp[left + 1] + 1;
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            const int next_right = distance(cbegin(prefix), lower_bound(cbegin(prefix), cend(prefix), prefix[right + 1] + (prefix[right + 1] - prefix[left + 1]))) - 1;
            prev[next_right] = right;
        }
        return dp.back();
    }
};
}

using Solution = method1::Solution;
