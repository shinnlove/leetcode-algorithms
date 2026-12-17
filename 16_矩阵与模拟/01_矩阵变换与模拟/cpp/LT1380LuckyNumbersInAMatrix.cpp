// LeetCode 1380 · 矩阵中的幸运数 / Lucky Numbers in a Matrix · Easy
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1648
// https://leetcode.cn/problems/lucky-numbers-in-a-matrix/
// 维护行最小值和列最大值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护行最小值和列最大值
// 幸运数是所在行之最小、所在列之最大。元素互异，故行最小集合与列最大集合的交集即为全部幸运数。先求出每行最小值、每列最大值，再取交。
// 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
namespace method1 {
class Solution {
public:
    vector<int> luckyNumbers(vector<vector<int>>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        int rows[m];
        int cols[n];
        memset(rows, 0x3f, sizeof(rows));
        memset(cols, 0, sizeof(cols));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                rows[i] = min(rows[i], matrix[i][j]);
                cols[j] = max(cols[j], matrix[i][j]);
            }
        }
        vector<int> ans;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (rows[i] == cols[j]) {
                    ans.push_back(rows[i]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(m * n)，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lucky-numbers-in-a-matrix.cpp
namespace method2 {
class Solution {
public:
    vector<int> luckyNumbers (vector<vector<int>>& matrix) {
        unordered_set<int> rows;
        for (const auto& row : matrix) {
            rows.emplace(*min_element(row.cbegin(), row.cend()));
        }
        unordered_set<int> cols;
        for (int c = 0; c < matrix[0].size(); ++c) {
            int max_cell = 0;
            for (int r = 0; r < matrix.size(); ++r) {
                max_cell = max(max_cell, matrix[r][c]);
            }
            cols.emplace(max_cell);
        }
        unordered_set<int> intersection = set_intersection(rows, cols);
        return vector<int>(intersection.cbegin(), intersection.cend());
    }

private:
    template<typename T>
    unordered_set<T> set_intersection(const unordered_set<T>& a,
                                      const unordered_set<T>& b) {
        if (a.size() > b.size()) {
            return set_intersection(b, a);
        }
        unordered_set<T> result;
        for (const auto& x : a) {
            if (b.count(x)) {
                result.emplace(x);
            }
        }
        return result;
    }
};
}

// 解法 3 · 递归调用实现
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return res` 给出了这一版最终取值的位置。
// 时间 O(mn)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1380.%20Lucky%20Numbers%20in%20a%20Matrix
namespace method3 {
class Solution {
 public:
  vector<int> luckyNumbers(vector<vector<int>>& matrix) {
    for (const vector<int>& row : matrix) {
      const int minIndex = distance(row.begin(), ranges::min_element(row));
      if (row[minIndex] == maxNumOfColumn(matrix, minIndex))
        return {row[minIndex]};
    }
    return {};
  }

 private:
  int maxNumOfColumn(const vector<vector<int>>& matrix, int j) {
    int res = 0;
    for (int i = 0; i < matrix.size(); ++i)
      res = max(res, matrix[i][j]);
    return res;
  }
};
}

using Solution = method1::Solution;
