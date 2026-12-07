// LeetCode 3195 · 包含所有 1 的最小矩形面积 I / Find the Minimum Area to Cover All Ones I · Medium
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1429
// https://leetcode.cn/problems/find-the-minimum-area-to-cover-all-ones-i/
// 求最小边界和最大边界
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3195.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 求最小边界和最大边界
// 一个边平行矩形盖住全部 $1$。枚举所有矩形再检查覆盖是 $O(m^2n^2)$。 最优矩形就是 $1$ 的最小外接矩形，由最小/最大行列决定。 一遍扫描维护 $x_1,y_1,x_2,y_2$，面积为 $(x_2-x_1+1)(y_2-y_1+1)$。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是 grid 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3195.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20I/README.md
namespace method1 {
class Solution {
public:
    int minimumArea(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int x1 = m, y1 = n;
        int x2 = 0, y2 = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    x1 = min(x1, i);
                    y1 = min(y1, j);
                    x2 = max(x2, i);
                    y2 = max(y2, j);
                }
            }
        }
        return (x2 - x1 + 1) * (y2 - y1 + 1);
    }
};
}

using Solution = method1::Solution;
