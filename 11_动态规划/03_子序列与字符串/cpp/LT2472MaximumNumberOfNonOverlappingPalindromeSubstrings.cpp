// LeetCode 2472 · 不重叠回文子字符串的最大数目 / Maximum Number of Non-overlapping Palindrome Substrings · Hard
// 配套笔记  ../LT_2472_动态规划_不重叠回文子字符串的最大数目.md
// 手算样例 1（参数列表 → 参考结果）  ["abaccdbbd",3] → 2
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1320
// https://leetcode.cn/problems/maximum-number-of-non-overlapping-palindrome-substrings/
// 预处理 + 动态规划、递归、动态规划 (自顶向下) - I
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 动态规划
// 要选出尽量多条长度至少为 $k$ 且互不重叠的回文子串。 $n ≤ 2000$，按切分方案搜索状态过多。子串是否回文可以先用区间 DP 在 $O(n^2)$ 内全部算好，记在 $g[i][j]$。剩下只是在这些合法区间里做不重叠选取：从位置 $i$ 出发，要么丢掉 $s[i]$，要么选一条以 $i$ 开头、长度至少为 $k$ 的回文再跳到它的右端点之后。从右往左填 $f[i]$，每个位置的决策只依赖更大的下标。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
namespace method1 {
class Solution {
public:
    int maxPalindromes(string s, int k) {
        int n = s.size();
        bool g[n][n];
        memset(g, true, sizeof(g));
        for (int i = n - 1; ~i; --i) {
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                g[i][j] = s[i] == s[j] && g[i + 1][j - 1];
            }
        }
        // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1];
        memset(f, 0, sizeof(f));
        for (int i = n - 1; ~i; --i) {
            f[i] = f[i + 1];
            for (int j = i + k - 1; j < n; ++j) {
                if (g[i][j]) {
                    // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], 1 + f[j + 1]);
                }
            }
        }
        return f[0];
    }
};
}

// 解法 2 · 递归
// 以 dfs(s, k, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间: O(n * 2 ^ n) 空间: O(n) for the recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
namespace method2 {
class Solution {
public:
    int maxPalindromes(string s, int k) {
        return dfs(s, k, 0);
    }

private:
    int dfs(const string& s, int k, int i) {
        int n = s.size();
        if (i == n) {
            return 0;
        }

        int res = dfs(s, k, i + 1);
        for (int j = i + k - 1; j < n; j++) {
            if (isPalindrome(s, i, j)) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, 1 + dfs(s, k, j + 1));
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

// 解法 3 · 动态规划 (自顶向下) - I
// 时间: O(n ^ 3) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
namespace method3 {
class Solution {
public:
    int maxPalindromes(string s, int k) {
        dp.assign(s.size(), -1);
        return dfs(s, k, 0);
    }

private:
    vector<int> dp;

    int dfs(const string& s, int k, int i) {
        int n = s.size();
        if (i == n) {
            return 0;
        }
        if (dp[i] != -1) {
            // 1. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[i];
        }

        int res = dfs(s, k, i + 1);
        for (int j = i + k - 1; j < n; j++) {
            if (isPalindrome(s, i, j)) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, 1 + dfs(s, k, j + 1));
            }
        }
        dp[i] = res;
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

using Solution = method1::Solution;
