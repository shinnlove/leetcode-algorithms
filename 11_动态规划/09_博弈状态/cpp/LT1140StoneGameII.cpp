// LeetCode 1140 · 石子游戏 II / Stone Game II · Medium
// 配套笔记  ../LT_1140_动态规划_石子游戏_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,7,9,4,4]] → 10
// 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
// 11_动态规划 / 09_博弈状态 · 全局 #634
// https://leetcode.cn/problems/stone-game-ii/
// 前缀和 + 记忆化搜索、动态规划 (自顶向下)、动态规划 (自顶向下) + 后缀 Sum
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1140.Stone%20Game%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 记忆化搜索
// 双方轮流从剩余前缀取 $1..2M$ 堆，状态为起点下标与当前 $M$。直接搜索重复子问题很多。前缀和给出「从 $i$ 到末尾的石子总和」，当前人得到的是该总和减去对手在新状态的最优。 若 $2M$ 已覆盖剩余堆，则一次取完；否则枚举取堆数并记忆化。爱丽丝从 $(0,1)$ 出发。 由于玩家每次可以拿走前 $X$ 堆的所有石子，也就是说能拿走一个区间的石子，因此，我们可以先预处理出一个长度为 $n+1$ 的前缀和数组 $s$，其中 $s[i]$ 表示数组 `piles` 的前 $i$ 个元素的和。 然后我们设计一个函数 $dfs(i, m)$，表示当前轮到的人可以从数组 `piles` 的下标 $i$ 开始拿，且当前的 $M$ 为 $m$ 时，当前轮到的人能够拿到的最大石子数。初始时爱丽丝从下标 $0$ 开始，且 $M=1$，所以我们需要求的答案为 $dfs(0, 1)$。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为数组 piles 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1140.Stone%20Game%20II/README.md
namespace method1 {
class Solution {
public:
    int stoneGameII(vector<int>& piles) {
        int n = piles.size();
        int s[n + 1];
        s[0] = 0;
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + piles[i];
        }
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n][n + 1];
        memset(f, 0, sizeof f);
        function<int(int, int)> dfs = [&](int i, int m) -> int {
            if (m * 2 >= n - i) {
                // 2. 需要交出的状态是 s[n] - s[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return s[n] - s[i];
            }
            if (f[i][m]) {
                // 3. 需要交出的状态是 f[i][m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][m];
            }
            int res = 0;
            for (int x = 1; x <= m << 1; ++x) {
                res = max(res, s[n] - s[i] - dfs(i + x, max(x, m)));
            }
            return f[i][m] = res;
        };
        return dfs(0, 1);
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// This is a two-player game where Alice and Bob take turns picking piles from the front. The key insight is that both players play optimally, meaning Alice tries to maximize her score while Bob tries to minimize Alice's score. We can model this using recursion with memoization, tracking whose turn it is, the current index, and the value of `M`. When it's Alice's turn, she picks the option that maximizes her total; when it's B…
// 时间: O(n ^ 3) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
namespace method2 {
class Solution {
private:
    vector<vector<vector<int>>> dp;

public:
    int stoneGameII(vector<int>& piles) {
        int n = piles.size();
        dp.resize(2, vector<vector<int>>(n, vector<int>(n + 1, -1)));
        return dfs(1, 0, 1, piles);
    }

private:
    int dfs(int alice, int i, int M, vector<int>& piles) {
        if (i == piles.size()) return 0;
        if (dp[alice][i][M] != -1) return dp[alice][i][M];

        int res = alice == 1 ? 0 : INT_MAX;
        int total = 0;

        for (int X = 1; X <= 2 * M; X++) {
            if (i + X > piles.size()) break;
            // 1. 本轮对 total 的贡献是 piles[i + X - 1]。手推时保留累加前后的两个值，检查是否多算了一次。
            total += piles[i + X - 1];
            if (alice == 1) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, total + dfs(0, i + X, max(M, X), piles));
            } else {
                // 3. res 是滚动维护的历史最小值。新候选 dfs(1, i + X, max(M, X), piles) 不能改进时保留原值。
                res = min(res, dfs(1, i + X, max(M, X), piles));
            }
        }

        dp[alice][i][M] = res;
        return dp[alice][i][M];
    }
};
}

// 解法 3 · 动态规划 (自顶向下) + 后缀 Sum
// 以 dfs(0, 1, piles) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Instead of tracking both players separately, we can simplify by focusing on a single player's perspective. At each position, the current player wants to maximize their own score. The trick is that whatever stones remain after the current player's turn will be split optimally by the opponent. Using suffix sums, if the current player takes some stones, their score equals those stones plus whatever remains minus the opponent's…
// 时间: O(n ^ 3) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
namespace method3 {
class Solution {
private:
    vector<vector<int>> dp;
    vector<int> suffixSum;

public:
    int stoneGameII(vector<int>& piles) {
        int n = piles.size();
        dp.resize(n, vector<int>(n + 1, -1));

        suffixSum.resize(n);
        suffixSum[n - 1] = piles[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixSum[i] = piles[i] + suffixSum[i + 1];
        }

        return dfs(0, 1, piles);
    }

private:
    int dfs(int i, int M, vector<int>& piles) {
        if (i == suffixSum.size()) return 0;
        if (dp[i][M] != -1) return dp[i][M];

        int res = 0;
        for (int X = 1; X <= 2 * M; X++) {
            if (i + X > suffixSum.size()) break;
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, suffixSum[i] - dfs(i + X, max(M, X), piles));
        }

        return dp[i][M] = res;
    }
};
}

using Solution = method1::Solution;
