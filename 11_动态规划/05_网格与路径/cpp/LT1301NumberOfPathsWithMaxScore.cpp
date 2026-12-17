// LeetCode 1301 · 最大得分的路径数目 / Number of Paths with Max Score · Hard
// 配套笔记  ../LT_1301_动态规划_最大得分的路径数目.md
// 手算样例 1（参数列表 → 参考结果）  [["E23","2X2","12S"]] → [7,1]
// 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
// 11_动态规划 / 05_网格与路径 · 全局 #1899
// https://leetcode.cn/problems/number-of-paths-with-max-score/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 从右下走到左上，每步只能向左、向上或左上。若枚举全部路径再比较得分， $n ≤ 100$，路径条数随格子增长而迅速增加，无法完成。同一格子会被多条路径到达，且题目同时要求最大得分及其方案数。 因此从终点倒推：记 $f[i][j]$ 为到达 $(i,j)$ 的最大得分， $g[i][j]$ 为取得该得分的方案数。格子 $(i,j)$ 只可能来自 $(i+1,j)$、 $(i,j+1)$、 $(i+1,j+1)$ 三者中可达且得分最优的前驱；得分严格更优则覆盖方案数，得分相同则累加。障碍与起点不计入数字，最后对方案数取模。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
namespace method1 {
class Solution {
public:
    vector<int> pathsWithMaxScore(vector<string>& board) {
        int n = board.size();
        const int mod = 1e9 + 7;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n][n];
        int g[n][n];
        memset(f, -1, sizeof(f));
        memset(g, 0, sizeof(g));
        f[n - 1][n - 1] = 0;
        g[n - 1][n - 1] = 1;

        auto update = [&](int i, int j, int x, int y) {
            if (x >= n || y >= n || f[x][y] == -1 || board[i][j] == 'X' || board[i][j] == 'S') {
                return;
            }
            if (f[x][y] > f[i][j]) {
                f[i][j] = f[x][y];
                g[i][j] = g[x][y];
            } else if (f[x][y] == f[i][j]) {
                g[i][j] = (g[i][j] + g[x][y]) % mod;
            }
        };

        for (int i = n - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                update(i, j, i + 1, j);
                update(i, j, i, j + 1);
                update(i, j, i + 1, j + 1);
                if (f[i][j] != -1) {
                    if (board[i][j] >= '0' && board[i][j] <= '9') {
                        f[i][j] += (board[i][j] - '0');
                    }
                }
            }
        }
        vector<int> ans(2);
        if (f[0][0] != -1) {
            ans[0] = f[0][0];
            ans[1] = g[0][0];
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
