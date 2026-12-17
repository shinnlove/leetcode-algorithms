// LeetCode 505 · 迷宫 II / The Maze II · Medium
// 配套笔记  ../LT_0505_图与网格搜索_迷宫_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]],[0,4],[4,4]] → 12
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #564
// https://leetcode.cn/problems/the-maze-ii/
// BFS、深度优先搜索、Dijkstra's Algorithm
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0505.The%20Maze%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 球会沿一个方向滚到墙边才停下，因此边不是单步网格，而是「一次滚动」。朴素搜索若按格子逐步走，会把同一条滚动重复展开。 状态应是停止点。从起点 BFS，每次向四向滚到尽头，用新路径长度松弛该停止点；更短才入队。由于滚动长度不一，这是按停点松弛的最短路，而不是无权 BFS。到达终点的最短停点距离即为答案，不可达则为 $-1$。 我们定义一个二维数组 $dist$，其中 $dist[i][j]$ 表示从起始位置到达 $(i,j)$ 的最短路径长度。初始时， $dist$ 中的所有元素都被初始化为一个很大的数，除了起始位置，因为起始位置到自身的距离是 $0$。 然后，我们定义一个队列 $q$，将起始位置加入队列。随后不断进行以下操作：弹出队列中的首元素，将其四个方向上可以到达的位置加入队列中，并且在 $dist$ 中记录这些位置的距离，直到队列为空。
// 时间复杂度 O(mn max(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是迷宫的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0505.The%20Maze%20II/README.md
namespace method1 {
class Solution {
public:
    int shortestDistance(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        int m = maze.size(), n = maze[0].size();
        int dist[m][n];
        memset(dist, 0x3f, sizeof(dist));
        int si = start[0], sj = start[1];
        int di = destination[0], dj = destination[1];
        dist[si][sj] = 0;
        queue<pair<int, int>> q;
        q.emplace(si, sj);
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto [i, j] = q.front();
            q.pop();
            for (int d = 0; d < 4; ++d) {
                int x = i, y = j, k = dist[i][j];
                int a = dirs[d], b = dirs[d + 1];
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                    x += a;
                    y += b;
                    ++k;
                }
                if (k < dist[x][y]) {
                    dist[x][y] = k;
                    q.emplace(x, y);
                }
            }
        }
        return dist[di][dj] == 0x3f3f3f3f ? -1 : dist[di][dj];
    }
};
}

// 解法 2 · 深度优先搜索
// Unlike Maze I where we just need to determine reachability, here we need to find the shortest distance. The ball rolls until it hits a wall, and each cell it passes counts as one unit of distance. We can use DFS with distance tracking: maintain a distance matrix where each cell stores the shortest known distance to reach it. When we find a shorter path to a stopping position, update the distance and continue exploring from …
// 时间: O(m · n · max(m,n)) 空间: O(m · n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
namespace method2 {
class Solution {
public:
    int shortestDistance(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        vector<vector<int>> distance(maze.size(), vector<int>(maze[0].size(), INT_MAX));
        distance[start[0]][start[1]] = 0;
        dfs(maze, start[0], start[1], distance);
        return distance[destination[0]][destination[1]] == INT_MAX
                   ? -1
                   : distance[destination[0]][destination[1]];
    }

private:
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    int dirs[4][2] = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

    void dfs(vector<vector<int>>& maze, int sr, int sc, vector<vector<int>>& distance) {
        int m = maze.size(), n = maze[0].size();
        for (auto& dir : dirs) {
            int x = sr + dir[0];
            int y = sc + dir[1];
            int count = 0;
            while (x >= 0 && y >= 0 && x < m && y < n && maze[x][y] == 0) {
                x += dir[0];
                y += dir[1];
                count++;
            }
            if (distance[sr][sc] + count < distance[x - dir[0]][y - dir[1]]) {
                distance[x - dir[0]][y - dir[1]] = distance[sr][sc] + count;
                dfs(maze, x - dir[0], y - dir[1], distance);
            }
        }
    }
};
}

// 解法 3 · Dijkstra's Algorithm
// Since edge weights (rolling distances) vary, Dijkstra's algorithm is a natural fit. The key insight is that once we process a position with Dijkstra (after extracting it with the minimum distance), we have found the shortest path to that position. This version uses a simple implementation where we scan the entire distance matrix to find the unvisited position with minimum distance. While correct, this approach is slower tha…
// 时间: O((mn)^2) 空间: O(mn)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
namespace method3 {
class Solution {
public:
    int shortestDistance(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        int m = maze.size(), n = maze[0].size();
        vector<vector<int>> distance(m, vector<int>(n, INT_MAX));
        vector<vector<bool>> visited(m, vector<bool>(n, false));
        distance[start[0]][start[1]] = 0;
        dijkstra(maze, distance, visited);
        return distance[destination[0]][destination[1]] == INT_MAX
                   ? -1
                   : distance[destination[0]][destination[1]];
    }

private:
    pair<int, int> minDistance(vector<vector<int>>& distance, vector<vector<bool>>& visited) {
        pair<int, int> minCell = {-1, -1};
        // 1. 给 minVal 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int minVal = INT_MAX;

        for (int i = 0; i < distance.size(); i++) {
            for (int j = 0; j < distance[0].size(); j++) {
                if (!visited[i][j] && distance[i][j] < minVal) {
                    minCell = {i, j};
                    minVal = distance[i][j];
                }
            }
        }

        return minCell;
    }

    void dijkstra(vector<vector<int>>& maze, vector<vector<int>>& distance,
                  vector<vector<bool>>& visited) {
        int m = maze.size(), n = maze[0].size();
        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[4][2] = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
        while (true) {
            auto [sr, sc] = minDistance(distance, visited);
            if (sr < 0) {
                break;
            }
            // 3. 记录已访问的位置 sr, sc。若其他路径也能到达这里，需要判断标记的有效期。
            visited[sr][sc] = true;
            for (auto& dir : dirs) {
                int x = sr + dir[0];
                int y = sc + dir[1];
                int count = 0;
                while (x >= 0 && y >= 0 && x < m && y < n && maze[x][y] == 0) {
                    x += dir[0];
                    y += dir[1];
                    count++;
                }

                if (distance[sr][sc] + count < distance[x - dir[0]][y - dir[1]]) {
                    distance[x - dir[0]][y - dir[1]] = distance[sr][sc] + count;
                }
            }
        }
    }
};
}

using Solution = method1::Solution;
