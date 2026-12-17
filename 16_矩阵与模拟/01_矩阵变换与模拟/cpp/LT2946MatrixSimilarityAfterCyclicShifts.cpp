// LeetCode 2946 · 循环移位后的矩阵相似检查 / Matrix Similarity After Cyclic Shifts · Easy
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1306
// https://leetcode.cn/problems/matrix-similarity-after-cyclic-shifts/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 奇数行右移 $k$、偶数行左移 $k$ 后须与原矩阵相同。 $k$ 可先对列数取模，但直接比较「移位后应对齐的格子」不必真的旋转。 对每个 $(i,j)$，奇数行看 $mat[i][(j+k)\bmod n]$，偶数行看 $mat[i][(j-k+n)\bmod n]$，有一处不等即否。矩阵不超过 $25 × 25$。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
namespace method1 {
class Solution {
public:
    bool areSimilar(vector<vector<int>>& mat, int k) {
        int m = mat.size(), n = mat[0].size();
        k %= n;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i % 2 == 1 && mat[i][j] != mat[i][(j + k) % n]) {
                    return false;
                }
                if (i % 2 == 0 && mat[i][j] != mat[i][(j - k + n) % n]) {
                    return false;
                }
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
