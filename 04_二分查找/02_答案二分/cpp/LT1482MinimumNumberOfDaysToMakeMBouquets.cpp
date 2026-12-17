// LeetCode 1482 · 制作 m 束花所需的最少天数 / Minimum Number of Days to Make m Bouquets · Medium
// 配套笔记  ../LT_1482_二分查找_制作_m_束花所需的最少天数.md
// 时间越晚可制作花束越多。
// 手算样例 1（参数列表 → 参考结果）  [[1,10,3,10,2],3,1] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #332
// https://leetcode.cn/problems/minimum-number-of-days-to-make-m-bouquets/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1482.Minimum%20Number%20of%20Days%20to%20Make%20m%20Bouquets/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 天数越大越容易凑齐 $m$ 束，具有单调性。 $n≤ 10^5$、 $bloomDay_i≤ 10^9$，对天数二分。判定时从左到右数连续已开且长度为 $k$ 的段数是否至少 $m$。找不到则返回 $-1$。 根据题目描述，如果一个天数 $t$ 可以满足制作 $m$ 束花，那么对任意 $t' > t$，也一定可以满足制作 $m$ 束花。因此，我们可以使用二分查找的方法找到最小的满足制作 $m$ 束花的天数。 我们记花园中最大的开花天数为 $mx$，接下来，我们定义二分查找的左边界 $l = 1$，右边界 $r = mx + 1$。 然后，我们进行二分查找，对于每一个中间值 $mid = \frac{l + r}{2}$，我们判断是否可以制作 $m$ 束花。如果可以，我们将右边界 $r$ 更新为 $mid$，否则，我们将左边界 $l$ 更新为 $mid + 1$。 最终，当 $l = r$ 时，结束二分查找。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别为花园中的花的数量和最大的开花天数，本题中 M ≤ 10^9。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1482.Minimum%20Number%20of%20Days%20to%20Make%20m%20Bouquets/README.md
namespace method1 {
class Solution {
public:
    int minDays(vector<int>& bloomDay, int m, int k) {
        int mx = ranges::max(bloomDay);
        int l = 1, r = mx + 1;
        auto check = [&](int days) {
            int cnt = 0, cur = 0;
            for (int x : bloomDay) {
                cur = x <= days ? cur + 1 : 0;
                if (cur == k) {
                    cnt++;
                    cur = 0;
                }
            }
            return cnt >= m;
        };
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            if (check(mid)) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
            }
        }
        return l > mx ? -1 : l;
    }
};
}

// 解法 2 · 二分查找、双指针
// 时间 O(nlog (max(bloomDay)))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1482.%20Minimum%20Number%20of%20Days%20to%20Make%20m%20Bouquets
namespace method2 {
class Solution {
 public:
  int minDays(vector<int>& bloomDay, int m, int k) {
    if (bloomDay.size() < static_cast<long>(m) * k)
      return -1;

    int l = ranges::min(bloomDay);
    int r = ranges::max(bloomDay);

    while (l < r) {
      // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
      const int mid = (l + r) / 2;
      if (getBouquetCount(bloomDay, k, mid) >= m)
        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
        r = mid;
      else
        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = mid + 1;
    }

    return l;
  }

 private:
  // Returns the number of bouquets (k flowers needed) can be made after the
  // `waitingDays`..
  int getBouquetCount(const vector<int>& bloomDay, int k, int waitingDays) {
    int bouquetCount = 0;
    int requiredFlowers = k;
    for (const int day : bloomDay)
      if (day > waitingDays) {
        // Reset `requiredFlowers` since there was not enough adjacent flowers.
        requiredFlowers = k;
      } else if (--requiredFlowers == 0) {
        // Use k adjacent flowers to make a bouquet.
        ++bouquetCount;
        requiredFlowers = k;
      }
    return bouquetCount;
  }
};
}

using Solution = method1::Solution;
