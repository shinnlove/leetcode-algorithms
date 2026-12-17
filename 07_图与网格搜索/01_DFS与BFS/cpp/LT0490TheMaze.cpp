// LeetCode 490 · 迷宫 / The Maze · Medium
// 配套笔记  ../LT_0490_图与网格搜索_迷宫.md
// 滚动到墙后的状态搜索：状态只记录球停下的位置。从当前位置沿四方向滚动到墙，再把停点加入搜索。经过终点但不能停下不算成功；访问标记针对停点。
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]],[0,4],[4,4]] → true
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #578
// https://leetcode.cn/problems/the-maze/
// DFS、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0490.The%20Maze/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 球沿一个方向滚到墙前才停下，判断能否停在终点。逐步走格会把「路过」和「停下」混在一起。 DFS：从当前停点沿四向一直滚到障碍或边界，对停点递归。访问数组标记停点，避免重复。终点被访问过则可达。 内层 $while$ 只滚动、不标记路过的格子，状态空间是停点而不是每一个空格。
// R×C 个停靠点，每个方向最多滚动 max(R,C) 步。时间 O(RC·max(R,C))，辅助 O(RC)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0490.The%20Maze/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> maze;
    vector<vector<bool>> vis;
    vector<int> d;
    int m;
    int n;

    bool hasPath(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        m = maze.size();
        n = maze[0].size();
        d = destination;
        vis.resize(m, vector<bool>(n, false));
        this->maze = maze;
        dfs(start[0], start[1]);
        return vis[d[0]][d[1]];
    }

    void dfs(int i, int j) {
        if (vis[i][j]) return;
        // 1. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
        vis[i][j] = true;
        if (i == d[0] && j == d[1]) return;
        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i, y = j;
            int a = dirs[k], b = dirs[k + 1];
            while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                x += a;
                y += b;
            }
            dfs(x, y);
        }
    }
};
}

// 解法 2 · BFS
// 状态只记录球停下的位置。从当前位置沿四方向滚动到墙，再把停点加入搜索。经过终点但不能停下不算成功；访问标记针对停点。 同样沿四个方向滚动，用队列广搜到达终点的停靠点。
// 两个实现的最坏时间均O(mn(m+n))：每个停点最多检查4条滚动路线；辅助空间O(mn)，包括访问表与DFS栈或BFS队列。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0490.The%20Maze/README.md
namespace method2 {
class Solution {
public:
    bool hasPath(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        int m = maze.size();
        int n = maze[0].size();
        queue<vector<int>> q{{start}};
        vector<vector<bool>> vis(m, vector<bool>(n));
        // 1. 记录已访问的位置 start[0], start[1]。若其他路径也能到达这里，需要判断标记的有效期。
        vis[start[0]][start[1]] = true;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto p = q.front();
            q.pop();
            int i = p[0], j = p[1];
            for (int k = 0; k < 4; ++k) {
                int x = i, y = j;
                int a = dirs[k], b = dirs[k + 1];
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                    x += a;
                    y += b;
                }
                if (x == destination[0] && y == destination[1]) return 1;
                if (!vis[x][y]) {
                    // 2. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[x][y] = true;
                    q.push({x, y});
                }
            }
        }
        return 0;
    }
};
}

// 解法 3 · 广度优先搜索、哈希集合
// 时间 O(max(r, c) * w)，空间 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-maze.cpp
namespace method3 {
// Time:  O(max(r, c) * w)
// Space: O(w)

class Solution {
public:
    bool hasPath(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<vector<int>> dirs = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
        queue<node> q;
        unordered_set<int> visited;
        q.emplace(0, start);

        while (!q.empty()) {
            int dist = 0;
            vector<int> node;
            tie(dist, node) = q.front();
            q.pop();
            if (visited.count(hash(maze, node))) {
                continue;
            }
            if (node[0] == destination[0] &&
                node[1] == destination[1]) {
                return true;
            }

            visited.emplace(hash(maze, node));
            for (const auto& dir : dirs) {
                int neighbor_dist = 0;
                vector<int> neighbor;
                tie(neighbor_dist, neighbor) = findNeighbor(maze, node, dir);
                q.emplace(dist + neighbor_dist, neighbor);
            }
        }

        return false;
    }

private:
    using node = pair<int, vector<int>>;

    node findNeighbor(const vector<vector<int>>& maze,
                      const vector<int>& node, const vector<int>& dir) {
        vector<int> cur_node = node;
        int dist = 0;
    
        while (0 <= cur_node[0] + dir[0] && cur_node[0] + dir[0] < maze.size() &&
               0 <= cur_node[1] + dir[1] && cur_node[1] + dir[1] < maze[0].size() &&
               !maze[cur_node[0] + dir[0]][cur_node[1] + dir[1]]) {
            cur_node[0] += dir[0];
            cur_node[1] += dir[1];
            ++dist;
        }
        return {dist, cur_node};
    }
    
    int hash(const vector<vector<int>>& maze, const vector<int>& node) {
        return node[0] * maze[0].size() + node[1];
    }
};
}

using Solution = method1::Solution;
