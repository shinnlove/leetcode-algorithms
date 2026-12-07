// LeetCode 363 · 矩形区域不超过 K 的最大数值和 / Max Sum of Rectangle No Larger Than K · Hard
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1386
// https://leetcode.cn/problems/max-sum-of-rectangle-no-larger-than-k/
// 枚举边界 + 有序集合、二分查找、前缀和、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举边界 + 有序集合
// 子矩形和不超过 $k$ 的最大值。枚举四边界为 $O(m^2n^2)$。固定上下边界后，每列压缩成一维，问题化为和 $≤ k$ 的最大子段和。 有序集合维护前缀：对当前和 $s$ 查找最小的 $t≥ s-k$，则 $s-t$ 不超过 $k$ 且尽量大。上下边界枚举 $O(m^2)$，一维 $O(n log n)$。
// 时间复杂度 O(m^2n log n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
namespace method1 {
class Solution {
public:
    int maxSumSubmatrix(vector<vector<int>>& matrix, int k) {
        int m = matrix.size(), n = matrix[0].size();
        const int inf = 1 << 30;
        int ans = -inf;
        for (int i = 0; i < m; ++i) {
            vector<int> nums(n);
            for (int j = i; j < m; ++j) {
                for (int h = 0; h < n; ++h) {
                    nums[h] += matrix[j][h];
                }
                set<int> ts;
                int s = 0;
                ts.insert(0);
                for (int x : nums) {
                    s += x;
                    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                    auto it = ts.lower_bound(s - k);
                    if (it != ts.end()) {
                        ans = max(ans, s - *it);
                    }
                    ts.insert(s);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找、前缀和、有序集合
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。
// 时间 O(min(m, n)^2 · max(m, n) · logmax(m, n))，空间 O(max(m, n))
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
namespace method2 {
class Solution {
 public:
  int maxSumSubmatrix(vector<vector<int>>& matrix, int k) {
    const int m = matrix.size();
    const int n = matrix[0].size();
    int ans = INT_MIN;

    for (int baseCol = 0; baseCol < n; ++baseCol) {
      // sums[i] := sum(matrix[i][baseCol..j])
      vector<int> sums(m, 0);
      for (int j = baseCol; j < n; ++j) {
        for (int i = 0; i < m; ++i)
          sums[i] += matrix[i][j];
        // Find the maximum sum <= k of all the subarrays.
        set<int> accumulate{0};
        int prefix = 0;
        for (const int sum : sums) {
          prefix += sum;
          // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
          if (const auto it = accumulate.lower_bound(prefix - k);
              it != accumulate.cend())
            ans = max(ans, prefix - *it);
          accumulate.insert(prefix);
        }
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
