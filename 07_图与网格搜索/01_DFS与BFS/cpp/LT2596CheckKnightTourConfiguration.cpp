// LeetCode 2596 · 检查骑士巡视方案 / Check Knight Tour Configuration · Medium
// 配套笔记  ../LT_2596_图与网格搜索_检查骑士巡视方案.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]] → true
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1025
// https://leetcode.cn/problems/check-knight-tour-configuration/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2596.Check%20Knight%20Tour%20Configuration/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 判断网格是否为骑士从 $(0,0)$ 出发、按 $0,1,\ldots,n^2-1$ 的巡游。 $n≤ 7$，把每个步数的坐标记下后检查相邻步是否为日字即可。起点必须是 $0$。 我们先用数组 $pos$ 记录骑士访问的每个格子的坐标，然后遍历 $pos$ 数组，检查相邻两个格子的坐标差是否为 $(1, 2)$ 或 $(2, 1)$ 即可。若不满足，则返回 $false$。 否则遍历结束后，返回 $true$
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为棋盘的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2596.Check%20Knight%20Tour%20Configuration/README.md
namespace method1 {
class Solution {
public:
    bool checkValidGrid(vector<vector<int>>& grid) {
        if (grid[0][0] != 0) {
            return false;
        }
        int n = grid.size();
        vector<pair<int, int>> pos(n * n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                pos[grid[i][j]] = {i, j};
            }
        }
        for (int i = 1; i < n * n; ++i) {
            auto [x1, y1] = pos[i - 1];
            auto [x2, y2] = pos[i];
            int dx = abs(x1 - x2);
            int dy = abs(y1 - y2);
            bool ok = (dx == 1 && dy == 2) || (dx == 2 && dy == 1);
            if (!ok) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
