// LeetCode 1092 · 最短公共超序列 / Shortest Common Supersequence  · Hard
// 配套笔记  ../LT_1092_动态规划_最短公共超序列.md
// 动态规划 + 构造：先求两个前缀的LCS长度。倒推时相同字符只取一次，不同字符沿LCS较大方向取对应字符；剩余前缀全部补入，再反转结果。
// 手算样例 1（参数列表 → 参考结果）  ["abac","cab"] → "cabac"
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #641
// https://leetcode.cn/problems/shortest-common-supersequence/
// 动态规划 + 构造、动态规划 (自顶向下)、动态规划 (自顶向下) + Tracing
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1092.Shortest%20Common%20Supersequence/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 构造
// 先求两个前缀的LCS长度。倒推时相同字符只取一次，不同字符沿LCS较大方向取对应字符；剩余前缀全部补入，再反转结果。 我们先用动态规划求出两个字符串的最长公共子序列，然后根据最长公共子序列构造出最短公共超序列。 定义 $f[i][j]$ 表示字符串 $str1$ 的前 $i$ 个字符和字符串 $str2$ 的前 $j$ 个字符的最长公共子序列的长度。状态转移方程如下： $$ f[i][j] = \begin{cases} 0 & i = 0 \text{ or } j = 0 \\ f[i - 1][j - 1] + 1 & str1[i - 1] = str2[j - 1] \\ max(f[i - 1][j], f[i][j - 1]) & str1[i - 1] \neq str2[j - 1] \end{cases} $$ 接下来我们基于 $f[i][j]$ 构造出最短公共超序列。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 str1 和 str2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1092.Shortest%20Common%20Supersequence/README.md
namespace method1 {
class Solution {
public:
    string shortestCommonSupersequence(string str1, string str2) {
        int m = str1.size(), n = str2.size();
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (str1[i - 1] == str2[j - 1])
                    f[i][j] = f[i - 1][j - 1] + 1;
                else
                    // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i - 1][j], f[i][j - 1]);
            }
        }
        int i = m, j = n;
        string ans;
        while (i || j) {
            if (i == 0)
                // 2. 本轮对 ans 的贡献是 str2[--j]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += str2[--j];
            else if (j == 0)
                // 3. 本轮对 ans 的贡献是 str1[--i]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += str1[--i];
            else {
                if (f[i][j] == f[i - 1][j])
                    ans += str1[--i];
                else if (f[i][j] == f[i][j - 1])
                    ans += str2[--j];
                else
                    ans += str1[--i], --j;
            }
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// 推演 cache[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// A supersequence must contain both strings as subsequences. The shortest one minimizes redundancy by sharing as many characters as possible between the two strings. This is directly related to the Longest Common Subsequence (LCS) problem. Using recursion with memoization, at each position we have a choice: if the characters match, we include it once and move both pointers. If they differ, we try including either character an…
// 时间: O(n * m * min(n, m)) 空间: O(n * m * min(n, m))
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
namespace method2 {
class Solution {
public:
    string shortestCommonSupersequence(const string &str1, const string &str2) {
        n = str1.size();
        m = str2.size();
        cache.resize(n + 1, vector<string>(m + 1, ""));
        cacheUsed.resize(n + 1, vector<bool>(m + 1, false));

        string res = dfs(0, 0, str1, str2);
        reverse(res.begin(), res.end());
        return res;
    }

private:
    int n, m;
    vector<vector<string>> cache;
    vector<vector<bool>> cacheUsed;

    string dfs(int i, int j, const string &str1, const string &str2) {
        if (cacheUsed[i][j]) {
            // 需要交出的状态是 cache[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return cache[i][j];
        }
        cacheUsed[i][j] = true;

        if (i == n) {
            string tail = str2.substr(j);
            reverse(tail.begin(), tail.end());
            cache[i][j] = tail;
            return tail;
        }
        if (j == m) {
            string tail = str1.substr(i);
            reverse(tail.begin(), tail.end());
            cache[i][j] = tail;
            return tail;
        }

        if (str1[i] == str2[j]) {
            string temp = dfs(i + 1, j + 1, str1, str2);
            temp.push_back(str1[i]);
            cache[i][j] = temp;
        } else {
            string s1 = dfs(i + 1, j, str1, str2);
            string s2 = dfs(i, j + 1, str1, str2);
            if (s1.size() < s2.size()) {
                s1.push_back(str1[i]);
                cache[i][j] = s1;
            } else {
                s2.push_back(str2[j]);
                cache[i][j] = s2;
            }
        }
        return cache[i][j];
    }
};
}

// 解法 3 · 动态规划 (自顶向下) + Tracing
// Building the actual string during recursion can be expensive due to string concatenation overhead. A more efficient approach is to first compute only the lengths using DP, then reconstruct the string by tracing back through the DP table. The DP table stores the length of the shortest supersequence from each state `(i, j)`. After filling the table, we trace from `(0, 0)` to the end, at each step deciding which character to i…
// 时间: O(n * m) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
namespace method3 {
class Solution {
private:
    vector<vector<int>> dp;
    int n, m;

    int dfs(int i, int j, const string& str1, const string& str2) {
        if (dp[i][j] != -1) return dp[i][j];
        if (i == n) return dp[i][j] = m - j;
        if (j == m) return dp[i][j] = n - i;

        if (str1[i] == str2[j]) {
            dp[i][j] = 1 + dfs(i + 1, j + 1, str1, str2);
        } else {
            // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[i][j] = 1 + min(dfs(i + 1, j, str1, str2), dfs(i, j + 1, str1, str2));
        }
        // 2. 需要交出的状态是 dp[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[i][j];
    }

    string buildSCS(const string& str1, const string& str2) {
        string res;
        int i = 0, j = 0;

        while (i < n || j < m) {
            if (i == n) {
                // 3. 本轮对 res 的贡献是 str2.substr(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                res += str2.substr(j);
                break;
            }
            if (j == m) {
                res += str1.substr(i);
                break;
            }
            if (str1[i] == str2[j]) {
                res += str1[i];
                i++;
                j++;
            } else if (dp[i + 1][j] < dp[i][j + 1]) {
                res += str1[i];
                i++;
            } else {
                res += str2[j];
                j++;
            }
        }

        return res;
    }

public:
    string shortestCommonSupersequence(string str1, string str2) {
        n = str1.size();
        m = str2.size();
        dp = vector<vector<int>>(n + 1, vector<int>(m + 1, -1));

        dfs(0, 0, str1, str2);
        return buildSCS(str1, str2);
    }
};
}

using Solution = method1::Solution;
