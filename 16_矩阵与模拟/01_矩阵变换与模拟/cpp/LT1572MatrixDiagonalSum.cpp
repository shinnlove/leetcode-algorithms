// LeetCode 1572 · 矩阵对角线元素的和 / Matrix Diagonal Sum · Easy
// 配套笔记  ../LT_1572_矩阵与模拟_矩阵对角线元素的和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → 25
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #798
// https://leetcode.cn/problems/matrix-diagonal-sum/
// 逐行遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐行遍历
// 求方阵主副对角线之和，中心在奇数阶时会被加两次。 $n$ 不大，按行各取两个对角元即可，注意中心只加一次。 第 $i$ 行主对角为 $row[i]$，副对角为 $row[n-i-1]$。当 $j=i$ 时只累加一个；否则两个都加。一遍行扫描完成。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是矩阵的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
namespace method1 {
class Solution {
public:
    int diagonalSum(vector<vector<int>>& mat) {
        int ans = 0;
        int n = mat.size();
        for (int i = 0; i < n; ++i) {
            int j = n - i - 1;
            ans += mat[i][i] + (i == j ? 0 : mat[i][j]);
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// The matrix has two diagonals: the primary diagonal (top-left to bottom-right) and the secondary diagonal (top-right to bottom-left). We can collect elements from both diagonals by reversing each row after processing the primary diagonal, then processing it again. The center element appears on both diagonals for odd-sized matrices, so we subtract it once to avoid double-counting.
// 时间: O(n ^ 2) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matrix-diagonal-sum.md
namespace method2 {
class Solution {
public:
    int diagonalSum(vector<vector<int>>& mat) {
        int n = mat.size();
        return helper(mat) + helper(mat) - (n % 2 == 1 ? mat[n / 2][n / 2] : 0);
    }

private:
    int helper(vector<vector<int>>& matrix) {
        int res = 0, n = matrix.size();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    // 本轮对 res 的贡献是 matrix[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += matrix[i][j];
                }
            }
            reverse(matrix[i].begin(), matrix[i].end());
        }
        return res;
    }
};
}

using Solution = method1::Solution;
