// LeetCode 131 · 分割回文串 / Palindrome Partitioning · Medium
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #148
// https://leetcode.cn/problems/palindrome-partitioning/
// 预处理 + DFS(回溯)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0131.Palindrome%20Partitioning/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + DFS(回溯)
// 要列出把 $s$ 切成回文子串的全部方案。 $n≤ 16$，分割方案至多 $2^{n-1}$ 种，回溯可以接受。每次切一刀再判断回文会重复扫描同一区间。 先用 DP 预处理 $f[i][j]$ 表示 $s[i..j]$ 是否回文，再从左到右枚举下一个切点：只有 $f[i][j]$ 为真才进入下一层。 我们可以使用动态规划，预处理出字符串中的任意子串是否为回文串，即 $f[i][j]$ 表示子串 $s[i..j]$ 是否为回文串。 接下来，我们设计一个函数 $dfs(i)$，表示从字符串的第 $i$ 个字符开始，分割成若干回文串，当前分割方案为 $t$。 如果 $i=|s|$，说明已经分割完成，我们将 $t$ 放入答案数组中，然后返回。
// 时间复杂度 O(n 2^n)，空间复杂度 O(n^2)。其中 n 是字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0131.Palindrome%20Partitioning/README.md
namespace method1 {
class Solution {
public:
    vector<vector<string>> partition(string s) {
        int n = s.size();
        bool f[n][n];
        memset(f, true, sizeof(f));
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                f[i][j] = s[i] == s[j] && f[i + 1][j - 1];
            }
        }
        vector<vector<string>> ans;
        vector<string> t;
        auto dfs = [&](this auto&& dfs, int i) -> void {
            if (i == n) {
                ans.emplace_back(t);
                return;
            }
            for (int j = i; j < n; ++j) {
                if (f[i][j]) {
                    t.emplace_back(s.substr(i, j - i + 1));
                    dfs(j + 1);
                    t.pop_back();
                }
            }
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 2 · 回溯 (动态规划)
// In plain backtracking, we repeatedly check whether substrings are palindromes, which costs extra time. To optimize this, we precompute all palindrome substrings once using Dynamic Programming (DP). Idea: - First, build a DP table `dp[i][j]` that tells whether `s[i..j]` is a palindrome. - Then use backtracking just like before, but instead of checking palindromes on the fly, we directly look up `dp[i][j]`. This makes backtra…
// 时间: O(n * 2 ^ n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning.md
namespace method2 {
class Solution {
    vector<vector<bool>> dp;
public:
    vector<vector<string>> partition(string s) {
        int n = s.length();
        dp.resize(n, vector<bool>(n));
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i][i + l - 1] = (s[i] == s[i + l - 1] &&
                                    (i + 1 > (i + l - 2) ||
                                    dp[i + 1][i + l - 2]));
            }
        }

        vector<vector<string>> res;
        vector<string> part;
        dfs(0, s, part, res);
        return res;
    }

private:
    void dfs(int i, const string& s, vector<string>& part, vector<vector<string>>& res) {
        if (i >= s.length()) {
            res.push_back(part);
            return;
        }
        for (int j = i; j < s.length(); j++) {
            if (dp[i][j]) {
                part.push_back(s.substr(i, j - i + 1));
                dfs(j + 1, s, part, res);
                part.pop_back();
            }
        }
    }
};
}

// 解法 3 · 递归
// This approach combines Dynamic Programming and pure recursion (return-based). - We first precompute all palindromic substrings using DP. - Then we use recursion where each recursive call: - returns all valid palindrome partitions starting from a given index. - Instead of maintaining a global result or path, each recursive call builds and returns its own list of partitions, which makes the logic clean and declarative. Think …
// 时间: O(n * 2 ^ n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning.md
namespace method3 {
class Solution {
public:
    vector<vector<string>> partition(string s) {
        int n = s.size();
        vector<vector<bool>> dp(n, vector<bool>(n, false));
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i][i + l - 1] = (s[i] == s[i + l - 1] &&
                                    (i + 1 > (i + l - 2) ||
                                    dp[i + 1][i + l - 2]));
            }
        }

        return dfs(s, dp, 0);
    }

    vector<vector<string>> dfs(string& s, vector<vector<bool>>& dp, int i) {
        if (i >= s.size()) {
            return {{}};
        }

        vector<vector<string>> ret;
        for (int j = i; j < s.size(); j++) {
            if (dp[i][j]) {
                auto nxt = dfs(s, dp, j + 1);
                for (auto& part : nxt) {
                    vector<string> cur;
                    cur.push_back(s.substr(i, j - i + 1));
                    cur.insert(cur.end(), part.begin(), part.end());
                    ret.push_back(cur);
                }
            }
        }
        return ret;
    }
};
}

using Solution = method1::Solution;
