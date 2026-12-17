// LeetCode 3446 · 按对角线进行矩阵排序 / Sort Matrix by Diagonals · Medium
// 配套笔记  ../LT_3446_排序与分治_按对角线进行矩阵排序.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,7,3],[9,8,2],[4,5,6]]] → [[8,2,3],[9,6,7],[4,5,1]]
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1027
// https://leetcode.cn/problems/sort-matrix-by-diagonals/
// 模拟 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟 + 排序
// $n≤ 10$，每条对角线独立排序。左下（含主对角）要非增，右上要非减。 把对角元素收集、排序再写回即可，无需更复杂的数据结构。 对左下从主对角以下逐条取出，排序后从大到小写回；右上对称处理。主对角已在第一重循环覆盖。 我们可以按照题目描述的要求，模拟对角线的排序过程。 我们首先对左下角三角形的对角线进行排序，然后对右上角三角形的对角线进行排序。最后返回排序后的矩阵即可。
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n)。其中 n 是矩阵的大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> sortMatrix(vector<vector<int>>& grid) {
        int n = grid.size();
        for (int k = n - 2; k >= 0; --k) {
            int i = k, j = 0;
            vector<int> t;
            while (i < n && j < n) {
                t.push_back(grid[i++][j++]);
            }
            // 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(t);
            for (int x : t) {
                grid[--i][--j] = x;
            }
        }
        for (int k = n - 2; k > 0; --k) {
            int i = k, j = n - 1;
            vector<int> t;
            while (i >= 0 && j >= 0) {
                t.push_back(grid[i--][j--]);
            }
            ranges::sort(t);
            for (int x : t) {
                grid[++i][++j] = x;
            }
        }
        return grid;
    }
};
}

using Solution = method1::Solution;
