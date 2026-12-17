// LeetCode 1314 · 矩阵区域和 / Matrix Block Sum · Medium
// 配套笔记  ../LT_1314_前后缀与差分_矩阵区域和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],1] → [[12,21,16],[27,45,33],[24,39,28]]
// 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
// 13_前后缀与差分 / 05_二维前缀和 · 全局 #889
// https://leetcode.cn/problems/matrix-block-sum/
// 二维前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1314.Matrix%20Block%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二维前缀和
// 每个位置要正方形邻域和。若对每个 $(i,j)$ 现场累加， $k$ 较大时为 $O(mnk^2)$。同一子矩形会被多次求和，二维前缀和把任意矩形降为四点容斥。 先建 $s[i][j]$ 表示左上 $i × j$ 的和，再对每个格子把窗口裁到矩阵边界，用 $s[x_2+1][y_2+1]-s[x_1][y_2+1]-s[x_2+1][y_1]+s[x_1][y_1]$ 取值。 本题属于二维前缀和模板题。 我们定义 $s[i][j]$ 表示矩阵 $mat$ 前 $i$ 行，前 $j$ 列的元素和。那么 $s[i][j]$ 的计算公式为： $$ s[i][j] = s[i-1][j] + s[i][j-1] - s[i-1][j-1] + mat[i-1][j-1] $$ 这样我们就可以通过 $s$ 数组快速计算出任意矩形区域的元素和。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1314.Matrix%20Block%20Sum/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> matrixBlockSum(vector<vector<int>>& mat, int k) {
        int m = mat.size();
        int n = mat[0].size();

        vector<vector<int>> s(m + 1, vector<int>(n + 1));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                s[i + 1][j + 1] = s[i][j + 1] + s[i + 1][j] - s[i][j] + mat[i][j];
            }
        }

        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int x1 = max(i - k, 0);
                int y1 = max(j - k, 0);
                int x2 = min(m - 1, i + k);
                int y2 = min(n - 1, j + k);
                ans[i][j] = s[x2 + 1][y2 + 1] - s[x1][y2 + 1] - s[x2 + 1][y1] + s[x1][y1];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1314.%20Matrix%20Block%20Sum
namespace method2 {
class Solution {
 public:
  vector<vector<int>> matrixBlockSum(vector<vector<int>>& mat, int k) {
    const int m = mat.size();
    const int n = mat[0].size();
    vector<vector<int>> ans(m, vector<int>(n));
    vector<vector<int>> prefix(m + 1, vector<int>(n + 1));

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        prefix[i + 1][j + 1] =
            mat[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j) {
        const int r1 = max(0, i - k) + 1;
        const int c1 = max(0, j - k) + 1;
        const int r2 = min(m - 1, i + k) + 1;
        const int c2 = min(n - 1, j + k) + 1;
        ans[i][j] = prefix[r2][c2] - prefix[r2][c1 - 1] - prefix[r1 - 1][c2] +
                    prefix[r1 - 1][c1 - 1];
      }

    return ans;
  }
};
}

using Solution = method1::Solution;
