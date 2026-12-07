// LeetCode 2517 · 礼盒的最大甜蜜度 / Maximum Tastiness of Candy Basket · Medium
// 04_二分查找 / 02_答案二分 · 全局 #1841
// https://leetcode.cn/problems/maximum-tastiness-of-candy-basket/
// 贪心 + 二分查找、二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 二分查找
// 礼盒的甜蜜度是所选 $k$ 个价格中任意两两差的最小值，要求该最小值尽量大。枚举子集在 $n≤ 10^5$ 时不可行。 若甜蜜度 $x$ 可达，则更小的值也可达，故对 $x$ 二分。排序后从左到右贪心：与上一所选价格之差至少为 $x$ 就选，能选出 $k$ 个则 $x$ 可行。上界为最大价与最小价之差。
// 时间复杂度 O(n(log n + log M))，空间复杂度 O(log n)。其中 n 是数组 price 的长度；而 M 是数组 price 中的最大值，本题中 M ≤ 10^9。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
namespace method1 {
class Solution {
public:
    int maximumTastiness(vector<int>& price, int k) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(price.begin(), price.end());
        int l = 0, r = price.back() - price[0];
        auto check = [&](int x) -> bool {
            int cnt = 0, pre = -x;
            for (int& cur : price) {
                if (cur - pre >= x) {
                    pre = cur;
                    ++cnt;
                }
            }
            return cnt >= k;
        };
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 二分查找、排序
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(sort + n · (max(price) - min(price)))，空间 O(sort + 1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
namespace method2 {
class Solution {
 public:
  int maximumTastiness(vector<int>& price, int k) {
    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(price);

    int l = 0;
    int r = ranges::max(price) - ranges::min(price) + 1;

    while (l < r) {
      const int m = (l + r) / 2;
      if (numBaskets(price, m) < k)
        r = m;
      else
        l = m + 1;
    }

    return l - 1;
  }

 private:
  // Returns the number of baskets we can pick for m tastiness.
  int numBaskets(const vector<int>& price, int m) {
    int baskets = 0;
    int prevPrice = -m;
    for (const int p : price)
      if (p >= prevPrice + m) {
        prevPrice = p;
        ++baskets;
      }
    return baskets;
  }
};
}

using Solution = method1::Solution;
