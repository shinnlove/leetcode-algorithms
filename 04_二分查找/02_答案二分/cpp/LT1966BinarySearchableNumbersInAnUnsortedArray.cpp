// LeetCode 1966 · 未排序数组中的可被二分查找的数 / Binary Searchable Numbers in an Unsorted Array · Medium
// 配套笔记  ../LT_1966_二分查找_未排序数组中的可被二分查找的数.md
// 手算样例 1（参数列表 → 参考结果）  [[7]] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1740
// https://leetcode.cn/problems/binary-searchable-numbers-in-an-unsorted-array/
// 维护前缀最大值和后缀最小值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1966.Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护前缀最大值和后缀最小值
// 二分每次丢弃中点一侧。一个值能被搜到，必须大于左侧所有值且小于右侧所有值，否则错误的一半可能被丢掉。 从左维护前缀最大，从右维护后缀最小，两遍标记不满足者，最后统计仍合法的个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1966.Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array/README.md
namespace method1 {
class Solution {
public:
    int binarySearchableNumbers(vector<int>& nums) {
        int n = nums.size();
        vector<int> ok(n, 1);
        int mx = -1000000, mi = 1000000;
        for (int i = 0; i < n; ++i) {
            if (nums[i] < mx) {
                ok[i] = 0;
            }
            // 1. mx 是滚动维护的历史最大值。新候选 nums[i] 不能改进时保留原值。
            mx = max(mx, nums[i]);
        }
        int ans = 0;
        for (int i = n - 1; i >= 0; --i) {
            if (nums[i] > mi) {
                ok[i] = 0;
            }
            // 2. mi 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
            mi = min(mi, nums[i]);
            ans += ok[i];
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1966.%20Binary%20Searchable%20Numbers%20in%20an%20Unsorted%20Array
namespace method2 {
class Solution {
 public:
  int binarySearchableNumbers(vector<int>& nums) {
    const int n = nums.size();
    int ans = 0;
    // prefixMaxs[i] := max(nums[0..i))
    vector<int> prefixMaxs(n);
    // suffixMins[i] := min(nums[i + 1..n))
    vector<int> suffixMins(n);

    // Fill in `prefixMaxs`.
    prefixMaxs[0] = INT_MIN;
    for (int i = 1; i < n; ++i)
      prefixMaxs[i] = max(prefixMaxs[i - 1], nums[i - 1]);

    // Fill in `suffixMins`.
    suffixMins[n - 1] = INT_MAX;
    for (int i = n - 2; i >= 0; --i)
      suffixMins[i] = min(suffixMins[i + 1], nums[i + 1]);

    for (int i = 0; i < n; ++i)
      if (prefixMaxs[i] < nums[i] && nums[i] < suffixMins[i])
        ++ans;

    return ans;
  }
};
}

// 解法 3 · 二分查找、哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-searchable-numbers-in-an-unsorted-array.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int binarySearchableNumbers(vector<int>& nums) {
        vector<int> right(size(nums) + 1, numeric_limits<int>::max());
        for (int i = size(nums); i >= 1; --i) {
            right[i - 1] = min(right[i], nums[i - 1]);
        }
        unordered_set<int> result;
        int left = numeric_limits<int>::min();
        for (int i = 0; i < size(nums); ++i) {
            if (left <= nums[i] && nums[i] <= right[i + 1]) {
                result.emplace(nums[i]);
            }
            // left 是滚动维护的历史最大值。新候选 nums[i] 不能改进时保留原值。
            left = max(left, nums[i]);
        }
        return size(result);
    }
};
}

using Solution = method1::Solution;
