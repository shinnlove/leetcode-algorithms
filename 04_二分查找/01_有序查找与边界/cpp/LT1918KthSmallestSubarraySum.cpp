// LeetCode 1918 · 第 K 小的子数组和 / Kth Smallest Subarray Sum · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #1687
// https://leetcode.cn/problems/kth-smallest-subarray-sum/
// 二分查找 + 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 双指针
// 子数组有 $O(n^2)$ 个，全部求出再选第 $k$ 小在 $n≤ 2× 10^4$ 时空间与时间都紧张。元素均为正，子数组和具有单调性。 和不超过 $s$ 的子数组个数随 $s$ 不减。二分 $s$，用双指针在线性时间内统计个数，与 $k$ 比较以收缩区间。 左端取数组最小值、右端取总和，二分结束后左界即为第 $k$ 小和。
// 时间复杂度 O(n log S)，空间复杂度 O(1)。其中 n 为数组 nums 的长度，而 S 为数组 nums 中所有元素之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
namespace method1 {
class Solution {
public:
    int kthSmallestSubarraySum(vector<int>& nums, int k) {
        int l = 1 << 30, r = 0;
        for (int& x : nums) {
            l = min(l, x);
            r += x;
        }
        auto f = [&](int s) {
            int cnt = 0, t = 0;
            for (int i = 0, j = 0; i < nums.size(); ++i) {
                t += nums[i];
                while (t > s) {
                    t -= nums[j++];
                }
                cnt += i - j + 1;
            }
            return cnt;
        };
        while (l < r) {
            int mid = (l + r) >> 1;
            if (f(mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 二分查找
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(nlog \Sigma ／nums[i]／)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1918.%20Kth%20Smallest%20Subarray%20Sum
namespace method2 {
class Solution {
 public:
  int kthSmallestSubarraySum(vector<int>& nums, int k) {
    int l = 0;
    int r = accumulate(nums.begin(), nums.end(), 0);

    while (l < r) {
      const int m = (l + r) / 2;
      if (numSubarrayLessThan(nums, m) >= k)
        r = m;
      else
        l = m + 1;
    }

    return l;
  }

 private:
  int numSubarrayLessThan(const vector<int>& nums, int m) {
    int res = 0;
    int sum = 0;
    for (int l = 0, r = 0; r < nums.size(); ++r) {
      sum += nums[r];
      while (sum > m)
        sum -= nums[l++];
      res += r - l + 1;
    }
    return res;
  }
};
}

using Solution = method1::Solution;
