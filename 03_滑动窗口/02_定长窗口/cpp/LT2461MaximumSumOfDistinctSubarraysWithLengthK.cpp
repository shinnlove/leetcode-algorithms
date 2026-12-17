// LeetCode 2461 · 长度为 K 子数组中的最大和 / Maximum Sum of Distinct Subarrays With Length K · Medium
// 配套笔记  ../LT_2461_滑动窗口_长度为_K_子数组中的最大和.md
// 固定 k 且元素互异，同时维护和与计数。
// 手算样例 1（参数列表 → 参考结果）  [[1,5,4,2,9,9,9],3] → 15
// 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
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
            // 1. cnt 以 nums[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[nums[i]];
            s += nums[i];
        }
        ll ans = cnt.size() == k ? s : 0;
        for (int i = k; i < n; ++i) {
            ++cnt[nums[i]];
            if (--cnt[nums[i - k]] == 0) {
                cnt.erase(nums[i - k]);
            }
            // 2. 本轮对 s 的贡献是 nums[i] - nums[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i] - nums[i - k];
            if (cnt.size() == k) {
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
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
            // 1. 本轮对 total 的贡献是 nums[right]。手推时保留累加前后的两个值，检查是否多算了一次。
            total += nums[right];
            if (size(lookup) == k) {
                // 2. result 是滚动维护的历史最大值。新候选 total 不能改进时保留原值。
                result = max(result, total);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
