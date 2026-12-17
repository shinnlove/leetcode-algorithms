// LeetCode 1778 · 未知网格中的最短路径 / Shortest Path in a Hidden Grid · Medium
// 配套笔记  ../LT_1778_图与网格搜索_未知网格中的最短路径.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[-1,0]]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #937
// https://leetcode.cn/problems/shortest-path-in-a-hidden-grid/
// DFS 建图 + BFS 求最短路
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1778.Shortest%20Path%20in%20a%20Hidden%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS 建图 + BFS 求最短路
// 以 dfs(0, 0, master) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 网格不可见，只能通过 $canMove/move/isTarget$ 探路。最短路需要先知道哪些格子可达以及终点在哪。 假设起点为 $(0,0)$，DFS 向四向尝试并回溯（反向再 $move$），把可达格放入 $vis$，同时记下终点。 找不到终点则返回 $-1$；否则在已知可达集合上 BFS，边权为 $1$，得到最短格距。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1778.Shortest%20Path%20in%20a%20Hidden%20Grid/README.md
namespace method1 {
/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * class GridMaster {
 *   public:
 *     bool canMove(char direction);
 *     void move(char direction);
 *     boolean isTarget();
 * };
 */

class Solution {
private:
    const int n = 2010;
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    int dirs[5] = {-1, 0, 1, 0, -1};
    string s = "URDL";
    int target;
    unordered_set<int> vis;

public:
    int findShortestPath(GridMaster& master) {
        target = n * n;
        vis.insert(0);
        dfs(0, 0, master);
        if (target == n * n) {
            return -1;
        }
        vis.erase(0);
        queue<pair<int, int>> q;
        q.emplace(0, 0);
        for (int ans = 0; q.size(); ++ans) {
            for (int m = q.size(); m; --m) {
                auto [i, j] = q.front();
                q.pop();
                if (i * n + j == target) {
                    return ans;
                }
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (vis.count(x * n + y)) {
                        vis.erase(x * n + y);
                        q.emplace(x, y);
                    }
                }
            }
        }
        return -1;
    }

    void dfs(int i, int j, GridMaster& master) {
        if (master.isTarget()) {
            target = i * n + j;
        }
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (master.canMove(s[k]) && !vis.count(x * n + y)) {
                vis.insert(x * n + y);
                master.move(s[k]);
                dfs(x, y, master);
                master.move(s[(k + 2) % 4]);
            }
        }
    }
};
}

// 解法 2 · 深度优先搜索、哈希计数、哈希集合
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-in-a-hidden-grid.cpp
namespace method2 {
// Time:  O(m * n)
// Space: O(m * n)

/**
 * class GridMaster {
 *   public:
 *     bool canMove(char direction);
 *     void move(char direction);
 *     boolean isTarget();
 * };
 */

class Solution {
private:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

public:
    int findShortestPath(GridMaster &master) {
        static const int MAX_M = 500;
        static const int MAX_N = 500;
        const pair<int, int> start = {MAX_M, MAX_N};
        pair<int, int> target = {0, 0};
        bool found = false;
        vector<vector<bool>> lookup(2 * MAX_M + 1, vector<bool>(2 * MAX_N + 1));
        vector<vector<bool>> grid(2 * MAX_M + 1, vector<bool>(2 * MAX_N + 1));
        dfs(start, &target, &master, &found, &lookup, &grid);
        if (!found) {
            return -1;
        }
        return bi_bfs(grid, start, target);
    }

private:
    int bi_bfs(const vector<vector<bool>>& grid,
               const pair<int, int>& start,
               const pair<int, int>& target) {
        unordered_set<pair<int, int>, PairHash<int>> left = {start}, right = {target};
        vector<vector<bool>> lookup(size(grid), vector<bool>(size(grid[0])));
        int steps = 0;
        while (!empty(left)) {
            for (const auto& pos : left) {
                lookup[pos.first][pos.second] = true;
            }
            unordered_set<pair<int, int>, PairHash<int>> new_left;
            for (const auto& pos : left) {
                if (right.count(pos)) {
                    return steps;
                }
                for (const auto& [_, dir] : directions) {
                    pair<int, int> nei = {pos.first + dir.first, pos.second + dir.second};
                    if (!grid[nei.first][nei.second] || lookup[nei.first][nei.second]) {
                        continue;
                    }
                    new_left.emplace(nei);
                }
            }
            left = move(new_left);
            ++steps;
            if (size(left) > size(right)) {
                swap(left, right);
            }
        }
        return -1;
    }

