// LeetCode 174 · 地下城游戏 / Dungeon Game · Hard
// 11_动态规划 / 05_网格与路径 · 全局 #447
// https://leetcode.cn/problems/dungeon-game/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0174.Dungeon%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 骑士只能向右或向下，血量随时至少为 $1$，求出发前最少初始血量。自顶向下枚举路径在 $200× 200$ 上不可行。前方需要的血量决定当前最低要求，因此从终点倒推：到达下一格所需血量减去本格收益，再与 $1$ 取最大，避免出现非正血量。两个方向取更省的那条。 我们定义 $dp[i][j]$ 表示从 $(i, j)$ 到终点所需的最小初始值，那么 $dp[i][j]$ 的值可以由 $dp[i+1][j]$ 和 $dp[i][j+1]$ 得到，即： $$ dp[i][j] = max(min(dp[i+1][j], dp[i][j+1]) - dungeon[i][j], 1) $$ 初始时 $dp[m][n-1]$ 和 $dp[m-1][n]$ 都为 $1$，其他位置的值为最大值。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为地牢的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0174.Dungeon%20Game/README.md
namespace method1 {
class Solution {
public:
    int calculateMinimumHP(vector<vector<int>>& dungeon) {
        int m = dungeon.size(), n = dungeon[0].size();
        int dp[m + 1][n + 1];
        memset(dp, 0x3f, sizeof dp);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[m][n - 1] = dp[m - 1][n] = 1;
        for (int i = m - 1; ~i; --i) {
            for (int j = n - 1; ~j; --j) {
                dp[i][j] = max(1, min(dp[i + 1][j], dp[i][j + 1]) - dungeon[i][j]);
            }
        }
        return dp[0][0];
    }
};
}

using Solution = method1::Solution;
