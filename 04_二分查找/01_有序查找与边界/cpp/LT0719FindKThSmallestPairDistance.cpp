// LeetCode 719 · 找出第 K 小的数对距离 / Find K-th Smallest Pair Distance · Hard
// 配套笔记  ../LT_0719_二分查找_找出第_K_小的数对距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,1],1] → 0
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1167
// https://leetcode.cn/problems/find-k-th-smallest-pair-distance/
// 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 数对距离的第 $k$ 小。 $n≤ 10^4$，枚举全部 $O(n^2)$ 对再排序超出限制。距离取值在 $[0, max-min]$，具有单调性：不大于 $d$ 的对数随 $d$ 增大而不减。 因此可以对距离二分，判定「有多少对数对距离 $≤ d$」。数组排序后，对每个右端点 $b$，左端最小合法值是 $b-d$，用二分找到下界即可在 $O(n log n)$ 内数完。 在 $[0, nums[-1]-nums[0]]$ 上二分最小的 $d$ 使得计数 $≥ k$，即为第 $k$ 小距离。
// 时间复杂度 O(n log n log m)。其中 n 表示 nums 的长度， m 表示 nums 中两个数的最大差值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
namespace method1 {
class Solution {
public:
    int smallestDistancePair(vector<int>& nums, int k) {
        // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        int left = 0, right = nums.back() - nums.front();
        while (left < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) >> 1;
            if (count(mid, k, nums) >= k)
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }

    int count(int dist, int k, vector<int>& nums) {
        int cnt = 0;
        for (int i = 0; i < nums.size(); ++i) {
            int target = nums[i] - dist;
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(nums.begin(), nums.end(), target) - nums.begin();
            cnt += i - j;
        }
        return cnt;
    }
};
}

// 解法 2 · 二分查找、排序
// 与首解相比，省去二分定位、字符排序键。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(sort) + O(nlog (max(nums) - min(nums)))，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/719.%20Find%20K-th%20Smallest%20Pair%20Distance
namespace method2 {
class Solution {
 public:
  int smallestDistancePair(vector<int>& nums, int k) {
    // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(nums);

    int l = 0;
    int r = nums.back() - nums.front();

    while (l < r) {
      const int m = (l + r) / 2;
      if (numPairDistancesNoGreaterThan(nums, m) >= k)
        r = m;
      else
        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l;
  }

 private:
  int numPairDistancesNoGreaterThan(const vector<int>& nums, int m) {
    int count = 0;
    int j = 1;
    // For each index i, find the first index j s.t. nums[j] > nums[i] + m,
    // so numPairDistancesNoGreaterThan for the index i will be j - i - 1.
    for (int i = 0; i < nums.size(); ++i) {
      while (j < nums.size() && nums[j] <= nums[i] + m)
        ++j;
      // 3. 本轮对 count 的贡献是 j - i - 1。手推时保留累加前后的两个值，检查是否多算了一次。
      count += j - i - 1;
    }
    return count;
  }
};
}

using Solution = method1::Solution;
