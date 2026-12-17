// LeetCode 1552 · 两球之间的磁力 / Magnetic Force Between Two Balls · Medium
// 配套笔记  ../LT_1552_二分查找_两球之间的磁力.md
// 间距越大越难放满，求最大可行间距。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,7],3] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #498
// https://leetcode.cn/problems/magnetic-force-between-two-balls/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 在篮子上放 $m$ 个球，最大化任意两球间距的最小值。位置坐标达 $10^9$，不能按间距枚举所有放法； $n≤ 10^5$，需要更快的判定。 间距越大能放下的球越少，存在单调性。排序后二分间距 $f$，从左到右贪心：与上一球距离至少为 $f$ 才放入。用「无法放下 $m$ 个」作为二分键，第一个失败的 $f$ 的前驱即为最大可行间距。 我们注意到，任意两球间的最小磁力越大，能够放入的球的数量就越少，这存在着单调性。我们可以使用二分查找，找到最大的最小磁力，使得能够放入的球的数量不小于 $m$。 我们首先对篮子的位置进行排序，然后使用二分查找的方法，定义二分查找的左边界 $l = 1$，右边界 $r = position[n - 1]$，其中 $n$ 为篮子的数量。在每次二分查找的过程中，我们计算取中值 $m = (l + r + 1) / 2$，然后判断是否存在一种放置球的方法，使得能够放入的球的数量不小于 $m$。
// 时间复杂度 O(n log n + n log M)，空间复杂度 O(log n)。其中 n 和 M 分别为篮子的数量和篮子的位置的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
namespace method1 {
class Solution {
public:
    int maxDistance(vector<int>& position, int m) {
        // 1. 先使 position 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(position);
        int l = 1, r = position.back();
        auto count = [&](int f) {
            int prev = position[0];
            int cnt = 1;
            for (int& curr : position) {
                if (curr - prev >= f) {
                    prev = curr;
                    cnt++;
                }
            }
            return cnt;
        };
        while (l < r) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r + 1) >> 1;
            if (count(mid) >= m) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 二分查找、排序、双指针
// 时间 O(sort + nlog (max - min))，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1552.%20Magnetic%20Force%20Between%20Two%20Balls
namespace method2 {
class Solution {
 public:
  int maxDistance(vector<int>& position, int m) {
    // 1. 先把 position 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
    ranges::sort(position);

    int l = 1;
    int r = position.back() - position.front();

    while (l < r) {
      // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
      const int mid = r - (r - l) / 2;
      if (numBalls(position, mid) >= m)  // There're too many balls.
        l = mid;
      else  // There're too few balls.
        r = mid - 1;
    }

    return l;
  }

 private:
  int numBalls(const vector<int>& position, int force) {
    int balls = 0;
    int prevPosition = -force;
    for (const int pos : position)
      if (pos - prevPosition >= force) {
        ++balls;
        prevPosition = pos;
      }
    return balls;
  }
};
}

// 解法 3 · 二分查找、排序
// 时间 O(nlogn + nlogr), r is the range of positions，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/magnetic-force-between-two-balls.cpp
namespace method3 {
// Time:  O(nlogn + nlogr), r is the range of positions
// Space: O(1)

class Solution {
public:
    int maxDistance(vector<int>& position, int m) {
        sort(begin(position), end(position));
        int left = 0, right = position.back() - position.front();
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const auto& mid = left + (right - left) / 2;
            if (!check(position, m, mid)) {
                right = mid - 1;
            } else {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return right;
    }

private:
    bool check(const vector<int>& position, int m, int x) {
        int count = 1, prev = position[0];
        for (int i = 1; i < position.size(); ++i) {
            if (position[i] - prev >= x) {
                ++count;
                prev = position[i];
            }
        }
        return count >= m;
    }
};
}

using Solution = method1::Solution;
