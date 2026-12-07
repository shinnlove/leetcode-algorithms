// LeetCode 279 · 完全平方数 / Perfect Squares · Medium
// 11_动态规划 / 04_背包与计数 · 全局 #226
// https://leetcode.cn/problems/perfect-squares/
// 动态规划(完全背包)、动态规划优化、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/perfect-squares.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划(完全背包)
// 完全平方数可重复使用，求组成 $n$ 的最少个数，即完全背包。物品为 $1^2,\ldots,m^2$（ $m=⌊\sqrt{n}⌋$）。 $f[i][j]$ 表示用前 $i$ 种平方数凑 $j$ 的最少个数，转移为不选或再加一个 $i^2$。 我们定义 $f[i][j]$ 表示使用数字 $1, 2, …, i$ 的完全平方数组成和为 $j$ 的最少数量。初始时 $f[0][0] = 0$，其余位置的值均为正无穷。 我们可以枚举使用的最后一个数字的数量 $k$，那么： $$ f[i][j] = min(f[i - 1][j], f[i - 1][j - i^2] + 1, …, f[i - 1][j - k × i^2] + k) $$ 其中 $i^2$ 表示最后一个数字 $i$ 的完全平方数。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为 sqrt(n) 的整数部分。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
namespace method1 {
class Solution {
public:
    int numSquares(int n) {
        int m = sqrt(n);
        vector<vector<int>> f(m + 1, vector<int>(n + 1, 1 << 30));
        f[0][0] = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= i * i) {
                    f[i][j] = min(f[i][j], f[i][j - i * i] + 1);
                }
            }
        }
        return f[m][n];
    }
};
}

// 解法 2 · 动态规划优化
// 二维表中 $f[i][j]$ 只依赖 $f[i-1][j]$ 与 $f[i][j-i^2]$，可压成一维，按 $j$ 从小到大更新。
// f[i][j] 只与 f[i - 1][j] 和 f[i][j - i^2] 有关，因此可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
namespace method2 {
class Solution {
public:
    int numSquares(int n) {
        int m = sqrt(n);
        vector<int> f(n + 1, 1 << 30);
        f[0] = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = i * i; j <= n; ++j) {
                f[j] = min(f[j], f[j - i * i] + 1);
            }
        }
        return f[n];
    }
};
}

// 解法 3 · 递归
// We want to express `n` as a sum of the fewest perfect squares. At each step, we can subtract any perfect square that fits, then recursively solve for the remainder. By trying all possible perfect squares and taking the minimum, we find the optimal answer. This brute-force approach explores all combinations but results in repeated subproblems.
// 时间: O(n ^ {√ {n}}) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/perfect-squares.md
namespace method3 {
class Solution {
public:
    int numSquares(int n) {
        return dfs(n);
    }

private:
    int dfs(int target) {
        if (target == 0) {
            return 0;
        }

        int res = target;
        for (int i = 1; i * i <= target; i++) {
            res = min(res, 1 + dfs(target - i * i));
        }
        return res;
    }
};
}

using Solution = method1::Solution;
