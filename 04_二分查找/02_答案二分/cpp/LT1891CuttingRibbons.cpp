// LeetCode 1891 · 割绳子 / Cutting Ribbons · Medium
// 配套笔记  ../LT_1891_二分查找_割绳子.md
// 手算样例 1（参数列表 → 参考结果）  [[9,7,5],3] → 5
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #992
// https://leetcode.cn/problems/cutting-ribbons/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 绳子只能切短，求能得到至少 $k$ 段的最大等长。长度越大段数越少，具有单调性。 对长度在 $[0,max ribbons]$ 上二分：统计 $\sum ⌊ x/mid⌋$ 是否不少于 $k$。可行则尝试更长，否则缩短。 我们发现，如果我们能够得到长度为 $x$ 的 $k$ 根绳子，那么我们一定能够得到长度为 $x - 1$ 的 $k$ 根绳子，这存在着单调性。因此，我们可以使用二分查找的方法，找到最大的长度 $x$，使得我们能够得到长度为 $x$ 的 $k$ 根绳子。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别为绳子的数量和绳子的最大长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
namespace method1 {
class Solution {
public:
    int maxLength(vector<int>& ribbons, int k) {
        int left = 0, right = *max_element(ribbons.begin(), ribbons.end());
        while (left < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right + 1) >> 1;
            int cnt = 0;
            for (int ribbon : ribbons) {
                cnt += ribbon / mid;
            }
            if (cnt >= k) {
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
// 时间 O(nlog(max - min))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1891.%20Cutting%20Ribbons
namespace method2 {
class Solution {
 public:
  int maxLength(vector<int>& ribbons, int k) {
    int l = 1;
    int r = accumulate(ribbons.begin(), ribbons.end(), 0L) / k + 1;

    while (l < r) {
      const int m = (l + r) / 2;
      if (!isCutPossible(ribbons, m, k))
        r = m;
      else
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l - 1;
  }

 private:
  bool isCutPossible(const vector<int>& ribbons, int length, int k) {
    int count = 0;
    for (const int ribbon : ribbons)
      count += ribbon / length;
    return count >= k;
  }
};
}

using Solution = method1::Solution;
