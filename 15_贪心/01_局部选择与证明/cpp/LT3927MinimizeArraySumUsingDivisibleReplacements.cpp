// LeetCode 3927 · 可整除替换后的数组最小元素和 / Minimize Array Sum Using Divisible Replacements · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1632
// https://leetcode.cn/problems/minimize-array-sum-using-divisible-replacements/
// 按倍数筛最小可替代值
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按倍数筛最小可替代值
// 从小到大处理实际出现的除数。一个值第一次被覆盖时即得到最小的可用因子。累加时使用 long。
// 时间 O(n + rlogr), r = max(nums)，空间 O(r)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
namespace method1 {
// Time:  O(n + rlogr), r = max(nums)
// Space: O(r)

// number theory
class Solution {
public:
    long long minArraySum(vector<int>& nums) {
        const auto& mx = ranges::max(nums);        
        vector<int> lookup(mx + 1);
        for (const auto& x : nums) {
            lookup[x] = x;
        }
        for (int i = 1; i <= mx; ++i) {
            if (!lookup[i]) {
                continue;
            }
            for (int j = i + i; j <= mx; j += i) {
                if (lookup[j] == j) {
                    lookup[j] = i;
                }
            }
        }
        int64_t result = 0;
        for (const auto& x : nums) {
            result += lookup[x];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
