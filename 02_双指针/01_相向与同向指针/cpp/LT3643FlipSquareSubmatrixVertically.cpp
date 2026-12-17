// LeetCode 3643 · 垂直翻转子矩阵 / Flip Square Submatrix Vertically · Easy
// 配套笔记  ../LT_3643_双指针_垂直翻转子矩阵.md
// 手算样例 2（参数列表 → 参考结果）  [[[3,4,2,3],[2,3,4,2]],0,2,2] → [[3,4,4,2],[2,3,2,3]]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1680
// https://leetcode.cn/problems/flip-square-submatrix-vertically/
// 模拟、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3643.Flip%20Square%20Submatrix%20Vertically/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/a/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 只需把以 $(x,y)$ 为左上角、边长 $k$ 的正方形沿水平中线对换行。 $k≤ 50$，原地交换即可。 对 $i\in [x,x+⌊ k/2⌋)$，与对称行 $x+k-1-(i-x)$ 交换 $[y,y+k)$ 上的元素。 列方向不移动，故内层只扫正方形的列区间。
// 时间复杂度 O(k^2)，空间复杂度 O(1)。其中 k 是子矩阵的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3643.Flip%20Square%20Submatrix%20Vertically/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> reverseSubmatrix(vector<vector<int>>& grid, int x, int y, int k) {
        for (int i = x; i < x + k / 2; i++) {
            int i2 = x + k - 1 - (i - x);
            for (int j = y; j < y + k; j++) {
                swap(grid[i][j], grid[i2][j]);
            }
        }
        return grid;
    }
};
}

// 解法 2 · 双指针
// k×k 子矩阵，交换上下对应格，时间 O(k²)，辅助 O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/a/README.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> reverseSubmatrix(vector<vector<int>>& grid, int x, int y, int k) {
        int l = x, r = x + k - 1;
        // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while (l < r) {
            for (int j = y; j < y + k; j++) {
                swap(grid[l][j], grid[r][j]);
            }
            l++;
            r--;
        }
        return grid;
    }
};
}

using Solution = method1::Solution;
