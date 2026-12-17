// LeetCode 2017 · 网格游戏 / Grid Game · Medium
// 配套笔记  ../LT_2017_前后缀与差分_网格游戏.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,5,4],[1,5,1]]] → 4
// 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
// 13_前后缀与差分 / 05_二维前缀和 · 全局 #1814
// https://leetcode.cn/problems/grid-game/
// 前缀和、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2017.Grid%20Game/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grid-game.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 两行网格，第一个机器人从左上到右下只能先右后下再右，拐弯列 $j$ 唯一决定其路径。第二个机器人在剩余格子中取最优，只会走「第一行 $j$ 右侧」或「第二行 $j$ 左侧」之一。 $n ≤ 5 × 10^4$，枚举 $j$ 须 $O(1)$ 得到两段和。用第一行剩余后缀 $s_1$ 与第二行已走前缀 $s_2$，第二个机器人得 $max(s_1,s_2)$。 第一个机器人要最小化该值，故对每个 $j$ 取 $min$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是网格的列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2017.Grid%20Game/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    long long gridGame(vector<vector<int>>& grid) {
        ll ans = LONG_MAX;
        int n = grid[0].size();
        ll s1 = 0, s2 = 0;
        for (int& v : grid[0]) s1 += v;
        for (int j = 0; j < n; ++j) {
            s1 -= grid[0][j];
            // ans 是滚动维护的历史最小值。新候选 max(s1, s2) 不能改进时保留原值。
            ans = min(ans, max(s1, s2));
            s2 += grid[1][j];
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// Robot 1 must go right along row `0`, drop down to row `1` at some column, then continue right. After Robot 1 collects its points (setting those cells to `0`), Robot 2 follows optimally. Robot 1 wants to minimize Robot 2's maximum possible score. We try every possible column where Robot 1 drops down and simulate Robot 2's best response.
// 时间: O(n ^ 3) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grid-game.md
namespace method2 {
class Solution {
public:
    long long gridGame(vector<vector<int>>& grid) {
        int cols = grid[0].size();
        // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long res = LLONG_MAX;

        long long top1 = 0;
        for (int i = 0; i < cols; i++) {
            top1 += grid[0][i];
            long long bottom1 = 0;
            for (int j = i; j < cols; j++) {
                bottom1 += grid[1][j];
            }

            long long top2 = 0, robot2 = 0;
            for (int j = 0; j < cols; j++) {
                if (j > i) {
                    top2 += grid[0][j];
                }

                long long bottom2 = 0;
                for (int k = j; k < i; k++) {
                    bottom2 += grid[1][k];
                }
                // 2. robot2 是滚动维护的历史最大值。新候选 top2 + bottom2 不能改进时保留原值。
                robot2 = max(robot2, top2 + bottom2);
            }

            // 3. res 是滚动维护的历史最小值。新候选 robot2 不能改进时保留原值。
            res = min(res, robot2);
        }

        return res;
    }
};
}

// 解法 3 · 前缀和 (空间压缩)
// We can avoid storing prefix arrays by maintaining running sums. Start with `topSum` as the total of the top row and `bottomSum` as `0`. As we iterate, subtract from `topSum` (simulating Robot 1 taking cells from the top) and add to `bottomSum` (accumulating what Robot 2 could take from below).
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grid-game.md
namespace method3 {
class Solution {
public:
    long long gridGame(vector<vector<int>>& grid) {
        // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long res = LLONG_MAX;
        long long topSum = accumulate(grid[0].begin(), grid[0].end(), 0LL);
        long long bottomSum = 0;

        for (int i = 0; i < grid[0].size(); i++) {
            topSum -= grid[0][i];
            // 2. res 是滚动维护的历史最小值。新候选 max(topSum, bottomSum) 不能改进时保留原值。
            res = min(res, max(topSum, bottomSum));
            bottomSum += grid[1][i];
        }

        return res;
    }
};
}

using Solution = method1::Solution;
