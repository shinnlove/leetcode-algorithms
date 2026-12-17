// LeetCode 1765 · 地图中的最高点 / Map of Highest Peak · Medium
// 配套笔记  ../LT_1765_图与网格搜索_地图中的最高点.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,0]]] → [[1,0],[2,1]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #980
// https://leetcode.cn/problems/map-of-highest-peak/
// BFS、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 水域高度必须为 $0$，相邻高度差至多为 $1$，且希望陆地点尽量高。高度实际上是到最近水域的距离。 多源 BFS：所有水域入队并置 $0$，弹出时把未访问邻格设为当前高度加一。距离场即为所求高度图。 根据题目描述，水域的高度必须是 $0$，而任意相邻格子的高度差至多为 $1$。因此，我们可以从所有水域格子出发，用 BFS 搜索相邻且未访问过的格子，将其高度置为当前格子的高度再加一。 最后返回结果矩阵即可。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是整数矩阵 isWater 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
namespace method1 {
class Solution {
public:
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    const int dirs[5] = {-1, 0, 1, 0, -1};

    vector<vector<int>> highestPeak(vector<vector<int>>& isWater) {
        int m = isWater.size(), n = isWater[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        queue<pair<int, int>> q;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans[i][j] = isWater[i][j] - 1;
                if (ans[i][j] == 0) {
                    q.emplace(i, j);
                }
            }
        }
        while (!q.empty()) {
            auto [i, j] = q.front();
            q.pop();
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                    ans[x][y] = ans[i][j] + 1;
                    q.emplace(x, y);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · BFS与位运算
// 方法二仍是多源 BFS，只是按层用 $for$ 弹出当前队列长度，写法与方法一等价，复杂度不变。
// m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1765.Map%20of%20Highest%20Peak/README.md
namespace method2 {
class Solution {
public:
    // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
    const int dirs[5] = {-1, 0, 1, 0, -1};

    vector<vector<int>> highestPeak(vector<vector<int>>& isWater) {
        int m = isWater.size(), n = isWater[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        queue<pair<int, int>> q;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans[i][j] = isWater[i][j] - 1;
                if (ans[i][j] == 0) {
                    q.emplace(i, j);
                }
            }
        }
        while (!q.empty()) {
            for (int t = q.size(); t; --t) {
                auto [i, j] = q.front();
                q.pop();
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                        ans[x][y] = ans[i][j] + 1;
                        q.emplace(x, y);
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 位运算
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/map-of-highest-peak.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m * n)

class Solution {
public:
    vector<vector<int>> highestPeak(vector<vector<int>>& isWater) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        
        vector<pair<int, int>> q;
        for (int r = 0; r < size(isWater); ++r) {
            for (int c = 0; c < size(isWater[0]); ++c) {
                --isWater[r][c];
                if (isWater[r][c] == 0) {
                    q.emplace_back(r, c);
                }
            }
        }
        while (!empty(q)) {
            vector<pair<int, int>> new_q;
            for (const auto& [r, c] : q) {
                for (const auto& [dr, dc] : directions) {
                    int nr = r + dr, nc = c + dc;
                    if (!(0 <= nr && nr < size(isWater) &&
                          0 <= nc && nc < size(isWater[0]) &&
                          isWater[nr][nc] == -1)) {
                        continue;
                    }
                    isWater[nr][nc] = isWater[r][c] + 1;
                    new_q.emplace_back(nr, nc);
                }
            }
            q = move(new_q);
        }
        return isWater;
    }
};
}

using Solution = method1::Solution;
