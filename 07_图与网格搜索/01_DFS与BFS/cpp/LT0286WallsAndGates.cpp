// LeetCode 286 · 墙与门 / Walls and Gates · Medium
// 配套笔记  ../LT_0286_图与网格搜索_墙与门.md
// 所有门同时入队，只更新未到达空房间。
// 手算样例 2（参数列表 → 参考结果）  [[[-1]]] → [[-1]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #270
// https://leetcode.cn/problems/walls-and-gates/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0286.Walls%20and%20Gates/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 从全部门同时做 BFS
// 每个空房间要到最近的门。从每个空房间单独 BFS 会重复访问。多源 BFS 从全部门同时出发，第一次到达即为最短距离。 把门入队后按层扩展，只填尚未赋值的空房间。
// m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0286.Walls%20and%20Gates/README.md
namespace method1 {
class Solution {
public:
    void wallsAndGates(vector<vector<int>>& rooms) {
        int m = rooms.size();
        int n = rooms[0].size();
        queue<pair<int, int>> q;
        for (int i = 0; i < m; ++i)
            for (int j = 0; j < n; ++j)
                if (rooms[i][j] == 0)
                    q.emplace(i, j);
        int d = 0;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            ++d;
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int i = q.size(); i > 0; --i) {
                auto p = q.front();
                q.pop();
                for (int j = 0; j < 4; ++j) {
                    int x = p.first + dirs[j];
                    int y = p.second + dirs[j + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && rooms[x][y] == INT_MAX) {
                        rooms[x][y] = d;
                        q.emplace(x, y);
                    }
                }
            }
        }
    }
};
}

// 解法 2 · 广度优先搜索
// 这个题可以使用BFS和DFS去解决，我选用的BFS。 1. 找出所有为0的位置，放入队列中 2. 从为0的位置开始向四个方向遍历，直接修改迷宫的可以走的位置的数字是距离门最近的距离 3. 把新的可以走的位置放入队列中，继续搜索 C++代码如下：
// 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/286.%20Walls%20and%20Gates%20%E5%A2%99%E4%B8%8E%E9%97%A8.md
namespace method2 {
class Solution {
public:
    void wallsAndGates(vector<vector<int>>& rooms) {
        if (rooms.empty() || rooms[0].empty()) return;
        M = rooms.size();
        N = rooms[0].size();
        for (int i = 0; i < M; ++i) {
            for (int j = 0; j < N; ++j) {
                if (rooms[i][j] == 0) {
                    bfs(rooms, i, j);
                }
            }
        }
    }
    void bfs(vector<vector<int>>& rooms, int x, int y) {
        if (rooms[x][y] != 0) return;
        queue<vector<int>> que;
        que.push({x, y});
        while (!que.empty()) {
            vector<int> cur = que.front(); que.pop();
            for (auto& dir : dirs) {
                int newx = cur[0] + dir[0];
                int newy = cur[1] + dir[1];
                if (newx < 0 || newx >= M || newy < 0 || newy >= N 
                    || rooms[newx][newy] <= rooms[cur[0]][cur[1]])
                    continue;
                rooms[newx][newy] = rooms[cur[0]][cur[1]] + 1;
                que.push({newx, newy});
            }
        }
    }
private:
    int M, N;
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    vector<vector<int>> dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
};
}

using Solution = method1::Solution;
