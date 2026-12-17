// LeetCode 799 · 香槟塔 / Champagne Tower · Medium
// 配套笔记  ../LT_0799_动态规划_香槟塔.md
// 上层超出一杯的部分向左右均分。
// 手算样例 1（参数列表 → 参考结果）  [1,1,1] → 0.0
// 自测  先列出下一步所有可能分支及各自概率，再检查终止状态是否还会产生后续贡献。
// 11_动态规划 / 10_概率与期望 · 全局 #451
// https://leetcode.cn/problems/champagne-tower/
// 模拟、模拟（空间优化）、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0799.Champagne%20Tower/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/champagne-tower.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 从塔顶倒 $poured$ 杯，求指定杯的容积（至多 $1$）。行数至多 $99$，按层模拟溢出。 一杯超过 $1$ 则多出的一半流向左下与右下。先填当前杯再下溢，查到目标行即可。 我们直接模拟倒香槟的过程。 定义一个二维数组 $f$，其中 $f[i][j]$ 表示第 $i$ 层第 $j$ 个玻璃杯中的香槟量。初始时 $f[0][0] = poured$。 对于每一层，如果当前杯子的香槟量 $f[i][j]$ 大于 $1$，香槟会流向下一层的两个杯子，流入的量为 $\frac{f[i][j]-1}{2}$，即当前杯子的香槟量减去 $1$ 后除以 $2$，然后当前杯子的香槟量更新为 $1$。 模拟结束，返回 $f[query\_row][query\_glass]$ 即可。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为层数，即 query\_row。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0799.Champagne%20Tower/README.md
namespace method1 {
class Solution {
public:
    double champagneTower(int poured, int query_row, int query_glass) {
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        double f[101][101] = {0.0};
        f[0][0] = poured;
        for (int i = 0; i <= query_row; ++i) {
            for (int j = 0; j <= i; ++j) {
                if (f[i][j] > 1) {
                    double half = (f[i][j] - 1) / 2.0;
                    f[i][j] = 1;
                    f[i + 1][j] += half;
                    f[i + 1][j + 1] += half;
                }
            }
        }
        return f[query_row][query_glass];
    }
};
}

// 解法 2 · 模拟（空间优化）
// 第 $i$ 行只依赖第 $i-1$ 行，整表不必保留。一行滚动，溢出写入下一行数组。查询杯可能未满，与 $1$ 取最小。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为层数，即 query\_row。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0799.Champagne%20Tower/README.md
namespace method2 {
class Solution {
public:
    double champagneTower(int poured, int query_row, int query_glass) {
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        double f[101] = {(double) poured};
        double g[101];
        for (int i = 1; i <= query_row; ++i) {
            memset(g, 0, sizeof g);
            for (int j = 0; j < i; ++j) {
                if (f[j] > 1) {
                    double half = (f[j] - 1) / 2.0;
                    g[j] += half;
                    g[j + 1] += half;
                }
            }
            memcpy(f, g, sizeof g);
        }
        return min(1.0, f[query_glass]);
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The recursive solution recalculates the same glasses many times. By storing computed values in a memoization table, we avoid redundant work. Each glass only needs to be computed once since its inflow depends only on the glasses above it.
// 时间: O(n * m) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/champagne-tower.md
namespace method3 {
class Solution {
public:
    double champagneTower(int poured, int query_row, int query_glass) {
        vector<vector<double>> memo(query_row + 5);
        for (int i = 0; i <= query_row + 4; i++) {
            memo[i].resize(i + 1, -1);
        }

        memo[0][0] = poured;
        return min(1.0, rec(memo, query_row, query_glass));
    }

private:
    double rec(vector<vector<double>>& memo, int row, int glass) {
        if (row < 0 || glass < 0 || glass > row) {
            return 0;
        }

        if (memo[row][glass] != -1) {
            // 需要交出的状态是 memo[row][glass]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return memo[row][glass];
        }

        double leftParent = max(0.0, rec(memo, row - 1, glass - 1) - 1);
        double rightParent = max(0.0, rec(memo, row - 1, glass) - 1);

        memo[row][glass] = (leftParent + rightParent) / 2;
        return memo[row][glass];
    }
};
}

using Solution = method1::Solution;
