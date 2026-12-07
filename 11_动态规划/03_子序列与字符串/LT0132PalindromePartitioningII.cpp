// LeetCode 132 · 分割回文串 II / Palindrome Partitioning II · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #532
// https://leetcode.cn/problems/palindrome-partitioning-ii/
// 动态规划、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0132.Palindrome%20Partitioning%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 只要最少切几刀，不必列出方案。 $n≤ 2000$，回溯所有分割不可行。与上一题一样先预处理回文区间。 $f[i]$ 表示前缀 $s[0..i]$ 的最少刀数：枚举最后一个回文段 $s[j..i]$，由 $f[j-1]+1$ 转移；整段已是回文则 $0$ 刀。 我们先预处理得到字符串 $s$ 的每一个子串 $s[i..j]$ 是否为回文串，记录在二维数组 $g[i][j]$ 中，其中 $g[i][j]$ 表示子串 $s[i..j]$ 是否为回文串。 接下来，我们定义 $f[i]$ 表示字符串 $s[0..i-1]$ 的最少分割次数，初始时 $f[i]=i$。 接下来，我们考虑 $f[i]$ 如何进行状态转移。我们可以枚举上一个分割点 $j$，如果子串 $s[j..i]$ 是一个回文串，那么 $f[i]$ 就可以从 $f[j]$ 转移而来。如果 $j=0$，那么说明 $s[0..i]$ 本身就是一个回文串，此时不需要进行分割，即 $f[i]=0$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0132.Palindrome%20Partitioning%20II/README.md
namespace method1 {
class Solution {
public:
    int minCut(string s) {
        int n = s.size();
        bool g[n][n];
        memset(g, true, sizeof(g));
        for (int i = n - 1; ~i; --i) {
            for (int j = i + 1; j < n; ++j) {
                g[i][j] = s[i] == s[j] && g[i + 1][j - 1];
            }
        }
        int f[n];
        iota(f, f + n, 0);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j <= i; ++j) {
                if (g[j][i]) {
                    f[i] = min(f[i], j ? 1 + f[j - 1] : 0);
                }
            }
        }
        return f[n - 1];
    }
};
}

// 解法 2 · 递归
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间: O(n * 2 ^ n) 空间: O(n) for the recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
namespace method2 {
class Solution {
public:
    int minCut(string s) {
        return dfs(s, 0) - 1;
    }

private:
    int dfs(const string& s, int i) {
        int n = s.size();
        if (i == n) {
            return 0;
        }

        int res = n;
        for (int j = i; j < n; j++) {
            if (isPalindrome(s, i, j)) {
                res = min(res, 1 + dfs(s, j + 1));
            }
        }
        return res;
    }

    bool isPalindrome(const string& s, int l, int r) {
        while (l < r) {
            if (s[l] != s[r]) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
namespace method3 {
class Solution {
public:
    int minCut(string s) {
        int n = s.size();
        isPal.assign(n, vector<int>(n, -1));
        dp.assign(n, -1);
        return dfs(s, 0) - 1;
    }

private:
    vector<vector<int>> isPal;
    vector<int> dp;

    int dfs(const string& s, int i) {
        int n = s.size();
        if (i == n) {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }

        int res = n;
        for (int j = i; j < n; j++) {
            if (isPalindrome(s, i, j)) {
                res = min(res, 1 + dfs(s, j + 1));
            }
        }
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[i] = res;
        return res;
    }

    bool isPalindrome(const string& s, int l, int r) {
        if (l >= r) {
            return true;
        }
        if (isPal[l][r] != -1) {
            return isPal[l][r];
        }
        isPal[l][r] = s[l] == s[r] && isPalindrome(s, l + 1, r - 1);
        return isPal[l][r];
    }
};
}

using Solution = method1::Solution;
