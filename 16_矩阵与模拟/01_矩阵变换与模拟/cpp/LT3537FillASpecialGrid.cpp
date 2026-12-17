// LeetCode 3537 · 填充特殊网格 / Fill a Special Grid · Medium
// 配套笔记  ../LT_3537_矩阵与模拟_填充特殊网格.md
// 手算样例 1（参数列表 → 参考结果）  [0] → [[0]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1940
// https://leetcode.cn/problems/fill-a-special-grid/
// 递归分治、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归分治
// 以 dfs(x, y, h) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 特殊网格要求四个象限的取值范围满足右上 $<$ 右下 $<$ 左下 $<$ 左上，且每个象限自身也是特殊网格。直接按行填写难以同时满足局部与全局次序。 对边长为 $k$ 的子网格，按「右上 → 右下 → 左下 → 左上」递归填入连续整数；当 $k=1$ 时写入当前值。从右上角 $(0, 2^n-1)$ 启动即可。
// 时间复杂度 O(4^n)，空间复杂度 O(4^n)。其中 n 是输入参数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> specialGrid(int n) {
        int m = 1 << n;
        vector<vector<int>> ans(m, vector<int>(m));
        int val = 0;

        auto dfs = [&](this auto&& dfs, int x, int y, int k) -> void {
            if (k == 1) {
                ans[x][y] = val++;
                return;
            }

            int h = k / 2;
            dfs(x, y, h);
            dfs(x + h, y, h);
            dfs(x + h, y - h, h);
            dfs(x, y - h, h);
        };

        dfs(0, m - 1, m);
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(2^n · 2^n)，空间 O(2^n · 2^n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
namespace method2 {
class Solution {
 public:
  vector<vector<int>> specialGrid(int n) {
    const int sz = 1 << n;
    int count = 0;
    vector<vector<int>> grid(sz, vector<int>(sz));
    fill(grid, 0, sz, 0, sz, count);
    return grid;
  }

  void fill(vector<vector<int>>& grid, int x1, int x2, int y1, int y2,
            int& count) {
    if (x2 - x1 == 1) {
      grid[x1][y1] = count++;
      return;
    }
    const int midRow = (x1 + x2) / 2;
    const int midCol = (y1 + y2) / 2;
    fill(grid, x1, midRow, midCol, y2, count);
    fill(grid, midRow, x2, midCol, y2, count);
    fill(grid, midRow, x2, y1, midCol, count);
    fill(grid, x1, midRow, y1, midCol, count);
  }
};
}

using Solution = method1::Solution;
