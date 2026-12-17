// LeetCode 1926 · 迷宫中离入口最近的出口 / Nearest Exit from Entrance in Maze · Medium
// 配套笔记  ../LT_1926_图与网格搜索_迷宫中离入口最近的出口.md
// 四方向最近出口，入口本身不能算出口。
// 手算样例 1（参数列表 → 参考结果）  [[["+","+",".","+"],[".",".",".","+"],["+","+","+","."]],[1,2]] → 1
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #310
// https://leetcode.cn/problems/nearest-exit-from-entrance-in-maze/
// BFS、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 最近出口是无权网格最短路。DFS 或按路径长度排序都不如按层扩展稳定。入口本身若在边界上也不算出口。 从入口 BFS，把走过的空格改为墙以免再入队。首次走到边界空格时的层数即为答案；队列空则不可达。 层内先弹出再扩四邻，保证步数按距离递增。 我们可以从入口开始，进行广度优先搜索，每次搜索到一个新的空格子，就将其标记为已访问，并将其加入队列，直到找到一个边界上的空格子，返回步数。 具体地，我们定义一个队列 $q$，初始时我们将 $entrance$ 加入队列。定义一个变量 $ans$ 记录步数，初始为 $1$。然后我们开始进行广度优先搜索，每一轮我们取出队列中的所有元素，遍历这些元素，对于每个元素，我们尝试向四个方向移动，如果移动后的位置是一个空格子，我们将其加入队列，并将其标记为已访问。如果移动后的位置是边界上的空格子，我们返回 $ans$。如果队列为空，我们返回 $-1$。这一轮搜索结束后，我们将 $ans$ 加一，继续进行下一轮搜索。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是迷宫的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
namespace method1 {
class Solution {
public:
    int nearestExit(vector<vector<char>>& maze, vector<int>& entrance) {
        int m = maze.size(), n = maze[0].size();
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        queue<pair<int, int>> q;
        q.emplace(entrance[0], entrance[1]);
        maze[entrance[0]][entrance[1]] = '+';
        for (int ans = 1; !q.empty(); ++ans) {
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                auto [i, j] = q.front();
                q.pop();
                for (int d = 0; d < 4; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && maze[x][y] == '.') {
                        if (x == 0 || x == m - 1 || y == 0 || y == n - 1) {
                            return ans;
                        }
                        maze[x][y] = '+';
                        q.emplace(x, y);
                    }
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · 位运算
// 首先，请先学会更简单的二叉树 BFS，讲解请看【基础算法精讲 13】，本文用双列表实现。 网格图 BFS 与二叉树 BFS 的区别是，二叉树只会往下访问左右儿子，不会往上访问父节点；而网格图存在左右横跳的可能，我们要避免重复访问之前访问过的格子。 为此，我们可以在格子坐标 $(i,j)$ 入队前，用一个二维布尔数组 $vis$ 标记 $vis[i][j] = true$。 这样做的好处是，如果发现要入队的格子坐标的 $vis[i][j] = true$，那么就不入队。 这可以避免反复横跳，或者重复访问之前访问过的格子。也能保证队列（列表）中没有重复的格子坐标。
// m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
namespace method2 {
class Solution {
    static constexpr int DIRS[4][2] = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}}; // 左右上下

public:
    int nearestExit(vector<vector<char>>& maze, vector<int>& entrance) {
        int m = maze.size(), n = maze[0].size();
        vector vis(m, vector<int8_t>(n));

        int sx = entrance[0], sy = entrance[1]; // 起点
        vis[sx][sy] = true; // 访问标记
        vector<pair<int, int>> q = {{sx, sy}};
        for (int ans = 1; !q.empty(); ans++) {
            auto tmp = move(q); // move 后 q 为空
            for (auto& [i, j] : tmp) {
                // 注意起点不算终点，不能在这里判断 p 是不是终点
                for (auto [dx, dy] : DIRS) { // 访问相邻的格子
                    int x = i + dx, y = j + dy;
                    if (0 <= x && x < m && 0 <= y && y < n && maze[x][y] == '.' && !vis[x][y]) { // 之前没有访问过
                        if (x == 0 || y == 0 || x == m - 1 || y == n - 1) { // 到达终点
                            return ans;
                        }
                        vis[x][y] = true; // 访问标记
                        q.emplace_back(x, y);
                    }
                }
            }
        }
        return -1; // 无法到达终点
    }
};
}

// 解法 3 · bi-广度优先搜索 solution
// 时间 O(m * n)，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/nearest-exit-from-entrance-in-maze.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m + n)

// bi-bfs solution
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
    int nearestExit(vector<vector<char>>& maze, vector<int>& entrance) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        static const char visited = '-';
        maze[entrance[0]][entrance[1]] = visited;
        unordered_set<pair<int, int>, PairHash<int>> left = {{entrance[0], entrance[1]}}, right;
        for (int r = 0; r < size(maze) - 1; ++r) {
            if (maze[r][0] == '.' && vector<int>({r, 0}) != entrance) {
                right.emplace(r, 0);
            }
        }
        for (int c = 0; c < size(maze[0]) - 1; ++c) {
            if (maze[size(maze) - 1][c] == '.' && vector<int>({int(size(maze)) - 1, c}) != entrance) {
                right.emplace(size(maze) - 1, c);
            }
        }
        for (int r = size(maze) - 1; r >= 1; --r) {
            if (maze[r][size(maze[0]) - 1] == '.' && vector<int>({r, int(size(maze[0])) - 1}) != entrance) {
                right.emplace(r, size(maze[0]) - 1);
            }
        }
        for (int c = size(maze[0]) - 1; c >= 1; --c) {
            if (maze[0][c] == '.' && vector<int>({0, c}) != entrance) {
                right.emplace(0, c);
            }
        }
        int steps = 0;
        while (!empty(left)) {
            for (const auto& [r, c] : left) {
                maze[r][c] = visited;
            }
            unordered_set<pair<int, int>, PairHash<int>> new_left;
            for (const auto& pos : left) {
                if (right.count(pos)) {
                    return steps;
                }
                for (const auto& [dr, dc] : directions) {
                    pair<int, int> nei = {pos.first + dr, pos.second + dc};
                    if (!(0 <= nei.first && nei.first < size(maze) &&
                          0 <= nei.second && nei.second < size(maze[0]) &&
                          maze[nei.first][nei.second] == '.')) {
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
};
}

using Solution = method1::Solution;
