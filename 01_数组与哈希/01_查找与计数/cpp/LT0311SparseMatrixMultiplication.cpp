// LeetCode 311 · 稀疏矩阵的乘法 / Sparse Matrix Multiplication · Medium
// 配套笔记  ../LT_0311_数组与哈希_稀疏矩阵的乘法.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[-1,0,3]],[[7,0,0],[0,0,0],[0,0,1]]] → [[7,0,0],[-7,0,3]]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #682
// https://leetcode.cn/problems/sparse-matrix-multiplication/
// 直接相乘、预处理、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/311.%20Sparse%20Matrix%20Multiplication
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接相乘
// 矩阵乘法按定义对每个 $(i,j)$ 累加 $k$ 维内积，规模受约束时 $O(mnk)$ 可接受。稀疏矩阵中大量乘积为零，但仍按三层循环完整计算。 为此先写出三重循环，保证语义正确，再考虑跳过零元。 我们可以直接按照矩阵乘法的定义，计算出结果矩阵中的每一个元素。
// 时间复杂度 O(mnk)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat1 的行数和矩阵 mat2 的列数，而 k 是矩阵 mat1 的列数或矩阵 mat2 的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> multiply(vector<vector<int>>& mat1, vector<vector<int>>& mat2) {
        int m = mat1.size(), n = mat2[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < mat2.size(); ++k) {
                    ans[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 预处理
// 方法一仍会把零与任意数相乘。将两矩阵压成每行非零 $(\text{列},\text{值})$ 列表后，只对非零对累加 $ans[i][j]\mathrel{+}=x· y$。零元不再进入内层，常数显著下降，最坏仍为 $O(mnk)$。 我们可以预处理出两个矩阵的稀疏表示，即 $g1[i]$ 表示矩阵 $mat1$ 第 $i$ 行中所有非零元素的列下标和值，而 $g2[i]$ 表示矩阵 $mat2$ 第 $i$ 行中所有非零元素的列下标和值。 接下来，我们遍历每一行 $i$，遍历 $g1[i]$ 中的每一个元素 $(k, x)$，遍历 $g2[k]$ 中的每一个元素 $(j, y)$，那么最终 $mat1[i][k] × mat2[k][j]$ 就会对应到结果矩阵中的 $ans[i][j]$，我们将所有的结果累加即可。
// 时间复杂度 O(mnk)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat1 的行数和矩阵 mat2 的列数，而 k 是矩阵 mat1 的列数或矩阵 mat2 的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> multiply(vector<vector<int>>& mat1, vector<vector<int>>& mat2) {
        int m = mat1.size(), n = mat2[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        auto g1 = f(mat1), g2 = f(mat2);
        for (int i = 0; i < m; ++i) {
            for (auto& [k, x] : g1[i]) {
                for (auto& [j, y] : g2[k]) {
                    ans[i][j] += x * y;
                }
            }
        }
        return ans;
    }

    vector<vector<pair<int, int>>> f(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<vector<pair<int, int>>> g(m);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j]) {
                    g[i].emplace_back(j, mat[i][j]);
                }
            }
        }
        return g;
    }
};
}

// 解法 3 · 枚举所有候选
// 时间 O(mnl)，空间 O(nl)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/311.%20Sparse%20Matrix%20Multiplication
namespace method3 {
class Solution {
 public:
  vector<vector<int>> multiply(vector<vector<int>>& mat1,
                               vector<vector<int>>& mat2) {
    const int m = mat1.size();
    const int n = mat2.size();
    const int l = mat2[0].size();
    vector<vector<int>> ans(m, vector<int>(l));
    vector<vector<int>> nonZeroColIndicesInMat2;

    for (int i = 0; i < n; ++i) {
      vector<int> colIndices;
      for (int j = 0; j < l; ++j)
        if (mat2[i][j] != 0)
          colIndices.push_back(j);
      nonZeroColIndicesInMat2.push_back(colIndices);
    }

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j) {
        if (mat1[i][j] == 0)
          continue;
        // mat1's j-th column matches mat2's j-th row
        for (const int colIndex : nonZeroColIndicesInMat2[j])
          ans[i][colIndex] += mat1[i][j] * mat2[j][colIndex];
      }

    return ans;
  }
};
}

using Solution = method1::Solution;
