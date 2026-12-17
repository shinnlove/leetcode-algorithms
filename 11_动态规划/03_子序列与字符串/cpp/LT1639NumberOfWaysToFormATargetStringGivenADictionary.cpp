// LeetCode 1639 · 通过给定词典构造目标字符串的方案数 / Number of Ways to Form a Target String Given a Dictionary · Hard
// 配套笔记  ../LT_1639_动态规划_通过给定词典构造目标字符串的方案数.md
// 手算样例 1（参数列表 → 参考结果）  [["acca","bbbb","caca"],"aba"] → 6
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #949
// https://leetcode.cn/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/
// 预处理 + 记忆化搜索、预处理 + 动态规划、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 记忆化搜索
// 各单词等长，同一列的字母可以互换使用，列必须从左到右不降地选取。直接对单词做回溯会重复且超时。 先统计第 $j$ 列字母 $c$ 的出现次数 $cnt[j][c]$，问题化为：匹配 $target[i:]$ 且当前列号为 $j$。 记忆化 $dfs(i,j)$：可跳过第 $j$ 列，或用该列匹配 $target[i]$ 并乘上计数；边界为 $i$ 走完返回 $1$、 $j$ 走完返回 $0$。 我们注意到，字符串数组 $words$ 中的每一个字符串长度都相同，不妨记为 $n$，那么我们可以预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们设计一个函数 $dfs(i, j)$，表示构造 $target[i,..]$ 且当前从 $words$ 中选取的字符位置为 $j$ 的方案数。那么答案就是 $dfs(0, 0)$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
namespace method1 {
class Solution {
public:
    int numWays(vector<string>& words, string target) {
        const int mod = 1e9 + 7;
        int m = target.size(), n = words[0].size();
        vector<vector<int>> cnt(n, vector<int>(26));
        for (auto& w : words) {
            for (int j = 0; j < n; ++j) {
                ++cnt[j][w[j] - 'a'];
            }
        }
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[m][n];
        memset(f, -1, sizeof(f));
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (i >= m) {
                return 1;
            }
            if (j >= n) {
                return 0;
            }
            if (f[i][j] != -1) {
                // 2. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][j];
            }
            int ans = dfs(i, j + 1);
            ans = (ans + 1LL * dfs(i + 1, j + 1) * cnt[j][target[i] - 'a']) % mod;
            return f[i][j] = ans;
        };
        return dfs(0, 0);
    }
};
}

// 解法 2 · 预处理 + 动态规划
// 方法一按后缀填表，每个状态都读取更大的列号。同一选择也可以记成前缀：配完 $target$ 前 $i$ 个字符、只用前 $j$ 列的方案数。 不选第 $j-1$ 列则等于 $f[i][j-1]$，选用则是 $f[i-1][j-1]$ 乘上该列计数。初值 $f[0][·]=1$，按 $i$、 $j$ 从小到大填写即可。 与方法一类似，我们可以先预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们定义 $f[i][j]$ 表示构造 $target$ 的前 $i$ 个字符，且当前是从 $words$ 中每个单词的前 $j$ 个字符中选取字符的方案数。那么答案就是 $f[m][n]$。初始时 $f[0][j] = 1$，其中 $0 ≤ j ≤ n$。 考虑 $f[i][j]$，其中 $i \gt 0$, $j \gt 0$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
namespace method2 {
class Solution {
public:
    int numWays(vector<string>& words, string target) {
        int m = target.size(), n = words[0].size();
        const int mod = 1e9 + 7;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        long long f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        fill(f[0], f[0] + n + 1, 1);
        vector<vector<int>> cnt(n, vector<int>(26));
        for (auto& w : words) {
            for (int j = 0; j < n; ++j) {
                ++cnt[j][w[j] - 'a'];
            }
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                f[i][j] = f[i][j - 1] + f[i - 1][j - 1] * cnt[j - 1][target[i - 1] - 'a'];
                f[i][j] %= mod;
            }
        }
        // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n];
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 推演 dp[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// The naive recursion is slow because we check every word at each step. We can precompute how many times each character appears at each column position. Then instead of iterating through all words, we simply multiply by the count of matching characters.
// 时间: O(m * (n + N)) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
namespace method3 {
class Solution {
private:
    static const int MOD = 1e9 + 7;
    vector<vector<int>> dp;
    vector<vector<int>> cnt;

public:
    int numWays(vector<string>& words, string target) {
        int n = target.size(), m = words[0].size();
        cnt = vector<vector<int>>(m, vector<int>(26, 0));

        for (const string& word : words) {
            for (int i = 0; i < word.size(); i++) {
                cnt[i][word[i] - 'a']++;
            }
        }

        dp = vector<vector<int>>(n + 1, vector<int>(m + 1, -1));
        return dfs(0, 0, target, n, m);
    }

private:
    int dfs(int i, int k, const string& target, int n, int m) {
        if (i == n) return 1;
        if (k == m) return 0;
        if (dp[i][k] != -1) return dp[i][k];

        int c = target[i] - 'a';
        dp[i][k] = dfs(i, k + 1, target, n, m);  // Skip k position
        dp[i][k] = (dp[i][k] + (long long) cnt[k][c] * dfs(i + 1, k + 1, target, n, m)) % MOD;
        // 需要交出的状态是 dp[i][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[i][k];
    }
};
}

using Solution = method1::Solution;
