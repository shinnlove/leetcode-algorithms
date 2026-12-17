// LeetCode 473 · 火柴拼正方形 / Matchsticks to Square · Medium
// 配套笔记  ../LT_0473_回溯_火柴拼正方形.md
// 四条边相当于四个等和桶，跳过对称空桶。
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,2]] → true
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #441
// https://leetcode.cn/problems/matchsticks-to-square/
// 排序 + 回溯、动态规划 (Bit Mask)、回溯 (枚举所有候选)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 回溯
// 以 dfs(0, x, matchsticks, edges) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 四边等长即总和能被 $4$ 整除，且没有一根超过边长。把火柴分配到四条边， $n≤ 15$，朴素 $4^n$ 需剪枝。 从大到小放：当前棍尝试加入每条尚未超长的边，相同长度的边只试一次。边长或最大棍不合法则直接失败。 大棍先放更容易提前超限；相等边去重避免对称状态。 用 $edges[i]$ 记录正方形每条边当前的长度，对于第 $u$ 根火柴，尝试把它加到 $edges[i]$ 每条边，若加入后 $edges[i]$ 不超过正方形期望长度 $x$，则继续往下递归 $u+1$ 根火柴。若所有火柴都能被加入，说明满足拼成正方形的要求。 这里对 $matchsticks$ 从大到小排序，可以减少搜索次数。
// 时间复杂度 O(4^n)。其中 n 表示 matchsticks 的长度。每根火柴可以被放入正方形的 4 条边，共有 n 根火柴。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
namespace method1 {
class Solution {
public:
    bool makesquare(vector<int>& matchsticks) {
        int s = 0, mx = 0;
        for (int& v : matchsticks) {
            s += v;
            // mx 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            mx = max(mx, v);
        }
        int x = s / 4, mod = s % 4;
        if (mod != 0 || x < mx) return false;
        sort(matchsticks.begin(), matchsticks.end(), greater<int>());
        vector<int> edges(4);
        return dfs(0, x, matchsticks, edges);
    }

    bool dfs(int u, int x, vector<int>& matchsticks, vector<int>& edges) {
        if (u == matchsticks.size()) return true;
        for (int i = 0; i < 4; ++i) {
            if (i > 0 && edges[i - 1] == edges[i]) continue;
            edges[i] += matchsticks[u];
            if (edges[i] <= x && dfs(u + 1, x, matchsticks, edges)) return true;
            edges[i] -= matchsticks[u];
        }
        return false;
    }
};
}

// 解法 2 · 动态规划 (Bit Mask)
// We can represent which matchsticks have been used with a bitmask. For each subset of matchsticks, we track the current "partial side" length (sum modulo target side length). If we can use all matchsticks such that each completed side reaches exactly the target length, we have a valid square. Memoization avoids recomputing results for the same subset.
// 时间: O(n * 2 ^ n) 空间: O(n + 2 ^ n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
namespace method2 {
class Solution {
    vector<int> dp;
    int length, n;

public:
    bool makesquare(vector<int>& matchsticks) {
        int totalLength = accumulate(matchsticks.begin(), matchsticks.end(), 0);
        if (totalLength % 4 != 0) return false;

        length = totalLength / 4;
        if (*max_element(matchsticks.begin(), matchsticks.end()) > length) {
            return false;
        }

        sort(matchsticks.rbegin(), matchsticks.rend());
        n = matchsticks.size();
        dp.resize(1 << n, INT_MIN);

        return dfs((1 << n) - 1, matchsticks) == 0;
    }

private:
    int dfs(int mask, vector<int>& matchsticks) {
        if (mask == 0) return 0;
        if (dp[mask] != INT_MIN) return dp[mask];

        for (int i = 0; i < n; i++) {
            if (mask & (1 << i)) {
                int res = dfs(mask ^ (1 << i), matchsticks);
                if (res >= 0 && res + matchsticks[i] <= length) {
                    dp[mask] = (res + matchsticks[i]) % length;
                    return dp[mask];
                }

                if (mask == (1 << n) - 1) {
                    dp[mask] = -1;
                    return -1;
                }
            }
        }

        dp[mask] = -1;
        return dp[mask];
    }
};
}

// 解法 3 · 回溯 (枚举所有候选)
// 以 dfs(matchsticks, sides, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// To form a square, we need to partition matchsticks into `4` groups with equal sums. Each matchstick must be assigned to exactly one side. We try placing each matchstick on each of the `4` sides recursively. If we successfully place all matchsticks and all `4` sides have equal length, we found a valid square.
// 时间: O(4 ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
namespace method3 {
class Solution {
public:
    bool makesquare(vector<int>& matchsticks) {
        int sum = accumulate(matchsticks.begin(), matchsticks.end(), 0);
        if (sum % 4 != 0) return false;

        vector<int> sides(4, 0);
        return dfs(matchsticks, sides, 0);
    }

private:
    bool dfs(vector<int>& matchsticks, vector<int>& sides, int i) {
        if (i == matchsticks.size()) {
            return sides[0] == sides[1] && sides[1] == sides[2] && sides[2] == sides[3];
        }

        for (int j = 0; j < 4; j++) {
            sides[j] += matchsticks[i];
            if (dfs(matchsticks, sides, i + 1)) return true;
            sides[j] -= matchsticks[i];
        }

        return false;
    }
};
}

using Solution = method1::Solution;
