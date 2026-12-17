// LeetCode 37 · 解数独 / Sudoku Solver · Hard
// 配套笔记  ../LT_0037_回溯_解数独.md
// 数独行列宫约束，选择更少候选的位置可加速。
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #323
// https://leetcode.cn/problems/sudoku-solver/
// 回溯、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0037.Sudoku%20Solver/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/37.%20Sudoku%20Solver
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯
// 以 dfs(k + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 空格最多八十余个，每个有 $9$ 种填法，直接枚举全部填法不可行。必须在违反行、列、宫约束时立即停止。 与「有效的数独」相同，反复扫描棋盘以检查某数字是否已用，代价较高。我们可以先将已填数字记入 $row$、 $col$、 $block$，再只对空格列表 $t$ 做搜索。 $dfs(k)$ 处理第 $k$ 个空格，枚举尚未占用的 $v$，写入后递归；找到解后用 $ok$ 截断，不再继续换数。回溯时恢复占用标记，成功路径上棋盘中的数字予以保留。 我们用数组 $row$, $col$, $box$ 分别记录每一行、每一列、每个 3x3 宫格中数字是否出现过。如果数字 $i$ 在第 $r$ 行、第 $c$ 列、第 $b$ 个 3x3 宫格中出现过，那么 $row[r][i]$, $col[c][i]$, $box[b][i]$ 都为 $true$。
// 保守时间 O(9^E)，辅助空间 O(E+81)，E 为空格数；固定 9×9 题面下约束数组大小为常数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0037.Sudoku%20Solver/README.md
namespace method1 {
class Solution {
public:
    void solveSudoku(vector<vector<char>>& board) {
        bool row[9][9] = {false};
        bool col[9][9] = {false};
        bool block[3][3][9] = {false};
        bool ok = false;
        vector<pair<int, int>> t;
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                if (board[i][j] == '.') {
                    t.push_back({i, j});
                } else {
                    int v = board[i][j] - '1';
                    row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                }
            }
        }
        auto dfs = [&](this auto&& dfs, int k) -> void {
            if (k == t.size()) {
                ok = true;
                return;
            }
            int i = t[k].first, j = t[k].second;
            for (int v = 0; v < 9; ++v) {
                if (!row[i][v] && !col[j][v] && !block[i / 3][j / 3][v]) {
                    row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                    board[i][j] = v + '1';
                    dfs(k + 1);
                    row[i][v] = col[j][v] = block[i / 3][j / 3][v] = false;
                }
                if (ok) {
                    return;
                }
            }
        };
        dfs(0);
    }
};
}

// 解法 2 · 位运算
// 时间 NP-Complete，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/37.%20Sudoku%20Solver
namespace method2 {
class Solution {
 public:
  void solveSudoku(vector<vector<char>>& board) {
    solve(board, 0);
  }

 private:
  bool solve(vector<vector<char>>& board, int s) {
    if (s == 81)
      return true;

    const int i = s / 9;
    const int j = s % 9;

    if (board[i][j] != '.')
      return solve(board, s + 1);

    for (char c = '1'; c <= '9'; ++c)
      if (isValid(board, i, j, c)) {
        board[i][j] = c;
        if (solve(board, s + 1))
          return true;
        board[i][j] = '.';
      }

    return false;
  }

  bool isValid(vector<vector<char>>& board, int row, int col, char c) {
    for (int i = 0; i < 9; ++i)
      if (board[i][col] == c || board[row][i] == c ||
          board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c)
        return false;
    return true;
  }
};
}

// 解法 3 · 回溯 (哈希集合)
// 以 dfs(board, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间: O(9 ^ m) 空间: O(m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sudoku-solver.md
namespace method3 {
class Solution {
    vector<unordered_set<char>> rows, cols, boxes;
    vector<pair<int, int>> empty;

public:
    void solveSudoku(vector<vector<char>>& board) {
        rows.assign(9, {});
        cols.assign(9, {});
        boxes.assign(9, {});

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    empty.push_back({r, c});
                } else {
                    char ch = board[r][c];
                    rows[r].insert(ch);
                    cols[c].insert(ch);
                    boxes[(r / 3) * 3 + c / 3].insert(ch);
                }
            }
        }

        dfs(board, 0);
    }

private:
    bool dfs(vector<vector<char>>& board, int i) {
        if (i == empty.size()) return true;

        auto [r, c] = empty[i];
        int b = (r / 3) * 3 + c / 3;
        for (char ch = '1'; ch <= '9'; ch++) {
            if (rows[r].count(ch) || cols[c].count(ch) || boxes[b].count(ch)) {
                continue;
            }
            board[r][c] = ch;
            rows[r].insert(ch);
            cols[c].insert(ch);
            boxes[b].insert(ch);
            if (dfs(board, i + 1)) return true;
            rows[r].erase(ch);
            cols[c].erase(ch);
            boxes[b].erase(ch);
        }
        board[r][c] = '.';
        return false;
    }
};
}

using Solution = method1::Solution;
