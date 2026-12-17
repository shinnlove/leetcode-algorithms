// LeetCode 2187 · 完成旅途的最少时间 / Minimum Time to Complete Trips · Medium
// 配套笔记  ../LT_2187_二分查找_完成旅途的最少时间.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],5] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #839
// https://leetcode.cn/problems/minimum-time-to-complete-trips/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 时刻 $t$ 内完成的旅途数为 $\sum ⌊ t/time_i⌋$，该函数对 $t$ 单调，求最小的 $t$ 使得其不小于 $totalTrips$。枚举 $t$ 的上界可达 $min(time)×totalTrips$，线性扫描不可行。 在 $[0,mx)$ 上对「完成趟数」做二分，库函数 $bisect\_left$ 即找到最小可行时刻。 每次判定为对数组的一次线性求和。 我们注意到，如果我们能在 $t$ 时间内至少完成 $totalTrips$ 趟旅途，那么在 $t' > t$ 时间内也能至少完成 $totalTrips$ 趟旅途。因此我们可以使用二分查找的方法来找到最小的 $t$。 我们定义二分查找的左边界 $l = 1$，右边界 $r = min(time) × totalTrips$。每一次二分查找，我们计算中间值 $mid = \frac{l + r}{2}$，然后计算在 $mid$ 时间内能完成的旅途数目。
// 时间复杂度 O(n log(mk))，空间复杂度 O(1)。其中 n 和 k 分别是数组 time 的长度和 totalTrips，而 m 是数组 time 中的最小值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
namespace method1 {
class Solution {
public:
    long long minimumTime(vector<int>& time, int totalTrips) {
        int mi = *min_element(time.begin(), time.end());
        long long left = 1, right = 1LL * mi * totalTrips;
        while (left < right) {
            long long cnt = 0;
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (left + right) >> 1;
            for (int v : time) {
                cnt += mid / v;
            }
            if (cnt >= totalTrips) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分查找、双指针
// 时间 O(nlog (min(time) · totalTrips))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2187.%20Minimum%20Time%20to%20Complete%20Trips
namespace method2 {
class Solution {
 public:
  long long minimumTime(vector<int>& time, int totalTrips) {
    long l = 1;
    long r = static_cast<long>(ranges::min(time)) * totalTrips;

    while (l < r) {
      const long m = (l + r) / 2;
      if (numTrips(time, m) >= totalTrips)
        r = m;
      else
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l;
  }

  long numTrips(const vector<int>& times, long m) {
    return accumulate(times.begin(), times.end(), 0L,
                      [&](long acc, int t) { return acc + m / t; });
  }
};
}

using Solution = method1::Solution;
