// LeetCode 2448 · 使数组相等的最小开销 / Minimum Cost to Make Array Equal · Hard
// 配套笔记  ../LT_2448_前后缀与差分_使数组相等的最小开销.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,5,2],[2,3,1,14]] → 8
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1380
// https://leetcode.cn/problems/minimum-cost-to-make-array-equal/
// 前缀和 + 排序 + 枚举、排序 + 中位数、二分查找、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 排序 + 枚举
// 把所有数变成同一 $x$ 的代价是 $\sum |a_i-x|b_i$， $n ≤ 10^5$ 不能对每个可能 $x$ 暴力。按 $a$ 排序后，代价由左右加权和组成，可用 $a_i b_i$ 与 $b_i$ 的前缀和在枚举 $x=a_i$ 时 $O(1)$ 求出。 最优 $x$ 必取某个 $a_i$（分段线性），故枚举排序后的每个位置取最小代价。
// 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    long long minCost(vector<int>& nums, vector<int>& cost) {
        int n = nums.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {nums[i], cost[i]};
        // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        vector<ll> f(n + 1), g(n + 1);
        for (int i = 1; i <= n; ++i) {
            auto [a, b] = arr[i - 1];
            f[i] = f[i - 1] + 1ll * a * b;
            g[i] = g[i - 1] + b;
        }
        ll ans = 1e18;
        for (int i = 1; i <= n; ++i) {
            auto [a, _] = arr[i - 1];
            ll l = 1ll * a * g[i - 1] - f[i - 1];
            ll r = f[n] - f[i] - 1ll * a * (g[n] - g[i]);
            // 2. ans 是滚动维护的历史最小值。新候选 l + r 不能改进时保留原值。
            ans = min(ans, l + r);
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 中位数
// 方法一枚举了每个 $a_i$ 作为目标。将 $b_i$ 视为 $a_i$ 的出现次数后，加权中位数即为最优目标，只需找到前缀权超过一半的那个 $a$，再算一次总代价。
// 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
namespace method2 {
using ll = long long;

class Solution {
public:
    long long minCost(vector<int>& nums, vector<int>& cost) {
        int n = nums.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {nums[i], cost[i]};
        // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        ll mid = accumulate(cost.begin(), cost.end(), 0ll) / 2;
        ll s = 0, ans = 0;
        for (auto [x, c] : arr) {
            // 2. 本轮对 s 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
            s += c;
            if (s > mid) {
                for (auto [v, d] : arr) {
                    ans += 1ll * abs(v - x) * d;
                }
                break;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 二分查找、双指针
// 时间 O(nlog (max(nums) - min(nums)))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
namespace method3 {
class Solution {
 public:
  long long minCost(vector<int>& nums, vector<int>& cost) {
    long ans = 0;
    int l = ranges::min(nums);
    int r = ranges::max(nums);

    // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
    while (l < r) {
      const int m = (l + r) / 2;
      const long cost1 = getCost(nums, cost, m);
      const long cost2 = getCost(nums, cost, m + 1);
      ans = min(cost1, cost2);
      if (cost1 < cost2)
        r = m;
      else
        l = m + 1;
    }

    return ans;
  }

 private:
  long getCost(const vector<int>& nums, const vector<int>& cost, int target) {
    long res = 0;
    for (int i = 0; i < nums.size(); ++i)
      res += static_cast<long>(abs(nums[i] - target)) * cost[i];
    return res;
  }
};
}

using Solution = method1::Solution;
