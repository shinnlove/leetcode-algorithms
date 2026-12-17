// LeetCode 1508 · 子数组和排序后的区间和 / Range Sum of Sorted Subarray Sums · Medium
// 配套笔记  ../LT_1508_二分查找_子数组和排序后的区间和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],4,1,5] → 13
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1737
// https://leetcode.cn/problems/range-sum-of-sorted-subarray-sums/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 需要把所有子数组和排序后，求第 $left$ 到第 $right$ 项之和。子数组有 $O(n^2)$ 个， $n≤ 10^3$，若再对每个询问区间重新求和会重复劳动，但本题只询问一次。 枚举左端点并维护向右延伸的前缀和，即可在 $O(n^2)$ 内列出全部子数组和；排序后对指定闭区间求和并对 $10^9+7$ 取模。 $n^2log n$ 的量级可以接受。
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 为题目给定的数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
namespace method1 {
class Solution {
public:
    int rangeSum(vector<int>& nums, int n, int left, int right) {
        int arr[n * (n + 1) / 2];
        for (int i = 0, k = 0; i < n; ++i) {
            int s = 0;
            for (int j = i; j < n; ++j) {
                // 1. 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[j];
                arr[k++] = s;
            }
        }
        // 2. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        sort(arr, arr + n * (n + 1) / 2);
        int ans = 0;
        const int mod = 1e9 + 7;
        for (int i = left - 1; i < right; ++i) {
            ans = (ans + arr[i]) % mod;
        }
        return ans;
    }
};
}

// 解法 2 · 堆、二分查找、前缀和
// 时间 O(nlog(sum(nums)))，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/range-sum-of-sorted-subarray-sums.cpp
namespace method2 {
// Time:  O(nlog(sum(nums)))
// Space: O(n)

// binary search + sliding window solution
class Solution {
public:
    int rangeSum(vector<int>& nums, int n, int left, int right) {
        static const int MOD = 1e9 + 7;
        vector<uint64_t> prefix(cbegin(nums), cend(nums));
        for (uint64_t i = 0; i + 1 < nums.size(); ++i) {
            prefix[i + 1] += prefix[i];
        }
        const uint64_t min = *min_element(cbegin(nums), cend(nums));
        const uint64_t& max = accumulate(cbegin(nums), cend(nums), 0ull);
        return (sumLessOrEqualTo(prefix, nums, min, max, right) -
                sumLessOrEqualTo(prefix, nums, min, max, left - 1)) % MOD;
    }
    
private:
    uint64_t sumLessOrEqualTo(const vector<uint64_t>& prefix,
                              const vector<int>& nums,
                              uint64_t left, uint64_t right,
                              uint64_t target) {
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const auto mid = left + (right - left) / 2;
            if (countUntil(nums, mid) >= target) {
                right = mid - 1;
            } else {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return sumUntil(nums, prefix, left) - left * (countUntil(nums, left) - target);
    }
    
    uint64_t countUntil(const vector<int>& nums,
                        uint64_t target) {
        uint64_t result = 0, curr = 0;
        for (int left = 0, right = 0; right < nums.size(); ++right) {
            curr += nums[right];
            for (; curr > target; ++left) {
                curr -= nums[left];
            }
            result += right - left + 1;
        }
        return result;
    }
    
    uint64_t sumUntil(const vector<int>& nums,
                      const vector<uint64_t>& prefix,
                      uint64_t target) {
        uint64_t result = 0, curr = 0, total = 0;
        for (int left = 0, right = 0; right < nums.size(); ++right) {
            curr += nums[right];
            total += nums[right] * (right - left + 1);
            for (; curr > target; ++left) {
                curr -= nums[left];
                total -= prefix[right] - (left - 1 >= 0 ? prefix[left - 1] : 0);
            }
            result += total;
        }
        return result;
    }
};
}

// 解法 3 · 堆 solution
// 时间 O(rlogr), worst: O(n^2 * logn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/range-sum-of-sorted-subarray-sums.cpp
namespace method3 {
class Solution {
public:
    int rangeSum(vector<int>& nums, int n, int left, int right) {
        static const int MOD = 1e9 + 7;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
        for (int i = 0; i < n; ++i) {
            min_heap.emplace(nums[i], i + 1);
        }
        int result = 0;
        for (int i = 1; i <= right; ++i) {
            auto [total, j] = min_heap.top(); min_heap.pop();
            if (i >= left) {
                result = (result + total) % MOD;
            }
            if (j + 1 <= n) {
                min_heap.emplace(total + nums[j], j + 1);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
