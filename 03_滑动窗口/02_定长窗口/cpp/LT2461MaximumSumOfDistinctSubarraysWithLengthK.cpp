// LeetCode 2461 · 长度为 K 子数组中的最大和 / Maximum Sum of Distinct Subarrays With Length K · Medium
// 03_滑动窗口 / 02_定长窗口 · 全局 #425
// https://leetcode.cn/problems/maximum-sum-of-distinct-subarrays-with-length-k/
// 滑动窗口 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2461.Maximum%20Sum%20of%20Distinct%20Subarrays%20With%20Length%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口 + 哈希表
// 定长 $k$ 且元素互异的子数组最大和， $n ≤ 10^5$。滑动窗口维护和与频次表：窗口内不同元素个数等于 $k$ 时更新答案。右端纳入、左端弹出，弹出后次数为 $0$ 则删键。 我们维护一个长度为 $k$ 的滑动窗口，用哈希表 $cnt$ 记录窗口中每个数字出现的次数，用变量 $s$ 记录窗口中所有数字的和。每次滑动窗口，如果窗口中的数字都不重复，那么更新答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2461.Maximum%20Sum%20of%20Distinct%20Subarrays%20With%20Length%20K/README.md
namespace method1 {
class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {
        using ll = long long;
        int n = nums.size();
        unordered_map<int, ll> cnt;
        ll s = 0;
        for (int i = 0; i < k; ++i) {
            ++cnt[nums[i]];
            s += nums[i];
        }
        ll ans = cnt.size() == k ? s : 0;
        for (int i = k; i < n; ++i) {
            ++cnt[nums[i]];
            if (--cnt[nums[i - k]] == 0) {
                cnt.erase(nums[i - k]);
            }
            s += nums[i] - nums[i - k];
            if (cnt.size() == k) {
                ans = max(ans, s);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-of-distinct-subarrays-with-length-k.cpp
namespace method2 {
// Time:  O(n)
// Space: O(k)

// two pointers
class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {
        int64_t result = 0, left = 0, total = 0;
        unordered_set<int> lookup;
        for (int64_t right = 0; right < size(nums); ++right) {
            for (; lookup.count(nums[right]) || size(lookup) == k; ++left) {
                lookup.erase(nums[left]);
                total -= nums[left];
            }
            lookup.emplace(nums[right]);
            total += nums[right];
            if (size(lookup) == k) {
                result = max(result, total);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
