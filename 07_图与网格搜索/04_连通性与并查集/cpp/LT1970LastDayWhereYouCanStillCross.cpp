// LeetCode 1970 · 你能穿过矩阵的最后一天 / Last Day Where You Can Still Cross · Hard
// 配套笔记  ../LT_1970_图与网格搜索_你能穿过矩阵的最后一天.md
// 手算样例 1（参数列表 → 参考结果）  [2,2,[[1,1],[2,1],[1,2],[2,2]]] → 2
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #771
// https://leetcode.cn/problems/last-day-where-you-can-still-cross/
// 二分查找 + BFS、并查集、BFS、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + BFS
// 陆地逐日变成水域，能从首行走到末行的天数具有单调性：第 $k$ 天可行则更早也可行。 $mn$ 达 $2× 10^4$，可对天数二分再用 BFS 判定。 对中点 $k$ 把前 $k$ 格填成水，从第一行所有陆地出发四向扩展，能抵达最后一行则增大 $k$。 二分次数为对数，每次 BFS 线性于格子数。 我们注意到，如果我们能在第 $k$ 天从最上面一行走到最下面一行，那么对于任意 $0 \lt k' \lt k$，我们也能在第 $k'$ 天从最上面一行走到最下面一行。这存在着单调性，因此，我们可以使用二分查找，找到最大的 $k$，使得我们能在第 $k$ 天从最上面一行走到最下面一行。 我们定义二分查找的左边界 $l = 1$，右边界 $r = |cells|$，其中 $|cells|$ 表示数组 $cells$ 的长度。
// 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
namespace method1 {
class Solution {
public:
    int latestDayToCross(int row, int col, vector<vector<int>>& cells) {
        int l = 1, r = cells.size();
        int g[row][col];
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {0, 1, 0, -1, 0};
        auto check = [&](int k) -> bool {
            memset(g, 0, sizeof(g));
            for (int i = 0; i < k; ++i) {
                g[cells[i][0] - 1][cells[i][1] - 1] = 1;
            }
            queue<pair<int, int>> q;
            for (int j = 0; j < col; ++j) {
                if (g[0][j] == 0) {
                    q.emplace(0, j);
                    g[0][j] = 1;
                }
            }
            while (!q.empty()) {
                auto [x, y] = q.front();
                q.pop();
                if (x == row - 1) {
                    return true;
                }
                for (int i = 0; i < 4; ++i) {
                    int nx = x + dirs[i];
                    int ny = y + dirs[i + 1];
                    if (nx >= 0 && nx < row && ny >= 0 && ny < col && g[nx][ny] == 0) {
                        q.emplace(nx, ny);
                        g[nx][ny] = 1;
                    }
                }
            }
            return false;
        };
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 并查集
// 二分每次重建网格并搜索，常数偏大。倒序把水域变回陆地，用并查集把相邻陆地连通，并增设顶、底两个虚拟结点。 某天恢复后若顶底连通，则前一天仍可穿过，即为最晚日期。只需一次线性扫描。 我们可以先将所有的陆地格子初始化为 $1$，然后倒序遍历数组 $cells$，将每个格子对应的陆地格子变成 $0$，并将其与上下左右的陆地格子合并。我们还需要维护两个虚拟节点 $s$ 和 $t$，分别表示最上面一行和最下面一行的虚拟节点。如果 $s$ 和 $t$ 在并查集中连通，那么说明我们可以在第 $i$ 天从最上面一行走到最下面一行。
// 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数，而 α 表示 Ackermann 函数的反函数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
namespace method2 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int latestDayToCross(int row, int col, vector<vector<int>>& cells) {
        int mn = cells.size();
        UnionFind uf(mn + 2);
        int s = mn, t = mn + 1;
        vector<vector<int>> g(row, vector<int>(col, 1));
        // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        const int dirs[5] = {0, 1, 0, -1, 0};
        for (int i = mn - 1;; --i) {
            int x = cells[i][0] - 1, y = cells[i][1] - 1;
            g[x][y] = 0;
            for (int j = 0; j < 4; ++j) {
                int nx = x + dirs[j], ny = y + dirs[j + 1];
                if (nx >= 0 && nx < row && ny >= 0 && ny < col && g[nx][ny] == 0) {
                    uf.unite(x * col + y, nx * col + ny);
                }
            }
            if (x == 0) {
                uf.unite(s, x * col + y);
            }
            if (x == row - 1) {
                uf.unite(t, x * col + y);
            }
            if (uf.find(s) == uf.find(t)) {
                return i;
            }
        }
    }
};
}

// 解法 3 · BFS、二分查找
// 时间 O(row · col · log (row · col))，空间 O(row · col)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
namespace method3 {
class Solution {
 public:
  int latestDayToCross(int row, int col, vector<vector<int>>& cells) {
    int ans = 0;
    int l = 1;
    // r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
    int r = cells.size() - 1;

    while (l <= r) {
      const int m = (l + r) / 2;
      if (canWalk(m, row, col, cells)) {
        ans = m;
        l = m + 1;
      } else {
        r = m - 1;
      }
    }

    return ans;
  }

 private:
  static constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

  bool canWalk(int day, int row, int col, const vector<vector<int>>& cells) {
    vector<vector<int>> matrix(row, vector<int>(col));
    for (int i = 0; i < day; ++i) {
      const int x = cells[i][0] - 1;
      const int y = cells[i][1] - 1;
      matrix[x][y] = 1;
    }

    queue<pair<int, int>> q;

    for (int j = 0; j < col; ++j)
      if (matrix[0][j] == 0) {
        q.emplace(0, j);
        matrix[0][j] = 1;
      }

    while (!q.empty()) {
      const auto [i, j] = q.front();
      q.pop();
      for (const auto& [dx, dy] : kDirs) {
        const int x = i + dx;
        const int y = j + dy;
        if (x < 0 || x == row || y < 0 || y == col)
          continue;
        if (matrix[x][y] == 1)
          continue;
        if (x == row - 1)
          return true;
        q.emplace(x, y);
        matrix[x][y] = 1;
      }
    }

    return false;
  }
};
}

using Solution = method1::Solution;
