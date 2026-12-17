// LeetCode 1091 · 二进制矩阵中的最短路径 / Shortest Path in Binary Matrix · Medium
// 配套笔记  ../LT_1091_图与网格搜索_二进制矩阵中的最短路径.md
// 八方向最短路，距离包含起点终点。
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #243
// https://leetcode.cn/problems/shortest-path-in-binary-matrix/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1091.Shortest%20Path%20in%20Binary%20Matrix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 八连通最短路，边权均为 $1$，广度优先按层即得最少步数。 $n≤ 100$，网格可以当访问标记。起点若为 $1$ 则无路。 把 $(0,0)$ 入队并改为 $1$，每层扩展八邻域中仍为 $0$ 的格子。到达 $(n-1,n-1)$ 时当前层号即为答案。 队列空仍未到达则返回 $-1$。 根据题目描述，一条畅通路径是从左上角单元格 $(0, 0)$ 到右下角单元格 $(n - 1, n - 1)$ 的路径，且路径上所有单元格的值都是 $0$。 因此，如果左上角单元格 $(0, 0)$ 的值为 $1$，则不存在满足要求的路径，直接返回 $-1$。 否则，我们创建一个队列 $q$，将左上角单元格 $(0, 0)$ 加入队列，并且将其标记为已访问，即把 $grid[0][0]$ 的值置为 $1$，然后开始广度优先搜索。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是给定的二进制矩阵的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1091.Shortest%20Path%20in%20Binary%20Matrix/README.md
namespace method1 {
class Solution {
public:
    int shortestPathBinaryMatrix(vector<vector<int>>& grid) {
        if (grid[0][0]) {
            return -1;
        }
        int n = grid.size();
        grid[0][0] = 1;
        queue<pair<int, int>> q;
        q.emplace(0, 0);
        for (int ans = 1; !q.empty(); ++ans) {
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                auto [i, j] = q.front();
                q.pop();
                if (i == n - 1 && j == n - 1) {
                    return ans;
                }
                for (int x = i - 1; x <= i + 1; ++x) {
                    for (int y = j - 1; y <= j + 1; ++y) {
                        if (x >= 0 && x < n && y >= 0 && y < n && !grid[x][y]) {
                            grid[x][y] = 1;
                            q.emplace(x, y);
                        }
                    }
                }
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
