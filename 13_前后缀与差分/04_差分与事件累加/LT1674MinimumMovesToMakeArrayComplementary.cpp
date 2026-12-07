// LeetCode 1674 · 使数组互补的最少操作次数 / Minimum Moves to Make Array Complementary · Medium
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #707
// https://leetcode.cn/problems/minimum-moves-to-make-array-complementary/
// 差分数组、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 要把每对 $nums[i]+nums[n-1-i]$ 都变成同一个和 $s$，每次把一个数改到 $[1,limit]$。 $n$ 与 $limit$ 都可达 $10^5$，不能对每个 $s$ 再扫一遍数对。 一对 $(x,y)$（ $x≤ y$）对 $s$ 的代价在若干区间上分别是 $2$、 $1$、 $0$、 $1$、 $2$，用差分数组把这些区间更新叠在 $[2,2·limit]$ 上。 前缀和后取最小即最少修改次数。 假设最终的数组中，数对 $nums[i]$ 和 $nums[n-i-1]$ 的和为 $s$。 我们不妨设 $x$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较小值，设 $y$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较大值。 对于每一对数，我们有以下几种情况： - 如果不需要替换，那么 $x + y = s$。 - 如果替换一次，那么 $x + 1 ≤ s ≤ y + limit$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
namespace method1 {
class Solution {
public:
    int minMoves(vector<int>& nums, int limit) {
        int n = nums.size();
        int d[limit * 2 + 2];
        memset(d, 0, sizeof(d));
        for (int i = 0; i < n / 2; ++i) {
            int x = nums[i], y = nums[n - i - 1];
            if (x > y) {
                swap(x, y);
            }
            d[2] += 2;
            d[x + 1] -= 2;
            d[x + 1] += 1;
            d[x + y] -= 1;
            d[x + y + 1] += 1;
            d[y + limit + 1] -= 1;
            d[y + limit + 1] += 2;
        }
        int ans = n;
        for (int i = 2, s = 0; i <= limit * 2; ++i) {
            s += d[i];
            ans = min(ans, s);
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n + limit)，空间 O(limit)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
namespace method2 {
class Solution {
 public:
  int minMoves(vector<int>& nums, int limit) {
    const int n = nums.size();
    int ans = n;
    // delta[i] := the number of moves needed when target goes from i - 1 to i
    vector<int> delta(limit * 2 + 2);

    for (int i = 0; i < n / 2; ++i) {
      const int a = nums[i];
      const int b = nums[n - 1 - i];
      --delta[min(a, b) + 1];
      --delta[a + b];
      ++delta[a + b + 1];
      ++delta[max(a, b) + limit + 1];
    }

    // Initially, we need `moves` when the target is 2.
    for (int i = 2, moves = n; i <= limit * 2; ++i) {
      moves += delta[i];
      ans = min(ans, moves);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
