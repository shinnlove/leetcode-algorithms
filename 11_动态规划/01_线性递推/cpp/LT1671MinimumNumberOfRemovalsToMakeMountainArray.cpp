// LeetCode 1671 · 得到山形数组的最少删除次数 / Minimum Number of Removals to Make Mountain Array · Hard
// 配套笔记  ../LT_1671_动态规划_得到山形数组的最少删除次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,1]] → 0
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1829
// https://leetcode.cn/problems/minimum-number-of-removals-to-make-mountain-array/
// 动态规划、动态规划、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 山形数组在峰两侧严格升降。删最少元素等于留下最长山形子序列。 $n ≤ 1000$，可对每个峰算左侧 LIS 与右侧 LDS。 $left[i]$、 $right[i]$ 分别为以 $i$ 结尾的最长上升、以 $i$ 开头的最长下降；峰须满足两者都大于 $1$。 最少删除为 $n-max(left[i]+right[i]-1)$。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
namespace method1 {
class Solution {
public:
    int minimumMountainRemovals(vector<int>& nums) {
        int n = nums.size();
        vector<int> left(n, 1), right(n, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (nums[i] > nums[j]) {
                    left[i] = max(left[i], left[j] + 1);
                }
            }
        }
        for (int i = n - 2; i >= 0; --i) {
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                if (nums[i] > nums[j]) {
                    right[i] = max(right[i], right[j] + 1);
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (left[i] > 1 && right[i] > 1) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, left[i] + right[i] - 1);
            }
        }
        return n - ans;
    }
};
}

// 解法 2 · 动态规划、二分查找
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
namespace method2 {
class Solution {
 public:
  int minimumMountainRemovals(vector<int>& nums) {
    const vector<int> l = lengthOfLIS(nums);
    const vector<int> r = reversed(lengthOfLIS(reversed(nums)));
    int maxMountainSeq = 0;

    for (int i = 0; i < nums.size(); ++i)
      if (l[i] > 1 && r[i] > 1)
        // maxMountainSeq 是滚动维护的历史最大值。新候选 l[i] + r[i] - 1 不能改进时保留原值。
        maxMountainSeq = max(maxMountainSeq, l[i] + r[i] - 1);

    return nums.size() - maxMountainSeq;
  }

 private:
  // Similar to 300. Longest Increasing Subsequence
  vector<int> lengthOfLIS(vector<int> nums) {
    // tails[i] := the minimum tail of all the increasing subsequences having
    // length i + 1
    vector<int> tails;
    // dp[i] := the length of LIS ending in nums[i]
    vector<int> dp;
    for (const int num : nums) {
      if (tails.empty() || num > tails.back())
        tails.push_back(num);
      else
        tails[firstGreaterEqual(tails, num)] = num;
      dp.push_back(tails.size());
    }
    return dp;
  }

  int firstGreaterEqual(const vector<int>& arr, int target) {
    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return ranges::lower_bound(arr, target) - arr.begin();
  }

  vector<int> reversed(const vector<int>& nums) {
    return {nums.rbegin(), nums.rend()};
  }
};
}

// 解法 3 · 二分查找
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-removals-to-make-mountain-array.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    int minimumMountainRemovals(vector<int>& nums) {
        vector<int> left_lis_len(size(nums));
        vector<int> lis;
        for (int i = 0; i + 1 < size(nums); ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = lower_bound(begin(lis), end(lis), nums[i]);
            left_lis_len[i] = distance(begin(lis), it);
            if (it == end(lis)) {
                lis.emplace_back(nums[i]);
            } else {
                *it = nums[i];
            }
        }
        lis.clear();
        int max_len = 0;
        for (int i = size(nums) - 1; i > 0; --i) {
            // 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            auto it = lower_bound(begin(lis), end(lis), nums[i]);
            max_len = max(max_len, left_lis_len[i] + int(distance(begin(lis), it)));
            if (it == end(lis)) {
                lis.emplace_back(nums[i]);
            } else {
                *it = nums[i];
            }
        }
        return size(nums) - (1 + max_len);
    }
};
}

using Solution = method1::Solution;
