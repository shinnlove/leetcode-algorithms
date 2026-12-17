// LeetCode 885 · 螺旋矩阵 III / Spiral Matrix III · Medium
// 配套笔记  ../LT_0885_矩阵与模拟_螺旋矩阵_III.md
// 手算样例 1（参数列表 → 参考结果）  [1,4,0,0] → [[0,0],[0,1],[0,2],[0,3]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1692
// https://leetcode.cn/problems/spiral-matrix-iii/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 从给定起点按东、南、西、北螺旋走遍网格。步长模式为 $1,1,2,2,3,3,\ldots$，网格至多 $100× 100$，模拟即可。 按方向与当前步长前进，落在界内则记录。走完东南后步长加一，走完西北后再加一。收集满 $rows· cols$ 个点即停。
// 设远角与起点最大切比雪夫距离为 R，螺旋行走 O(R²)，除返回坐标外辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int cnt = rows * cols;
        vector<vector<int>> ans;
        ans.push_back({rStart, cStart});
        if (cnt == 1) return ans;
        for (int k = 1;; k += 2) {
            // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            vector<vector<int>> dirs = {{0, 1, k}, {1, 0, k}, {0, -1, k + 1}, {-1, 0, k + 1}};
            for (auto& dir : dirs) {
                int r = dir[0], c = dir[1], dk = dir[2];
                while (dk-- > 0) {
                    rStart += r;
                    cStart += c;
                    if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
                        ans.push_back({rStart, cStart});
                        if (ans.size() == cnt) return ans;
                    }
                }
            }
        }
    }
};
}

using Solution = method1::Solution;