    void dfs(const pair<int, int>& pos,
             pair<int, int> *target,
             GridMaster *master,
             bool *found,
             vector<vector<bool>> *lookup,
             vector<vector<bool>> *grid) {
        static const unordered_map<char, char> rollback = {
            {'L', 'R'}, {'R', 'L'}, {'U', 'D'}, {'D', 'U'}
        };
        
        if (!(*found) && master->isTarget()) {
            *found = true;
            *target = pos;
        }
        (*lookup)[pos.first][pos.second] = true;
        for (const auto& [d, dir] : directions) {
            if (!master->canMove(d)) {
                continue;
            }
            pair<int, int> nei = {pos.first + dir.first, pos.second + dir.second};
            (*grid)[nei.first][nei.second] = true;
            if ((*lookup)[nei.first][nei.second]) {
                continue;
            }
            master->move(d);
            dfs(nei, target, master, found, lookup, grid);
            master->move(rollback.at(d));
        }
    }
    
    const unordered_map<char, pair<int, int>> directions = {
            {'L', {0, -1}},
            {'R', {0, 1}},
            {'U', {-1, 0}},
            {'D', {1, 0}}
        };
};
}

// 解法 3 · 广度优先搜索、深度优先搜索、哈希计数
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-in-a-hidden-grid.cpp
namespace method3 {
class Solution {
public:
    int findShortestPath(GridMaster &master) {
        static const int MAX_M = 500;
        static const int MAX_N = 500;
        const pair<int, int> start = {MAX_M, MAX_N};
        pair<int, int> target = {0, 0};
        bool found = false;
        vector<vector<bool>> lookup(2 * MAX_M + 1, vector<bool>(2 * MAX_N + 1));
        vector<vector<bool>> grid(2 * MAX_M + 1, vector<bool>(2 * MAX_N + 1));
        dfs(start, &target, &master, &found, &lookup, &grid);
        if (!found) {
            return -1;
        }
        return bfs(grid, start, target);
    }

private:
    int bfs(const vector<vector<bool>>& grid,
            const pair<int, int>& start,
            const pair<int, int>& target) {
        vector<pair<int, int>> q = {start};
        vector<vector<bool>> lookup(size(grid), vector<bool>(size(grid[0])));
        lookup[start.first][start.second] = true;
        int steps = 0;
        while (!empty(q)) {
            vector<pair<int, int>> new_q;
            for (const auto& pos : q) {
                if (pos == target) {
                    return steps;
                }
                for (const auto& [_, dir] : directions) {
                    pair<int, int> nei = {pos.first + dir.first, pos.second + dir.second};
                    if (!grid[nei.first][nei.second] || lookup[nei.first][nei.second]) {
                        continue;
                    }
                    lookup[nei.first][nei.second] = true;
                    new_q.emplace_back(nei);
                }
            }
            q = move(new_q);
            ++steps;
        }
        return -1;
    }

    void dfs(const pair<int, int>& pos,
             pair<int, int> *target,
             GridMaster *master,
             bool *found,
             vector<vector<bool>> *lookup,
             vector<vector<bool>> *grid) {
        static const unordered_map<char, char> rollback = {
            {'L', 'R'}, {'R', 'L'}, {'U', 'D'}, {'D', 'U'}
        };
        
        if (!(*found) && master->isTarget()) {
            *found = true;
            *target = pos;
        }
        (*lookup)[pos.first][pos.second] = true;
        for (const auto& [d, dir] : directions) {
            if (!master->canMove(d)) {
                continue;
            }
            pair<int, int> nei = {pos.first + dir.first, pos.second + dir.second};
            (*grid)[nei.first][nei.second] = true;
            if ((*lookup)[nei.first][nei.second]) {
                continue;
            }
            master->move(d);
            dfs(nei, target, master, found, lookup, grid);
            master->move(rollback.at(d));
        }
    }
    
    const unordered_map<char, pair<int, int>> directions = {
            {'L', {0, -1}},
            {'R', {0, 1}},
            {'U', {-1, 0}},
            {'D', {1, 0}}
        };
};
}

using Solution = method1::Solution;
