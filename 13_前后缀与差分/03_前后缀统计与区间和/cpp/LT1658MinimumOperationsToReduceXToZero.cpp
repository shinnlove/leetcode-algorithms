// LeetCode 1658 · 将 x 减到 0 的最小操作数 / Minimum Operations to Reduce X to Zero · Medium
// 配套笔记  ../LT_1658_前后缀与差分_将_x_减到_0_的最小操作数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,4,2,3],5] → 2
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #601
// https://leetcode.cn/problems/minimum-operations-to-reduce-x-to-zero/
// 哈希表 + 前缀和、双指针、前缀和 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1658.Minimum%20Operations%20to%20Reduce%20X%20to%20Zero/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-operations-to-reduce-x-to-zero.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 每次只能删左右端点，使删除之和为 $x$ 且次数最少，等价于中间留下和为 $\sum nums-x$ 的最长子数组。 $n$ 达 $10^5$，需要线性查找该子数组。 前缀和哈希：记下和第一次出现的下标，当 $t-s$ 已出现则更新最长长度，答案为 $n$ 减该长度。 根据题目描述，我们需要移除数组 $nums$ 左右两端的元素，使得移除的元素和等于 $x$，且移除的元素个数最少。我们可以将问题转化为：找到数组 $nums$ 中最长的连续子数组，使得子数组的和 $s = \sum_{i=0}^{n} nums[i] - x$。这样，我们就可以将问题转化为求解数组 $nums$ 中和为 $s$ 的最长连续子数组的长度 $mx$，答案即为 $n - mx$。 我们初始化 $mx = -1$，然后使用哈希表 $vis$ 来存储前缀和，键为前缀和，值为前缀和对应的下标。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1658.Minimum%20Operations%20to%20Reduce%20X%20to%20Zero/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums, int x) {
        int s = accumulate(nums.begin(), nums.end(), 0) - x;
        unordered_map<int, int> vis = {{0, -1}};
        int mx = -1, t = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            t += nums[i];
            if (!vis.contains(t)) {
                vis[t] = i;
            }
            if (vis.contains(t - s)) {
                // mx 是滚动维护的历史最大值。新候选 i - vis[t - s] 不能改进时保留原值。
                mx = max(mx, i - vis[t - s]);
            }
        }
        return mx == -1 ? -1 : n - mx;
    }
};
}

// 解法 2 · 双指针
// 方法一用哈希表。元素均为正，前缀和严格递增，可用双指针把窗口和压到 $s$，省掉额外空间。 基于方法一的分析，我们需要求解数组 $nums$ 中和为 $s$ 的最长连续子数组的长度 $mx$。由于数组 $nums$ 中的元素都是正整数，数组的前缀和只会单调递增，因此我们可以使用双指针来求解。 我们初始化指针 $j = 0$，前缀和 $t = 0$，最长连续子数组的长度 $mx = -1$。 遍历数组 $nums$，对于当前元素 $nums[i]$，计算前缀和 $t += nums[i]$，如果 $t > s$，则移动指针 $j$，直到 $t ≤ s$。如果 $t = s$，则更新 $mx = max(mx, i - j + 1)$。 最后，如果 $mx = -1$，则返回 $-1$，否则返回 $n - mx$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1658.Minimum%20Operations%20to%20Reduce%20X%20to%20Zero/README.md
namespace method2 {
class Solution {
public:
    int minOperations(vector<int>& nums, int x) {
        int s = accumulate(nums.begin(), nums.end(), 0) - x;
        int mx = -1, t = 0;
        int n = nums.size();
        for (int i = 0, j = 0; i < n; ++i) {
            t += nums[i];
            while (j <= i && t > s) {
                t -= nums[j++];
            }
            if (t == s) {
                // mx 是滚动维护的历史最大值。新候选 i - j + 1 不能改进时保留原值。
                mx = max(mx, i - j + 1);
            }
        }
        return mx == -1 ? -1 : n - mx;
    }
};
}

// 解法 3 · 前缀和 + 二分查找
// Instead of recalculating prefix sums repeatedly, we precompute them. For each `suffixSum` we consider, we need to find a `prefixSum` that equals `x - suffixSum`. Since prefix sums are sorted in increasing order (all elements are positive), we can use binary search to quickly find if such a prefix exists. This eliminates the inner loop from the brute force approach.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-operations-to-reduce-x-to-zero.md
namespace method3 {
class Solution {
public:
    int minOperations(vector<int>& nums, int x) {
        int n = nums.size();
        vector<int> prefixSum(n + 1, 0);
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        if (x > prefixSum[n]) {
            return -1;
        }

        auto binarySearch = [&](int target, int m) {
            int l = 1, r = m, index = n + 1;
            while (l <= r) {
                int mid = (l + r) / 2;
                if (prefixSum[mid] >= target) {
                    if (prefixSum[mid] == target) {
                        index = mid;
                    }
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            return index;
        };

        int res = binarySearch(x, n);
        int suffixSum = 0;
        for (int i = n - 1; i > 0; i--) {
            suffixSum += nums[i];
            if (suffixSum == x) {
                // res 是滚动维护的历史最小值。新候选 n - i 不能改进时保留原值。
                res = min(res, n - i);
                break;
            }
            if (suffixSum > x) break;
            res = min(res, binarySearch(x - suffixSum, i) + n - i);
        }

        return res == n + 1 ? -1 : res;
    }
};
}

using Solution = method1::Solution;
