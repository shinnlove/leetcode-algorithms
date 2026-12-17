// LeetCode 322 · 零钱兑换 / Coin Change · Medium
// 配套笔记  ../LT_0322_动态规划_零钱兑换.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,5],11] → 3
// 自测  金额 0 需要 0 枚，无法凑出的金额才返回 −1。[1,3,4] 凑 6 时贪心选 4 会多用一枚。
// 11_动态规划 / 04_背包与计数 · 全局 #38
// https://leetcode.cn/problems/coin-change/
// 动态规划(完全背包)、动态规划优化、在可达金额图中分层 BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划(完全背包)
// 每种硬币可用任意多次，求凑出 $amount$ 的最少枚数。完全背包：物品为硬币、容量为金额。若 DFS 搜索组合，金额较大时重复子问题多。 定义 $f[i][j]$ 为用前 $i$ 种硬币凑 $j$ 的最少枚数。不选第 $i$ 种则继承 $f[i-1][j]$；若 $j≥ x$ 则可从 $f[i][j-x]$ 再加一枚。 $f[0][0]=0$，其余为无穷，无法凑出返回 $-1$。 我们定义 $f[i][j]$ 表示使用前 $i$ 种硬币，凑出金额 $j$ 的最少硬币数。初始时 $f[0][0] = 0$，其余位置的值均为正无穷。 我们可以枚举使用的最后一枚硬币的数量 $k$，那么有： $$ f[i][j] = min(f[i - 1][j], f[i - 1][j - x] + 1, …, f[i - 1][j - k × x] + k) $$ 其中 $x$ 表示第 $i$ 种硬币的面值。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为硬币的种类数和总金额。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
namespace method1 {
class Solution {
public:
    int coinChange(vector<int>& coins, int amount) {
        int m = coins.size(), n = amount;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[m + 1][n + 1];
        memset(f, 0x3f, sizeof(f));
        f[0][0] = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= coins[i - 1]) {
                    // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i][j], f[i][j - coins[i - 1]] + 1);
                }
            }
        }
        return f[m][n] > n ? -1 : f[m][n];
    }
};
}

// 解法 2 · 动态规划优化
// 方法一中 $f[i][j]$ 只读 $f[i-1][j]$ 与 $f[i][j-x]$。压成一维后内层对金额递增，使 $f[j-x]$ 已含本枚硬币。空间降为 $O(amount)$，转移不变。 相似题目： - 279. 完全平方数
// 我们注意到 f[i][j] 只与 f[i - 1][j] 和 f[i][j - x] 有关，因此我们可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
namespace method2 {
class Solution {
public:
    int coinChange(vector<int>& coins, int amount) {
        int n = amount;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1];
        memset(f, 0x3f, sizeof(f));
        f[0] = 0;
        for (int x : coins) {
            for (int j = x; j <= n; ++j) {
                // 2. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[j] = min(f[j], f[j - x] + 1);
            }
        }
        return f[n] > n ? -1 : f[n];
    }
};
}

// 解法 3 · 在可达金额图中分层 BFS
// Think of each amount as a node in a graph. - From a current amount `x`, you can go to `x + coin` for every coin. - Each edge represents using one coin. - We want the minimum number of coins, which means the shortest path from `0` to `amount`. This makes the problem a shortest path in an unweighted graph, so Breadth First Search (BFS) is a natural fit. BFS explores level by level: - Level 1 → amounts reachable using 1 coin -…
// 时间: O(n * t) 空间: O(t)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
namespace method3 {
class Solution {
public:
    int coinChange(vector<int>& coins, int amount) {
        if (amount == 0) return 0;

        queue<int> q;
        q.push(0);
        vector<bool> seen(amount + 1, false);
        seen[0] = true;
        int res = 0;

        while (!q.empty()) {
            res++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int cur = q.front();
                q.pop();
                for (int coin : coins) {
                    if (coin > amount - cur) continue;
                    int nxt = cur + coin;
                    if (nxt == amount) return res;
                    if (seen[nxt]) continue;
                    seen[nxt] = true;
                    q.push(nxt);
                }
            }
        }

        return -1;
    }
};
}

using Solution = method1::Solution;
