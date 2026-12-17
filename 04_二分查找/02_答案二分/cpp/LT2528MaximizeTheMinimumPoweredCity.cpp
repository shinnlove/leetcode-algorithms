// LeetCode 2528 · 最大化城市的最小电量 / Maximize the Minimum Powered City · Hard
// 配套笔记  ../LT_2528_二分查找_最大化城市的最小电量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,4,5,0],1,2] → 5
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1456
// https://leetcode.cn/problems/maximize-the-minimum-powered-city/
// 二分查找 + 差分数组 + 贪心、二分查找、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2528.Maximize%20the%20Minimum%20Powered%20City/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2528.%20Maximize%20the%20Minimum%20Powered%20City
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 差分数组 + 贪心
// 一座电站覆盖半径 $r$ 内的城市，还可再新建至多 $k$ 座，目标是最大化“供电最少的那座城市”的电量。 $n≤ 10^5$，不能对每个 $k$ 的分配方案搜索。 最小电量对新建数量单调，故二分目标值 $x$。差分数组先算出每座城市的初始供电。检验时从左到右：当前城市不足 $x$ 则把缺口建在能覆盖它的最右侧，使后续城市尽量受益，并用差分数组记录这段增量。缺口超过剩余 $k$ 则 $x$ 不可行。
// 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 为城市数量，而 M 我们固定取 2^{40}。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2528.Maximize%20the%20Minimum%20Powered%20City/README.md
namespace method1 {
class Solution {
public:
    long long maxPower(vector<int>& stations, int r, int k) {
        int n = stations.size();
        long long d[n + 1];
        memset(d, 0, sizeof d);
        for (int i = 0; i < n; ++i) {
            int left = max(0, i - r), right = min(i + r, n - 1);
            d[left] += stations[i];
            d[right + 1] -= stations[i];
        }
        long long s[n + 1];
        s[0] = d[0];
        for (int i = 1; i < n + 1; ++i) {
            s[i] = s[i - 1] + d[i];
        }
        auto check = [&](long long x, int k) {
            memset(d, 0, sizeof d);
            long long t = 0;
            for (int i = 0; i < n; ++i) {
                t += d[i];
                long long dist = x - (s[i] + t);
                if (dist > 0) {
                    if (k < dist) {
                        return false;
                    }
                    k -= dist;
                    int j = min(i + r, n - 1);
                    int left = max(0, j - r), right = min(j + r, n - 1);
                    d[left] += dist;
                    d[right + 1] -= dist;
                    t += dist;
                }
            }
            return true;
        };
        long long left = 0, right = 1e12;
        while (left < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (left + right + 1) >> 1;
            if (check(mid, k)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分查找、双指针
// 时间 O(n(\Sigma ／stations[i]／ + k))，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2528.%20Maximize%20the%20Minimum%20Powered%20City
namespace method2 {
class Solution {
 public:
  long long maxPower(vector<int>& stations, int r, int k) {
    long left = ranges::min(stations);
    long right = accumulate(stations.begin(), stations.end(), 0L) + k + 1;

    while (left < right) {
      // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
      const long mid = (left + right) / 2;
      if (check(stations, r, k, mid))
        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        left = mid + 1;
      else
        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
        right = mid;
    }

    return left - 1;
  }

 private:
  // Returns true if each city can have at least `minPower`.
  bool check(vector<int> stations, int r, int additionalStations,
             long minPower) {
    const int n = stations.size();
    // Initilaize `power` as the 0-th city's power - stations[r].
    long power = accumulate(stations.begin(), stations.begin() + r, 0L);

    for (int i = 0; i < n; ++i) {
      if (i + r < n)
        power += stations[i + r];  // `power` = sum(stations[i - r..i + r]).
      if (power < minPower) {
        const long requiredPower = minPower - power;
        // There're not enough stations to plant.
        if (requiredPower > additionalStations)
          return false;
        // Greedily plant `requiredPower` power stations in the farthest place
        // to cover as many cities as possible.
        stations[min(n - 1, i + r)] += requiredPower;
        additionalStations -= requiredPower;
        power += requiredPower;
      }
      if (i - r >= 0)
        power -= stations[i - r];
    }

    return true;
  }
};
}

using Solution = method1::Solution;
