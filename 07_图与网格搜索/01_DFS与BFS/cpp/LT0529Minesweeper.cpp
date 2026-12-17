// LeetCode 529 · 扫雷游戏 / Minesweeper · Medium
// 配套笔记  ../LT_0529_图与网格搜索_扫雷游戏.md
// 按相邻地雷计数决定是否继续扩展。
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #504
// https://leetcode.cn/problems/minesweeper/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0529.Minesweeper/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(x, y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 扫雷规则是：点到雷则标 `X`；否则统计八邻地雷数，有雷则写成数字，无数则标 `B` 并向四周空白继续展开。模拟一次点击即可，不必搜索整盘。 点中 `M` 直接改 `X`。否则 DFS：先数邻雷，有则写数字并停止，否则写 `B` 并对相邻 `E` 递归。每个格子至多展开一次，保证不会重复搜索。 我们记 $click = (i, j)$，如果 $board[i][j]$ 等于 `'M'`，那么直接将 $board[i][j]$ 的值改为 `'X'` 即可。否则，我们需要统计 $board[i][j]$ 周围的地雷数量 $cnt$，如果 $cnt$ 不为 $0$，那么将 $board[i][j]$ 的值改为 $cnt$ 的字符串形式。否则，将 $board[i][j]$ 的值改为 `'B'`，并且递归地搜索处理 $board[i][j]$ 周围的未挖出的方块。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组 board 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0529.Minesweeper/README.md
namespace method1 {
class Solution {
public:
    vector<vector<char>> updateBoard(vector<vector<char>>& board, vector<int>& click) {
        int m = board.size(), n = board[0].size();
        int i = click[0], j = click[1];

        function<void(int, int)> dfs = [&](int i, int j) {
            int cnt = 0;
            for (int x = i - 1; x <= i + 1; ++x) {
                for (int y = j - 1; y <= j + 1; ++y) {
                    if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'M') {
                        ++cnt;
                    }
                }
            }
            if (cnt) {
                board[i][j] = cnt + '0';
            } else {
                board[i][j] = 'B';
                for (int x = i - 1; x <= i + 1; ++x) {
                    for (int y = j - 1; y <= j + 1; ++y) {
                        if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'E') {
                            dfs(x, y);
                        }
                    }
                }
            }
        };

        if (board[i][j] == 'M') {
            board[i][j] = 'X';
        } else {
            dfs(i, j);
        }
        return board;
    }
};
}

// 解法 2 · 广度优先搜索
// 时间 O(m * n)，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minesweeper.cpp
namespace method2 {
class Solution {
public:
    vector<vector<char>> updateBoard(vector<vector<char>>& board, vector<int>& click)  {
        if (board[click[0]][click[1]] == 'M') {
            board[click[0]][click[1]] = 'X';
            return board;
        }
        vector<pair<int, int>> q;
        q.emplace_back(click[0], click[1]);
        while (!empty(q)) {
            vector<pair<int, int>> new_q;
            for (const auto& [r, c] : q) {
                int cnt = 0;
                vector<pair<int, int>> adj;
                for (int dr = -1; dr < 2; ++dr) {
                    for (int dc = -1; dc < 2; ++dc) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        const int nr = r + dr, nc = c + dc;
                        if (!(0 <= nr && nr < size(board) && 0 <= nc && nc < size(board[0]))) {
                            continue;
                        }
                        if (board[nr][nc] == 'M') {
                            ++cnt;
                        } else if (board[nr][nc] == 'E') {
                            adj.emplace_back(nr, nc);
                        }
                    }
                }
                if (cnt) {
                    board[r][c] = cnt + '0';
                    continue;
                }
                board[r][c] = 'B';
                for (const auto& [nr, nc] : adj) {
                    board[nr][nc] = ' ';
                    new_q.emplace_back(nr, nc);
                }
            }
            q = move(new_q);
        }
        return board;
    }
};
}

using Solution = method1::Solution;
