// LeetCode 3546 · 等和矩阵分割 I / Equal Sum Grid Partition I · Medium
// 配套笔记  ../LT_3546_前后缀与差分_等和矩阵分割_I.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,3]]] → true
// 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
// 13_前后缀与差分 / 05_二维前缀和 · 全局 #1761
// https://leetcode.cn/problems/equal-sum-grid-partition-i/
// 枚举 + 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 前缀和
// 只能沿一条水平或垂直分割线把矩阵分成两块，且两块元素和相等。总和为奇数则不可能。 扫行前缀和，若某行之后恰好为总和一半且不是最后一行，则可横切；对列做同样检查。一遍累加即可，不必存完整前缀矩阵。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
namespace method1 {
class Solution {
public:
    bool canPartitionGrid(vector<vector<int>>& grid) {
        long long s = 0;
        for (const auto& row : grid) {
            for (int x : row) {
                // 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x;
            }
        }
        if (s % 2 != 0) {
            return false;
        }
        int m = grid.size(), n = grid[0].size();
        long long pre = 0;
        for (int i = 0; i < m; ++i) {
            for (int x : grid[i]) {
                pre += x;
            }
            if (pre * 2 == s && i + 1 < m) {
                return true;
            }
        }
        pre = 0;
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < m; ++i) {
                pre += grid[i][j];
            }
            if (pre * 2 == s && j + 1 < n) {
                return true;
            }
        }
        return false;
    }
};
}

// 解法 2 · 前缀和与位运算
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3546.%20Equal%20Sum%20Grid%20Partition%20I
namespace method2 {
class Solution {
 public:
  bool canPartitionGrid(vector<vector<int>>& grid) {
    const long totalSum = accumulate(grid.begin(), grid.end(), 0L,
                                     [](long acc, const vector<int>& row) {
      return acc + accumulate(row.begin(), row.end(), 0L);
    });
    return canPartition(grid, totalSum) ||
           canPartition(transposed(grid), totalSum);
  }

 private:
  bool canPartition(const vector<vector<int>>& lines, long totalSum) {
    long runningSum = 0;
    for (const vector<int>& line : lines) {
      runningSum += accumulate(line.begin(), line.end(), 0L);
      if (runningSum * 2 == totalSum)
        return true;
    }
    return false;
  }

  vector<vector<int>> transposed(const vector<vector<int>>& grid) {
    vector<vector<int>> res(grid[0].size(), vector<int>(grid.size()));
    for (int i = 0; i < grid.size(); ++i)
      for (int j = 0; j < grid[0].size(); ++j)
        res[j][i] = grid[i][j];
    return res;
  }
};
}


using Solution = method1::Solution;
