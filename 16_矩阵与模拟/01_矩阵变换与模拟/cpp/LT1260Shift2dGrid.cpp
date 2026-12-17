// LeetCode 1260 · 二维网格迁移 / Shift 2D Grid · Easy
// 配套笔记  ../LT_1260_矩阵与模拟_二维网格迁移.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],1] → [[9,1,2],[3,4,5],[6,7,8]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #864
// https://leetcode.cn/problems/shift-2d-grid/
// 二维数组展开、Convert to One Dimensional Array
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1260.Shift%202D%20Grid/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shift-2d-grid.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二维数组展开
// 每次把末格挪到开头并把其余右移一格，等价于把二维数组按行展平后整体右旋 $k$ 位。 $m,n ≤ 50$，可直接计算每个元素的终态下标，而不必真的旋转 $k$ 次。 展平坐标为 $i· n+j$，加上 $k$ 再对 $mn$ 取模，还原行、列写入新矩阵。一次遍历完成映射。 根据题目描述，如果我们将二维数组展开成一维数组，那么每次迁移操作就是将数组中的元素向右移动一个位置，最后一个元素移动到数组的首位。 因此，我们可以将二维数组展开成一维数组，然后计算每个元素在最后的位置 $idx = (x, y)$，更新答案数组 `ans[x][y] = grid[i][j]` 即可。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是二维数组 grid 的行数和列数。需要遍历二维数组 grid 一次，计算每个元素在最后的位置。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1260.Shift%202D%20Grid/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> shiftGrid(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int idx = (i * n + j + k) % (m * n);
                int x = idx / n, y = idx % n;
                ans[x][y] = grid[i][j];
            }
        }
        return ans;
    }
};
}

// 解法 2 · Convert to One Dimensional Array
// A 2D grid can be viewed as a 1D array if we flatten it row by row. Shifting in a 1D array is simply rotating elements to the right. The classic way to rotate an array by k positions is to use three reversals: reverse the entire array, then reverse the first k elements, then reverse the remaining elements.
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shift-2d-grid.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> shiftGrid(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        int N = m * n;
        k %= N;

        vector<int> arr(N);
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                arr[r * n + c] = grid[r][c];
            }
        }

        reverse(arr.begin(), arr.end());
        reverse(arr.begin(), arr.begin() + k);
        reverse(arr.begin() + k, arr.end());

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                grid[r][c] = arr[r * n + c];
            }
        }

        return grid;
    }
};
}

// 解法 3 · 反转顺序、递归调用实现
// 时间 O(m * n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shift-2d-grid.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(1)

class Solution {
public:
    vector<vector<int>> shiftGrid(vector<vector<int>>& grid, int k) {
        rotate(&grid, k);
        return grid;
    }

private:
    void rotate(vector<vector<int>> *grid, int k) {
        k %= grid->size() * (*grid)[0].size();
        reverse(grid, 0, grid->size() * (*grid)[0].size());
        reverse(grid, 0, k);
        reverse(grid, k, grid->size() * (*grid)[0].size());
    }
    
    void reverse(vector<vector<int>> *grid, int start, int end) {
        for (; start < end; ++start, --end) {
            int start_r = start / (*grid)[0].size();
            int start_c = start % (*grid)[0].size();
            int end_r = (end - 1) / (*grid)[0].size();
            int end_c = (end - 1) % (*grid)[0].size();
            swap((*grid)[start_r][start_c], (*grid)[end_r][end_c]);
        }
    }
};
}

using Solution = method1::Solution;
