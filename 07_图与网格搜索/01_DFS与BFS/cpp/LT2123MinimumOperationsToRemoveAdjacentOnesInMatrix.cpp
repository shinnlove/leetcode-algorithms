// LeetCode 2123 · 使矩阵中的 1 互不相邻的最小操作数 / Minimum Operations to Remove Adjacent Ones in Matrix · Hard
// 配套笔记  ../LT_2123_图与网格搜索_使矩阵中的_1_互不相邻的最小操作数.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,1],[1,1,1]]] → 3
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1962
// https://leetcode.cn/problems/minimum-operations-to-remove-adjacent-ones-in-matrix/
// 匈牙利算法、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2123.Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2123.%20Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 匈牙利算法
// 每次操作去掉一个 $1$，目标是消灭所有相邻的 $1$ 对，即覆盖全部「相邻 $1$」边的最小点数。网格是二分图：按 $i+j$ 的奇偶分部，相邻格必分属两侧。 二分图最小点覆盖等于最大匹配。 $1$ 的个数与边数在网格规模下可用匈牙利算法求匹配。 将奇数格上的 $1$ 连向相邻的 $1$，对每个左侧点寻找增广路，匹配数即为最少操作次数。
// 时间复杂度 O(mn)。其中 n 和 m 分别是矩阵中 1 的数目以及边的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2123.Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix/README.md
namespace method1 {
class Solution {
public:
    int minimumOperations(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<int> match(m * n, -1);
        unordered_set<int> vis;
        unordered_map<int, vector<int>> g;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if ((i + j) % 2 && grid[i][j]) {
                    int x = i * n + j;
                    if (i < m - 1 && grid[i + 1][j]) {
                        g[x].push_back(x + n);
                    }
                    if (i && grid[i - 1][j]) {
                        g[x].push_back(x - n);
                    }
                    if (j < n - 1 && grid[i][j + 1]) {
                        g[x].push_back(x + 1);
                    }
                    if (j && grid[i][j - 1]) {
                        g[x].push_back(x - 1);
                    }
                }
            }
        }
        int ans = 0;
        function<int(int)> find = [&](int i) -> int {
            for (int& j : g[i]) {
                if (!vis.count(j)) {
                    vis.insert(j);
                    if (match[j] == -1 || find(match[j])) {
                        match[j] = i;
                        return 1;
                    }
                }
            }
            return 0;
        };
        for (auto& [i, _] : g) {
            // 本轮对 ans 的贡献是 find(i)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += find(i);
            vis.clear();
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 时间 O(／V／／E／) = O(m^2n^2)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2123.%20Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix
namespace method2 {
class Solution {
 public:
  int minimumOperations(vector<vector<int>>& grid) {
    const int m = grid.size();
    const int n = grid[0].size();
    int ans = 0;
    vector<vector<int>> seen(m, vector<int>(n));
    vector<vector<int>> match(m, vector<int>(n, -1));

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        if (grid[i][j] == 1 && match[i][j] == -1) {
          const int sessionId = i * n + j;
          seen[i][j] = sessionId;
          ans += dfs(grid, i, j, sessionId, seen, match);
        }

    return ans;
  }

 private:
  static constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

  int dfs(const vector<vector<int>>& grid, int i, int j, int sessionId,
          vector<vector<int>>& seen, vector<vector<int>>& match) {
    const int m = grid.size();
    const int n = grid[0].size();

    for (const auto& [dx, dy] : kDirs) {
      const int x = i + dx;
      const int y = j + dy;
      if (x < 0 || x == m || y < 0 || y == n)
        continue;
      if (grid[x][y] == 0 || seen[x][y] == sessionId)
        continue;
      seen[x][y] = sessionId;
      if (match[x][y] == -1 ||
          dfs(grid, match[x][y] / n, match[x][y] % n, sessionId, seen, match)) {
        match[x][y] = i * n + j;
        match[i][j] = x * n + y;
        return 1;
      }
    }

    return 0;
  }
};
}

// 解法 3 · 哈希计数、栈
// 以 dfs(a, 0, g, btoa, A, B) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(m * n * sqrt(m + n))，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-remove-adjacent-ones-in-matrix.cpp
namespace method3 {
// Time:  O(m * n * sqrt(m + n))
// Space: O(m * n)

// template from https://github.com/kth-competitive-programming/kactl/blob/main/content/graph/hopcroftKarp.h
bool dfs(int a, int L, vector<vector<int>>& g, vector<int>& btoa, vector<int>& A, vector<int>& B) {
    if (A[a] != L) return 0;
    A[a] = -1;
    for (int b : g[a]) if (B[b] == L + 1) {
        B[b] = 0;
        if (btoa[b] == -1 || dfs(btoa[b], L + 1, g, btoa, A, B))
            return btoa[b] = a, 1;
    }
    return 0;
}

int hopcroftKarp(vector<vector<int>>& g, vector<int>& btoa) {
    int res = 0;
    vector<int> A(g.size()), B(btoa.size()), cur, next;
    for (;;) {
        fill(begin(A), end(A), 0);
        fill(begin(B), end(B), 0);
        /// Find the starting nodes for BFS (i.e. layer 0).
        cur.clear();
        for (int a : btoa) if(a != -1) A[a] = -1;
        for (int a = 0; a < size(g); ++a) if(A[a] == 0) cur.push_back(a);
        /// Find all layers using bfs.
        for (int lay = 1;; lay++) {
            bool islast = 0;
            next.clear();
            for (int a : cur) for (int b : g[a]) {
                if (btoa[b] == -1) {
                    B[b] = lay;
                    islast = 1;
                }
                else if (btoa[b] != a && !B[b]) {
                    B[b] = lay;
                    next.push_back(btoa[b]);
                }
            }
            if (islast) break;
            if (next.empty()) return res;
            for (int a : next) A[a] = lay;
            cur.swap(next);
        }
        /// Use DFS to scan for augmenting paths.
        for (int a = 0; a < size(g); ++a)
            res += dfs(a, 0, g, btoa, A, B);
    }
}

class Solution {
public:
    int minimumOperations(vector<vector<int>>& grid) {
        vector<vector<int>> adj;
        vector<unordered_map<int, int>> ids(2);
        vector<vector<bool>> lookup(size(grid), vector<bool>(size(grid[0])));
        for (int i = 0; i < size(grid); ++i) {
            for (int j = 0; j < size(grid[0]); ++j) {
                if (!grid[i][j]) {
                    continue;
                }
                iter_dfs(grid, i, j, &lookup, &ids, &adj);
            }
        }
        vector<int> b(size(ids[1]), -1);
        return hopcroftKarp(adj, b);
    }

private:
    void iter_dfs(const vector<vector<int>>& grid, int i, int j,
                  vector<vector<bool>> *lookup,
                  vector<unordered_map<int, int>> *ids,
                  vector<vector<int>> *adj) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        if ((*lookup)[i][j]) {
            return;
        }
        auto get_id = [&grid, &ids](int i, int j, int color) {
            const int x = size(grid[0]) * i + j;
            if (!(*ids)[color].count(x)) {
                (*ids)[color][x] = size((*ids)[color]);
            }
            return (*ids)[color][x];
        };

        (*lookup)[i][j] = true;
        vector<tuple<int, int, int>> stk = {{i, j, (i + j) % 2}};
        while (!empty(stk)) {
            const auto [i, j, color] = stk.back(); stk.pop_back();
            for (const auto& [di, dj] : directions) {
                const int ni = i + di, nj = j + dj;
                if (!(0 <= ni && ni < size(grid) &&
                      0 <= nj && nj < size(grid[0]) &&
                      grid[ni][nj])) {
                    continue;
                }
                if (!color) {
                    const int x = get_id(i, j, color);
                    const int y = get_id(ni, nj, color ^ 1);
                    adj->resize(size((*ids)[0]));
                    (*adj)[x].emplace_back(y);
                }
                if ((*lookup)[ni][nj]) {
                    continue;
                }
                (*lookup)[ni][nj] = true;
                stk.emplace_back(ni, nj, color ^ 1);
            }
        }
    }
};
}

using Solution = method1::Solution;
