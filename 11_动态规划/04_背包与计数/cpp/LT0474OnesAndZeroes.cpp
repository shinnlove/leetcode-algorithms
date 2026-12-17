// LeetCode 474 · 一和零 / Ones and Zeroes · Medium
// 配套笔记  ../LT_0474_动态规划_一和零.md
// 手算样例 1（参数列表 → 参考结果）  [["10","0001","111001","1","0"],5,3] → 4
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #584
// https://leetcode.cn/problems/ones-and-zeroes/
// 动态规划、动态规划（空间优化）、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 在 $0$、 $1$ 个数受限下选最多字符串，是二维费用的 $0$-$1$ 背包。子集枚举不可行。 $f[i][j][k]$：前 $i$ 个串、至多 $j$ 个 $0$、 $k$ 个 $1$ 的最大个数。不选抄上一行，选则加上 $1$（费用够时）。 先统计当前串的 $0/1$ 个数再填表，保证转移用的是这一件物品的费用。 我们定义 $f[i][j][k]$ 表示在前 $i$ 个字符串中，使用 $j$ 个 0 和 $k$ 个 1 的情况下最多可以得到的字符串数量。初始时 $f[i][j][k]=0$，答案为 $f[sz][m][n]$，其中 $sz$ 是数组 $strs$ 的长度。
// 时间复杂度 O(sz mn)，空间复杂度 O(sz mn)。其中 sz 是数组 strs 的长度；而 m 和 n 分别是字符串中 0 和 1 的数量上限。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
namespace method1 {
class Solution {
public:
    int findMaxForm(vector<string>& strs, int m, int n) {
        int sz = strs.size();
        vector<vector<vector<int>>> f(sz + 1, vector<vector<int>>(m + 1, vector<int>(n + 1)));
        for (int i = 1; i <= sz; ++i) {
            auto [a, b] = count(strs[i - 1]);
            for (int j = 0; j <= m; ++j) {
                for (int k = 0; k <= n; ++k) {
                    f[i][j][k] = f[i - 1][j][k];
                    if (j >= a && k >= b) {
                        // 1. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][k] = max(f[i][j][k], f[i - 1][j - a][k - b] + 1);
                    }
                }
            }
        }
        // 2. 需要交出的状态是 f[sz][m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[sz][m][n];
    }

    pair<int, int> count(string& s) {
        int a = count_if(s.begin(), s.end(), [](char c) { return c == '0'; });
        return {a, s.size() - a};
    }
};
}

// 解法 2 · 动态规划（空间优化）
// $f[i]$ 只依赖 $f[i-1]$，将 $j,k$ 倒序更新并丢掉第一维，空间降为 $O(mn)$，避免同一字符串被用两次。
// 我们注意到 f[i][j][k] 的计算只和 f[i-1][j][k] 以及 f[i-1][j-a][k-b] 有关，因此我们可以去掉第一维，将空间复杂度优化到 O(mn)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
namespace method2 {
class Solution {
public:
    int findMaxForm(vector<string>& strs, int m, int n) {
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        for (auto& s : strs) {
            auto [a, b] = count(s);
            for (int i = m; i >= a; --i) {
                for (int j = n; j >= b; --j) {
                    // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[i - a][j - b] + 1);
                }
            }
        }
        // 3. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n];
    }

    pair<int, int> count(string& s) {
        int a = count_if(s.begin(), s.end(), [](char c) { return c == '0'; });
        return {a, s.size() - a};
    }
};
}

// 解法 3 · 递归
// 以 dfs(0, m, n, arr) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// This problem is a variant of the 0/1 knapsack problem with two constraints instead of one. For each binary string, we must decide whether to include it in our subset or not. We can try all possible combinations by exploring two branches at each string: include it (if we have enough zeros and ones remaining) or skip it. The goal is to maximize the count of strings we can include while staying within the budget of `m` zeros a…
// 时间: O(2 ^ N) 空间: O(N) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
namespace method3 {
class Solution {
public:
    int findMaxForm(vector<string>& strs, int m, int n) {
        vector<vector<int>> arr(strs.size(), vector<int>(2));
        for (int i = 0; i < strs.size(); i++) {
            for (char c : strs[i]) {
                arr[i][c - '0']++;
            }
        }
        return dfs(0, m, n, arr);
    }

private:
    int dfs(int i, int m, int n, vector<vector<int>>& arr) {
        if (i == arr.size()) {
            return 0;
        }

        int res = dfs(i + 1, m, n, arr);
        if (m >= arr[i][0] && n >= arr[i][1]) {
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, 1 + dfs(i + 1, m - arr[i][0], n - arr[i][1], arr));
        }
        return res;
    }
};
}

using Solution = method1::Solution;
