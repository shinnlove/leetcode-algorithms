// LeetCode 1329 · 将矩阵按对角线排序 / Sort the Matrix Diagonally · Medium
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1931
// https://leetcode.cn/problems/sort-the-matrix-diagonally/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 同一对角线上 $j-i$ 为常量。分别抽出每条对角线排序再写回即可。用 $m-i+j$ 把对角线映到非负下标，收集元素后逆序排序，再按原位置弹出，保证从左上到右下递增。
// 时间复杂度 O(mn log min(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> diagonalSort(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<int> g[m + n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                g[m - i + j].push_back(mat[i][j]);
            }
        }
        for (auto& e : g) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(e.rbegin(), e.rend());
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                mat[i][j] = g[m - i + j].back();
                g[m - i + j].pop_back();
            }
        }
        return mat;
    }
};
}

// 解法 2 · 排序、哈希计数
// 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1329.%20Sort%20the%20Matrix%20Diagonally
namespace method2 {
class Solution {
 public:
  vector<vector<int>> diagonalSort(vector<vector<int>>& mat) {
    const int m = mat.size();
    const int n = mat[0].size();

    unordered_map<int, priority_queue<int>> count;

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        count[i - j].push(mat[i][j]);

    for (int i = m - 1; i >= 0; --i)
      for (int j = n - 1; j >= 0; --j)
        mat[i][j] = count[i - j].top(), count[i - j].pop();

    return mat;
  }
};
}

// 解法 3 · 字符排序键、散列表实现
// 代码使用字符排序键、散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(m * n * log(min(m, n))，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-the-matrix-diagonally.cpp
namespace method3 {
// Time:  O(m * n * log(min(m, n))
// Space: O(m * n)

class Solution {
public:
    vector<vector<int>> diagonalSort(vector<vector<int>>& mat) {
        unordered_map<int, vector<int>> lookup;
        for (int i = 0; i < mat.size(); ++i) {
            for (int j = 0; j < mat[0].size(); ++j) {
                lookup[i - j].emplace_back(mat[i][j]);
            }
        }
        for (auto& [_, v] : lookup) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(v.begin(), v.end());
        }
        for (int i = mat.size() - 1; i >= 0; --i) {
            for (int j = mat[0].size() - 1; j >= 0; --j) {
                mat[i][j] = lookup[i - j].back();
                lookup[i - j].pop_back();
            }
        }
        return mat;
    }
};
}

using Solution = method1::Solution;
