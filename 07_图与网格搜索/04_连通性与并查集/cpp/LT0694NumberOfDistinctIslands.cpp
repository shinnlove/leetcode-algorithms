// LeetCode 694 · 不同岛屿的数量 / Number of Distinct Islands · Medium
// 配套笔记  ../LT_0694_图与网格搜索_不同岛屿的数量.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]] → 1
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #576
// https://leetcode.cn/problems/number-of-distinct-islands/
// 哈希表 + DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + DFS
// 以 dfs(x, y, h) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 两座岛相同当且仅当平移后重合，旋转镜像不算。记录相对坐标要对齐起点。 DFS 把前进方向与回溯方向都写入路径串，形状不同则序列不同。哈希集合去重后计数。访问过的陆地改成 $0$。 我们遍历网格中的每个位置 $(i, j)$，如果该位置为 $1$，则以其为起始节点开始进行深度优先搜索，过程中将 $1$ 修改为 $0$，并且将搜索的方向记录下来，等搜索结束后将方向序列加入哈希表中，最后返回哈希表中不同方向序列的数量即可。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
namespace method1 {
class Solution {
public:
    int numDistinctIslands(vector<vector<int>>& grid) {
        unordered_set<string> paths;
        string path;
        int m = grid.size(), n = grid[0].size();
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};

        function<void(int, int, int)> dfs = [&](int i, int j, int k) {
            grid[i][j] = 0;
            path += to_string(k);
            for (int h = 1; h < 5; ++h) {
                int x = i + dirs[h - 1], y = j + dirs[h];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y]) {
                    dfs(x, y, h);
                }
            }
            path += to_string(k);
        };

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j]) {
                    dfs(i, j, 0);
                    paths.insert(path);
                    path.clear();
                }
            }
        }
        return paths.size();
    }
};
}

// 解法 2 · 枚举所有候选
// 以 dfs(row, col) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Two islands are considered the same if one can be translated (shifted) to match the other. To identify distinct islands, we need a way to represent each island's shape independent of its position. We do this by normalizing each island: recording each cell's position relative to the island's origin (the first cell we encounter). Then we compare each new island against all previously found unique islands.
// 时间: O(M^2 · N^2) 空间: O(N · M)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-distinct-islands.md
namespace method2 {
class Solution {
public:
    int numDistinctIslands(vector<vector<int>>& grid) {
        this->grid = &grid;
        int m = grid.size(), n = grid[0].size();
        seen.assign(m, vector<bool>(n, false));
        vector<vector<pair<int, int>>> uniqueIslands;

        // Repeatedly start DFS's as long as there are islands remaining.
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                currentIsland.clear();
                rowOrigin = row;
                colOrigin = col;
                dfs(row, col);
                if (currentIsland.empty() || !isUnique(uniqueIslands)) {
                    continue;
                }
                uniqueIslands.push_back(currentIsland);
            }
        }
        return uniqueIslands.size();
    }

private:
    vector<vector<int>>* grid;
    vector<vector<bool>> seen;
    vector<pair<int, int>> currentIsland;
    int rowOrigin, colOrigin;

    bool isUnique(vector<vector<pair<int, int>>>& uniqueIslands) {
        for (auto& otherIsland : uniqueIslands) {
            if (otherIsland.size() != currentIsland.size()) {
                continue;
            }
            if (otherIsland == currentIsland) {
                return false;
            }
        }
        return true;
    }

    // Do a DFS to find all cells in the current island.
    void dfs(int row, int col) {
        auto& g = *grid;
        if (row < 0 || col < 0 || row >= g.size() || col >= g[0].size()) return;
        if (seen[row][col] || g[row][col] == 0) return;
        // 记录已访问的位置 row, col。若其他路径也能到达这里，需要判断标记的有效期。
        seen[row][col] = true;
        currentIsland.push_back({row - rowOrigin, col - colOrigin});
        dfs(row + 1, col);
        dfs(row - 1, col);
        dfs(row, col + 1);
        dfs(row, col - 1);
    }
};
}

// 解法 3 · Hash By Local Coordinates
// 以 dfs(row, col) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Instead of comparing islands one by one, we can use a hash set for O(1) lookup. Each island is represented as a set of relative coordinates (offsets from the origin cell). Since sets of tuples are hashable (using frozenset in Python), we can directly add each island's shape to a set of unique islands. Duplicate shapes will naturally be filtered out.
// 时间: O(M · N) 空间: O(M · N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-distinct-islands.md
namespace method3 {
class Solution {
public:
    int numDistinctIslands(vector<vector<int>>& grid) {
        this->grid = &grid;
        int m = grid.size(), n = grid[0].size();
        seen.assign(m, vector<bool>(n, false));
        set<set<pair<int, int>>> uniqueIslands;

        // Repeatedly start DFS's as long as there are islands remaining.
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                currentIsland.clear();
                rowOrigin = row;
                colOrigin = col;
                dfs(row, col);
                if (!currentIsland.empty()) {
                    uniqueIslands.insert(currentIsland);
                }
            }
        }
        return uniqueIslands.size();
    }

private:
    vector<vector<int>>* grid;
    vector<vector<bool>> seen;
    set<pair<int, int>> currentIsland;
    int rowOrigin, colOrigin;

    // Do a DFS to find all cells in the current island.
    void dfs(int row, int col) {
        auto& g = *grid;
        if (row < 0 || col < 0 || row >= g.size() || col >= g[0].size()) return;
        if (seen[row][col] || g[row][col] == 0) return;
        // 记录已访问的位置 row, col。若其他路径也能到达这里，需要判断标记的有效期。
        seen[row][col] = true;
        currentIsland.insert({row - rowOrigin, col - colOrigin});
        dfs(row + 1, col);
        dfs(row - 1, col);
        dfs(row, col + 1);
        dfs(row, col - 1);
    }
};
}

using Solution = method1::Solution;
