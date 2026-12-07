// LeetCode 2319 · 判断矩阵是否是一个 X 矩阵 / Check if Matrix Is X-Matrix · Easy
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1754
// https://leetcode.cn/problems/check-if-matrix-is-x-matrix/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2319.Check%20if%20Matrix%20Is%20X-Matrix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $X$ 矩阵要求两条对角线上非零、其余位置为零。 $n ≤ 100$，扫描每个格子即可判定。 下标满足 $i=j$ 或 $i+j=n-1$ 时拒绝 $0$，否则拒绝非零。中途失败立即返回，无需额外结构。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为矩阵的行数或列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2319.Check%20if%20Matrix%20Is%20X-Matrix/README.md
namespace method1 {
class Solution {
public:
    bool checkXMatrix(vector<vector<int>>& grid) {
        int n = grid.size();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i == j || i + j == n - 1) {
                    if (!grid[i][j]) {
                        return false;
                    }
                } else if (grid[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
