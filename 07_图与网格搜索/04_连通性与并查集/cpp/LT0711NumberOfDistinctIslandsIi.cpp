// LeetCode 711 · 不同岛屿的数量 II / Number of Distinct Islands II · Hard
// 配套笔记  ../LT_0711_图与网格搜索_不同岛屿的数量_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]] → 1
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1358
// https://leetcode.cn/problems/number-of-distinct-islands-ii/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS与排序
// 统计网格中四连通岛屿的个数，旋转与镜像视为同一形状。网格不超过 $50× 50$，枚举每个岛屿后比较形状是可行的。 普通「不同岛屿」只需把相对坐标规范化；本题同一块陆地在 $8$ 种二面体变换下都算相同，因此要把每种变换后的坐标都算出来，再平移到原点并取其中字典序最小者作为签名。 DFS 收集一座岛的格子，对 $(i,j)$ 生成 $(\pm i,\pm j)$ 与 $(\pm j,\pm i)$ 共八组，各组排序后减去首点，再在八组中取最小元组放入集合。集合大小即为答案。
// n 个格子。对每个岛的八种变换归一化、排序，整体 O(n log n) 时间，空间 O(n)，含形状签名。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
namespace method1 {
typedef pair<int, int> PII;

class Solution {
public:
    int numDistinctIslands2(vector<vector<int>>& grid) {
        set<vector<PII>> s;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (grid[i][j]) {
                    vector<PII> shape;
                    dfs(i, j, grid, shape);
                    s.insert(normalize(shape));
                }
            }
        }
        return s.size();
    }

    vector<PII> normalize(vector<PII>& shape) {
        vector<vector<PII>> shapes(8);
        for (auto& e : shape) {
            int i = e.first, j = e.second;
            shapes[0].push_back({i, j});
            shapes[1].push_back({i, -j});
            shapes[2].push_back({-i, j});
            shapes[3].push_back({-i, -j});
            shapes[4].push_back({j, i});
            shapes[5].push_back({j, -i});
            shapes[6].push_back({-j, -i});
            shapes[7].push_back({-j, i});
        }
        for (auto& e : shapes) {
            // 1. 直接重排 e 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(e.begin(), e.end());
            for (int k = e.size() - 1; k >= 0; --k) {
                e[k].first -= e[0].first;
                e[k].second -= e[0].second;
            }
        }
        // 2. 直接重排 shapes 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(shapes.begin(), shapes.end());
        return shapes[0];
    }

    void dfs(int i, int j, vector<vector<int>>& grid, vector<PII>& shape) {
        shape.push_back({i, j});
        grid[i][j] = 0;
        // 3. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < grid.size() && y >= 0 && y < grid[0].size() && grid[x][y] == 1)
                dfs(x, y, grid, shape);
        }
    }
};
}

// 解法 2 · 深度优先搜索、排序、哈希集合
// 以 dfs(i, j, &grid, &island) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O((m * n) * log(m * n))，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-islands-ii.cpp
namespace method2 {
// Time:  O((m * n) * log(m * n))
// Space: O(m * n)

class Solution {
public:
    int numDistinctIslands2(vector<vector<int>>& grid) {
        unordered_set<vector<pair<int, int>>, VectorHash> islands;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[i].size(); ++j) {
                if (grid[i][j] == 1) {
                    vector<pair<int, int>> island;
                    if (dfs(i, j, &grid, &island)) {
                        islands.emplace(normalize(island));
                    }
                }
            }
        }
        return islands.size();
    }

private:
    struct VectorHash {
        size_t operator()(const std::vector<pair<int, int>>& v) const {
            size_t seed = 0;
            for (const auto& i : v) {
                seed ^= std::hash<int>{}(i.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
                seed ^= std::hash<int>{}(i.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            }
            return seed;
        }
    };

    bool dfs(const int i, const int j,
             vector<vector<int>> *grid, vector<pair<int, int>> *island) {
        
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions{{1, 0}, {-1, 0},
                                                       {0, 1}, {0, -1}};

        if (i < 0 || i >= grid->size() ||
            j < 0 || j >= (*grid)[0].size() ||
            (*grid)[i][j] <= 0) {
            return false;
        }
        (*grid)[i][j] *= -1;
        island->emplace_back(i, j);
        for (const auto& direction : directions) {
            dfs(i + direction.first, j + direction.second, grid, island);
        }
        return true;
    }
    
    vector<pair<int,int>> normalize(const vector<pair<int, int>>& island) {
        vector<vector<pair<int,int>>> shapes(8);
        for (const auto& p : island) {
            int x, y;
            tie(x, y) = p;
            vector<pair<int, int>> rotations_and_reflections{{ x,  y}, { x, -y}, {-x,  y}, {-x, -y},
                                                             { y,  x}, { y, -x}, {-y,  x}, {-y, -x}};
            for (int i = 0; i < rotations_and_reflections.size(); ++i) {
                shapes[i].emplace_back(rotations_and_reflections[i]);
            }
        }
        for (auto& shape : shapes) {
            sort(shape.begin(), shape.end());  // Time: O(ilogi), i is the size of the island, the max would be (m * n)
            const auto origin = shape.front();
            for (auto& p : shape) {
                p = {p.first  - origin.first,
                     p.second - origin.second};
            }
        }
        return *min_element(shapes.begin(), shapes.end());
    }    
};
}

using Solution = method1::Solution;
