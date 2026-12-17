// LeetCode 774 · 最小化去加油站的最大距离 / Minimize Max Distance to Gas Station · Hard
// 配套笔记  ../LT_0774_二分查找_最小化去加油站的最大距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10],9] → 0.5
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1570
// https://leetcode.cn/problems/minimize-max-distance-to-gas-station/
// 二分查找（浮点数二分）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0774.Minimize%20Max%20Distance%20to%20Gas%20Station/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找（浮点数二分）
// 在已有站之间插入至多 $k$ 个新站，最小化相邻站的最大间距。 $k$ 可达 $10^6$，不能枚举每段插几个。 答案关于「最大间距 $x$」单调：间距越小需要的插入越多。一段长 $d$ 需要 $⌊ d/x⌋$ 个新站才能把间距压到 $x$ 以下。 对 $x$ 做浮点二分，判定插入总数是否 $≤ k$。精度 $10^{-6}$。
// 时间复杂度 O(n log M)。其中 n 为加油站的数量；而 M 为答案的范围，即 10^8 除以答案的精度 10^{-6}。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0774.Minimize%20Max%20Distance%20to%20Gas%20Station/README.md
namespace method1 {
class Solution {
public:
    double minmaxGasDist(vector<int>& stations, int k) {
        double left = 0, right = 1e8;
        auto check = [&](double x) {
            int s = 0;
            for (int i = 0; i < stations.size() - 1; ++i) {
                s += (int) ((stations[i + 1] - stations[i]) / x);
            }
            return s <= k;
        };
        while (right - left > 1e-6) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            double mid = (left + right) / 2.0;
            if (check(mid)) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            } else {
                left = mid;
            }
        }
        return left;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(nlog \frac{max - min}{10^{-6}})，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/774.%20Minimize%20Max%20Distance%20to%20Gas%20Station
namespace method2 {
class Solution {
 public:
  double minmaxGasDist(vector<int>& stations, int k) {
    constexpr double kErr = 1e-6;
    double l = 0;
    double r = stations.back() - stations[0];

    while (r - l > kErr) {
      const double m = (l + r) / 2;
      if (check(stations, k, m))
        r = m;
      else
        l = m;
    }

    return l;
  }

 private:
  // Returns true if can use <= k gas stations to ensure that each adjacent
  // distance between gas stations <= m.
  bool check(const vector<int>& stations, int k, double m) {
    for (int i = 1; i < stations.size(); ++i) {
      const int diff = stations[i] - stations[i - 1];
      // 边界自测  令 diff 恰好等于 m，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (diff > m) {
        k -= ceil(diff / m) - 1;
        if (k < 0)
          return false;
      }
    }
    return true;
  };
};
}

using Solution = method1::Solution;
