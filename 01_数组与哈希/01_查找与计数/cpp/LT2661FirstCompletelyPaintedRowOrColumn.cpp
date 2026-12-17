// LeetCode 2661 · 找出叠涂元素 / First Completely Painted Row or Column · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1378
// https://leetcode.cn/problems/first-completely-painted-row-or-column/
// 哈希表 + 数组计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2661.First%20Completely%20Painted%20Row%20or%20Column/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 数组计数
// 按 $arr$ 顺序涂色，问何时首次出现整行或整列涂满。每次检查整行整列， $mn ≤ 10^5$ 时会重复扫描。 先把每个值映射到坐标，再用行、列计数：涂到 $(i,j)$ 则对应计数加一，达到列数或行数即完成。第一次满足时的下标即答案。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2661.First%20Completely%20Painted%20Row%20or%20Column/README.md
namespace method1 {
class Solution {
public:
    int firstCompleteIndex(vector<int>& arr, vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        unordered_map<int, pair<int, int>> idx;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                idx[mat[i][j]] = {i, j};
            }
        }
        vector<int> row(m), col(n);
        for (int k = 0;; ++k) {
            auto [i, j] = idx[arr[k]];
            ++row[i];
            ++col[j];
            if (row[i] == n || col[j] == m) {
                return k;
            }
        }
    }
};
}

using Solution = method1::Solution;
