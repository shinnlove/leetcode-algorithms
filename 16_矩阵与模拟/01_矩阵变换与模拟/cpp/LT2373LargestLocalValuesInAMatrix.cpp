// LeetCode 2373 · 矩阵中的局部最大值 / Largest Local Values in a Matrix · Easy
// 配套笔记  ../LT_2373_矩阵与模拟_矩阵中的局部最大值.md
// 手算样例 1（参数列表 → 参考结果）  [[[9,9,8,1],[5,6,2,6],[8,2,6,4],[6,2,2,2]]] → [[9,9],[8,6]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1352
// https://leetcode.cn/problems/largest-local-values-in-a-matrix/
// 枚举、Generalized Approach (Sparse Table)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2373.Largest%20Local%20Values%20in%20a%20Matrix/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-local-values-in-a-matrix.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 每个位置填入以其为左上的 $3 × 3$ 的最大值。 $n ≤ 100$，直接枚举窗口即可。 对每个 $(i,j)$ 扫描九格取最大，写入 $(n-2)×(n-2)$ 的答案矩阵。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2373.Largest%20Local%20Values%20in%20a%20Matrix/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> largestLocal(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<vector<int>> ans(n - 2, vector<int>(n - 2));
        for (int i = 0; i < n - 2; ++i) {
            for (int j = 0; j < n - 2; ++j) {
                for (int x = i; x <= i + 2; ++x) {
                    for (int y = j; y <= j + 2; ++y) {
                        ans[i][j] = max(ans[i][j], grid[x][y]);
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · Generalized Approach (Sparse Table)
// While the simple iteration works well for a fixed 3x3 window, a Sparse Table allows us to answer any rectangular range maximum query in O(1) time after O(n^2 log^2 n) preprocessing. This is overkill for this specific problem but demonstrates a generalized technique useful when the window size varies or when we need to answer many range queries efficiently.
// 时间: O(n ^ 2 log ^ 2 n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-local-values-in-a-matrix.md
namespace method2 {
class SparseTable {
public:
    vector<vector<vector<vector<int>>>> sparseTable;
    vector<int> log;
    int n;

    SparseTable(vector<vector<int>>& grid) {
        n = grid.size();
        log.resize(n + 1, 0);
        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }

        int maxLog = log[n];
        sparseTable.resize(n, vector<vector<vector<int>>>(n, vector<vector<int>>(maxLog + 1, vector<int>(maxLog + 1))));

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                sparseTable[r][c][0][0] = grid[r][c];
            }
        }

        for (int i = 0; i <= maxLog; i++) {
            for (int j = 0; j <= maxLog; j++) {
                for (int r = 0; r + (1 << i) <= n; r++) {
                    for (int c = 0; c + (1 << j) <= n; c++) {
                        if (i == 0 && j == 0) continue;
                        if (i == 0) {
                            sparseTable[r][c][i][j] = max(
                                sparseTable[r][c][i][j - 1],
                                sparseTable[r][c + (1 << (j - 1))][i][j - 1]
                            );
                        } else if (j == 0) {
                            sparseTable[r][c][i][j] = max(
                                sparseTable[r][c][i - 1][j],
                                sparseTable[r + (1 << (i - 1))][c][i - 1][j]
                            );
                        } else {
                            sparseTable[r][c][i][j] = max(
                                max(sparseTable[r][c][i - 1][j - 1], sparseTable[r + (1 << (i - 1))][c][i - 1][j - 1]),
                                max(sparseTable[r][c + (1 << (j - 1))][i - 1][j - 1],
                                    sparseTable[r + (1 << (i - 1))][c + (1 << (j - 1))][i - 1][j - 1])
                            );
                        }
                    }
                }
            }
        }
    }

    int query(int x1, int y1, int x2, int y2) {
        int lx = log[x2 - x1 + 1];
        int ly = log[y2 - y1 + 1];
        return max(
            max(sparseTable[x1][y1][lx][ly], sparseTable[x2 - (1 << lx) + 1][y1][lx][ly]),
            max(sparseTable[x1][y2 - (1 << ly) + 1][lx][ly],
                sparseTable[x2 - (1 << lx) + 1][y2 - (1 << ly) + 1][lx][ly])
        );
    }
};

class Solution {
public:
    vector<vector<int>> largestLocal(vector<vector<int>>& grid) {
        int n = grid.size(), k = 3;
        SparseTable st(grid);
        vector<vector<int>> res(n - k + 1, vector<int>(n - k + 1));

        for (int i = 0; i <= n - k; i++) {
            for (int j = 0; j <= n - k; j++) {
                res[i][j] = st.query(i, j, i + k - 1, j + k - 1);
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
