// LeetCode 661 · 图片平滑器 / Image Smoother · Easy
// 配套笔记  ../LT_0661_矩阵与模拟_图片平滑器.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,1],[1,1,1]]] → [[0,0,0],[0,0,0],[0,0,0]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #897
// https://leetcode.cn/problems/image-smoother/
// 直接遍历、Bit Mask
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接遍历
// 每个格子变成自身与周围至多 $8$ 邻的平均值（向下取整）。图像最大 $200× 200$，直接按格计算即可。 对 $(i,j)$ 枚举 $[i-1,i+1]×[j-1,j+1]$ 中越界的跳过，累加和与个数后整除写入新图，避免原地覆盖影响邻居。 我们创建一个大小为 $m × n$ 的二维数组 $ans$，其中 $ans[i][j]$ 表示图像中第 $i$ 行第 $j$ 列的单元格的平滑值。 对于 $ans[i][j]$，我们遍历 $img$ 中第 $i$ 行第 $j$ 列的单元格及其周围的 $8$ 个单元格，计算它们的和 $s$ 以及个数 $cnt$，然后计算平均值 $s / cnt$ 并将其存入 $ans[i][j]$ 中。 遍历结束后，我们返回 $ans$ 即可。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是 img 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> imageSmoother(vector<vector<int>>& img) {
        int m = img.size(), n = img[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int s = 0, cnt = 0;
                for (int x = i - 1; x <= i + 1; ++x) {
                    for (int y = j - 1; y <= j + 1; ++y) {
                        if (x < 0 || x >= m || y < 0 || y >= n) {
                            continue;
                        }
                        ++cnt;
                        // 本轮对 s 的贡献是 img[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += img[x][y];
                    }
                }
                ans[i][j] = s / cnt;
            }
        }
        return ans;
    }
};
}

// 解法 2 · Bit Mask
// This approach is similar to the previous one but uses bit manipulation instead of multiplication and division. We use XOR and bit shifting to store the new average in the upper 8 bits. The original value occupies the lower 8 bits (since values are 0 to 255). This is slightly more efficient as bit operations are faster than arithmetic operations.
// 时间: O(n * m) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> imageSmoother(vector<vector<int>>& img) {
        int ROWS = img.size(), COLS = img[0].size();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int total = 0, cnt = 0;
                for (int i = r - 1; i <= r + 1; i++) {
                    for (int j = c - 1; j <= c + 1; j++) {
                        if (i < 0 || i >= ROWS || j < 0 || j >= COLS) {
                            continue;
                        }
                        total += img[i][j] % 256;
                        cnt++;
                    }
                }
                img[r][c] ^= ((total / cnt) << 8);
            }
        }

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                img[r][c] >>= 8;
            }
        }
        return img;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(m * n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/image-smoother.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(1)

class Solution {
public:
    vector<vector<int>> imageSmoother(vector<vector<int>>& M) {
        const auto& m = M.size(), &n = M[0].size();
        vector<vector<int>> result(M);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                result[i][j] = getGray(M, i, j);
            }
        }
        return result;
    }

private:
    int getGray(const vector<vector<int>>& M, int i, int j) {
        const auto& m = M.size(), &n = M[0].size();
        double total = 0.0;
        int count = 0;
        for (int r = -1; r < 2; ++r) {
            for (int c = -1; c < 2; ++c) {
                const auto& ii = i + r;
                const auto& jj = j + c;
                if (0 <= ii && ii < m && 0 <= jj && jj < n) {
                    // 本轮对 total 的贡献是 M[ii][jj]。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += M[ii][jj];
                    ++count;
                }
            }
        }
        return static_cast<int>(total / count);
    }
};
}

using Solution = method1::Solution;
