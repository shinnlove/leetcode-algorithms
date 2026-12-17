// LeetCode 1738 · 找出第 K 大的异或坐标值 / Find Kth Largest XOR Coordinate Value · Medium
// 配套笔记  ../LT_1738_堆与TopK_找出第_K_大的异或坐标值.md
// 手算样例 1（参数列表 → 参考结果）  [[[5,2],[1,6]],1] → 7
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1739
// https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/
// 二维前缀异或 + 排序或快速选择
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二维前缀异或 + 排序或快速选择
// 坐标 $(i,j)$ 的值是左上矩形的异或。直接对每个矩形重算是 $O(m^2n^2)$， $m,n≤ 1000$ 不可行。 二维前缀异或满足 $s[i][j]=s[i-1][j]\oplus s[i][j-1]\oplus s[i-1][j-1]\oplus matrix[i-1][j-1]$，可 $O(mn)$ 列出全部值。 在列表上取第 $k$ 大（排序或堆选择）即可。
// 时间复杂度 O(mn log (mn)) 或 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md
namespace method1 {
class Solution {
public:
    int kthLargestValue(vector<vector<int>>& matrix, int k) {
        int m = matrix.size(), n = matrix[0].size();
        vector<vector<int>> s(m + 1, vector<int>(n + 1));
        vector<int> ans;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                s[i + 1][j + 1] = s[i + 1][j] ^ s[i][j + 1] ^ s[i][j] ^ matrix[i][j];
                ans.push_back(s[i + 1][j + 1]);
            }
        }
        // 直接重排 ans 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(ans.begin(), ans.end());
        return ans[ans.size() - k];
    }
};
}

// 解法 2 · 位运算
// 时间 O(m * n) on average，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-kth-largest-xor-coordinate-value.cpp
namespace method2 {
// Time:  O(m * n) on average
// Space: O(m * n)

class Solution {
public:
    int kthLargestValue(vector<vector<int>>& matrix, int k) {
        vector<int> vals;
        for (int r = 0; r < size(matrix); ++r) {
            int curr = 0;
            for (int c = 0; c < size(matrix[0]); ++c) {
                curr = curr ^ matrix[r][c];
                if (r == 0) {
                    matrix[r][c] = curr;
                } else {
                    matrix[r][c] = curr ^ matrix[r - 1][c];
                }
                vals.emplace_back(matrix[r][c]);
            }
        }
        nth_element(begin(vals), begin(vals) + k - 1, end(vals), greater<int>());
        return vals[k - 1];
    }
};
}

using Solution = method1::Solution;
