// LeetCode 363 · 矩形区域不超过 K 的最大数值和 / Max Sum of Rectangle No Larger Than K · Hard
// 配套笔记  ../LT_0363_高级查询数据结构_矩形区域不超过_K_的最大数值和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[0,-2,3]],2] → 2
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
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
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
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
                    // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                    auto it = ts.lower_bound(s - k);
                    if (it != ts.end()) {
                        // 3. ans 是滚动维护的历史最大值。新候选 s - *it 不能改进时保留原值。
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
// 时间 O(min(m, n)^2 · max(m, n) · logmax(m, n))，空间 O(max(m, n))
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
namespace method2 {
class Solution {
 public:
  int maxSumSubmatrix(vector<vector<int>>& matrix, int k) {
    const int m = matrix.size();
    const int n = matrix[0].size();
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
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
            // 2. ans 是滚动维护的历史最大值。新候选 prefix - *it 不能改进时保留原值。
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
