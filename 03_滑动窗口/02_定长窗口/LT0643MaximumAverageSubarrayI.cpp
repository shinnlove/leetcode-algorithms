// LeetCode 643 · 子数组最大平均数 I / Maximum Average Subarray I · Easy
// 03_滑动窗口 / 02_定长窗口 · 全局 #146
// https://leetcode.cn/problems/maximum-average-subarray-i/
// 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 定长 $k$ 子数组的最大平均值等价于最大和。每次重算窗口是 $O(nk)$， $n$ 可达 $10^5$。 维护长度为 $k$ 的滑动和，右端加入、左端减去，记录最大和再除以 $k$。 我们维护一个长度为 $k$ 的滑动窗口，每次计算窗口内的和 $s$，取最大的和 $s$ 作为答案。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
namespace method1 {
class Solution {
public:
    double findMaxAverage(vector<int>& nums, int k) {
        int s = accumulate(nums.begin(), nums.begin() + k, 0);
        int ans = s;
        for (int i = k; i < nums.size(); ++i) {
            s += nums[i] - nums[i - k];
            ans = max(ans, s);
        }
        return static_cast<double>(ans) / k;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return result / k` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-average-subarray-i.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    double findMaxAverage(vector<int>& nums, int k) {
        double sum = 0;
        for (int i = 0; i < k; ++i) {
            sum += nums[i];
        }
        double result = sum;
        for (int i = k; i < nums.size(); ++i) {
            sum += nums[i] - nums[i-k];
            result = max(result, sum);
        }
        return result / k;
    }
};
}

using Solution = method1::Solution;
