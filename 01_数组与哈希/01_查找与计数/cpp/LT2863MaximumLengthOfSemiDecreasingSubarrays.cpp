// LeetCode 2863 · 最长半递减子数组的长度 / Maximum Length of Semi-Decreasing Subarrays · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1743
// https://leetcode.cn/problems/maximum-length-of-semi-decreasing-subarrays/
// 哈希表 + 排序、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 半递减子数组要求左端大于右端，等价于最长的逆序端点对。按值从大到小扫描，维护此前出现过的最小下标 $k$，当前值的最右下标与 $k$ 即可构成候选长度。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
namespace method1 {
class Solution {
public:
    int maxSubarrayLength(vector<int>& nums) {
        map<int, vector<int>, greater<int>> d;
        for (int i = 0; i < nums.size(); ++i) {
            d[nums[i]].push_back(i);
        }
        int ans = 0, k = 1 << 30;
        for (auto& [_, idx] : d) {
            ans = max(ans, idx.back() - k + 1);
            k = min(k, idx[0]);
        }
        return ans;
    }
};
}

// 解法 2 · 栈
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
namespace method2 {
class Solution {
 public:
  int maxSubarrayLength(vector<int>& nums) {
    int ans = 0;
    stack<int> stack;

    for (int i = nums.size() - 1; i >= 0; --i)
      // If nums[stack.top()] <= nums[i], stack.top() is better than i.
      // So, no need to push it.
      if (stack.empty() || nums[stack.top()] > nums[i])
        stack.push(i);

    for (int i = 0; i < nums.size(); ++i)
      while (!stack.empty() && nums[i] > nums[stack.top()])
        ans = max(ans, stack.top() - i + 1), stack.pop();

    return ans;
  }
};
}

// 解法 3 · 排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-length-of-semi-decreasing-subarrays.cpp
namespace method3 {
class Solution {
public:
    int maxSubarrayLength(vector<int>& nums) {
        vector<int> idxs(size(nums));
        iota(begin(idxs), end(idxs), 0);
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(rbegin(idxs), rend(idxs), [&](const auto& a, const auto& b) { return nums[a] < nums[b]; });
        int result = 0;
        for (int left = 0; left < size(nums); ++left) {
            while (!empty(idxs) && nums[idxs.back()] < nums[left]) {
                result = max(result, idxs.back() - left + 1); idxs.pop_back();
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
