// LeetCode 2257 · 统计网格图中没有被保卫的格子数 / Count Unguarded Cells in the Grid · Medium
// 配套笔记  ../LT_2257_矩阵与模拟_统计网格图中没有被保卫的格子数.md
// 手算样例 1（参数列表 → 参考结果）  [4,6,[[0,0],[1,1],[2,3]],[[0,1],[2,2],[1,4]]] → 7
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #990
// https://leetcode.cn/problems/count-unguarded-cells-in-the-grid/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2257.Count%20Unguarded%20Cells%20in%20the%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 守卫沿行列直到撞墙，求未被注视的空格数。 $mn ≤ 10^5$，不能对每个守卫重复扫完整行。同一方向上，后一个守卫看到的格子会被前面走过，因此从每个守卫向四向走到墙或边界即可，格子至多被覆盖常数次。 网格上墙壁与守卫标为 $2$，空格被看到标为 $1$。四向延伸时遇 $2$ 停止。最后统计仍为 $0$ 的格子。 我们创建一个 $m × n$ 的二维数组 $g$，其中 $g[i][j]$ 表示第 $i$ 行第 $j$ 列的格子。初始时 $g[i][j]$ 的值为 $0$，表示该格子没有被保卫。 然后遍历所有的警卫和墙，将 $g[i][j]$ 的值置为 $2$，这些位置不能被访问。 接下来，我们遍历所有警卫的位置，从该位置出发，向四个方向进行模拟，直到遇到墙或警卫，或者越界。在模拟的过程中，将遇到的格子的值置为 $1$，表示该格子被保卫。 最后，我们遍历 $g$，统计值为 $0$ 的格子的个数，即为答案。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2257.Count%20Unguarded%20Cells%20in%20the%20Grid/README.md
namespace method1 {
class Solution {
public:
    int countUnguarded(int m, int n, vector<vector<int>>& guards, vector<vector<int>>& walls) {
        int g[m][n];
        memset(g, 0, sizeof(g));
        for (auto& e : guards) {
            g[e[0]][e[1]] = 2;
        }
        for (auto& e : walls) {
            g[e[0]][e[1]] = 2;
        }
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        for (auto& e : guards) {
            for (int k = 0; k < 4; ++k) {
                int x = e[0], y = e[1];
                int a = dirs[k], b = dirs[k + 1];
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && g[x + a][y + b] < 2) {
                    x += a;
                    y += b;
                    g[x][y] = 1;
                }
            }
        }
        int ans = 0;
        for (auto& row : g) {
            ans += count(row, row + n, 0);
        }
        return ans;
    }
};
}

// 解法 2 · 二维状态表、递归调用实现
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2257.%20Count%20Unguarded%20Cells%20in%20the%20Grid
namespace method2 {
class Solution {
 public:
  int countUnguarded(int m, int n, vector<vector<int>>& guards,
                     vector<vector<int>>& walls) {
    int ans = 0;
    vector<vector<char>> grid(m, vector<char>(n));
    vector<vector<char>> left(m, vector<char>(n));
    vector<vector<char>> right(m, vector<char>(n));
    vector<vector<char>> up(m, vector<char>(n));
    vector<vector<char>> down(m, vector<char>(n));

    for (const vector<int>& guard : guards)
      grid[guard[0]][guard[1]] = 'G';

    for (const vector<int>& wall : walls)
      grid[wall[0]][wall[1]] = 'W';

    for (int i = 0; i < m; ++i) {
      char lastCell = 0;
      for (int j = 0; j < n; ++j)
        recordOrFill(grid[i][j], lastCell, left[i][j]);
      lastCell = 0;
      for (int j = n - 1; j >= 0; --j)
        recordOrFill(grid[i][j], lastCell, right[i][j]);
    }

    for (int j = 0; j < n; ++j) {
      char lastCell = 0;
      for (int i = 0; i < m; ++i)
        recordOrFill(grid[i][j], lastCell, up[i][j]);
      lastCell = 0;
      for (int i = m - 1; i >= 0; --i)
        recordOrFill(grid[i][j], lastCell, down[i][j]);
    }

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        if (grid[i][j] == 0 && left[i][j] != 'G' && right[i][j] != 'G' &&
            up[i][j] != 'G' && down[i][j] != 'G')
          ++ans;

    return ans;
  }

 private:
  void recordOrFill(char currCell, char& lastCell, char& infoCell) {
    if (currCell == 'G' || currCell == 'W')
      lastCell = currCell;
    else
      infoCell = lastCell;
  }
};
}

using Solution = method1::Solution;
