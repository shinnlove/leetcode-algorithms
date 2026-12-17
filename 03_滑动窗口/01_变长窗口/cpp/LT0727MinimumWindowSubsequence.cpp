// LeetCode 727 · 最小窗口子序列 / Minimum Window Subsequence · Hard
// 配套笔记  ../LT_0727_滑动窗口_最小窗口子序列.md
// 手算样例 1（参数列表 → 参考结果）  ["abcdebdde","bde"] → "bcde"
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1038
// https://leetcode.cn/problems/minimum-window-subsequence/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 在 $s_1$ 中找最短窗口，使其为 $s_2$ 的超序列。 $s_1$ 长至 $2× 10^4$、 $s_2$ 长至 $100$，枚举窗口再双指针匹配偏慢，也难以保证最短。 一旦匹配到 $s_2$ 的末字符，真正决定窗口长度的是「这个匹配从 $s_1$ 的哪一格开始」。把该起点随匹配进度传下去，即可在每个结束位置还原窗口。 $f[i][j]$ 表示 $s_1$ 前 $i$ 个字符匹配 $s_2$ 前 $j$ 个字符时的起点：字符相等则继承 $f[i-1][j-1]$（ $j=1$ 时起点就是 $i$），否则继承 $f[i-1][j]$。扫到 $f[i][n]>0$ 时更新最短区间。 我们定义 $f[i][j]$ 表示字符串 $s1$ 的前 $i$ 个字符包含字符串 $s2$ 的前 $j$ 个字符时的最短子串的起始位置，如果不存在则为 $0$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为字符串 s1 和 s2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    string minWindow(string s1, string s2) {
        int m = s1.size(), n = s2.size();
        int f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (s1[i - 1] == s2[j - 1]) {
                    f[i][j] = j == 1 ? i : f[i - 1][j - 1];
                } else {
                    f[i][j] = f[i - 1][j];
                }
            }
        }
        int p = 0, k = m + 1;
        for (int i = 1; i <= m; ++i) {
            if (s1[i - 1] == s2[n - 1] && f[i][n]) {
                int j = f[i][n] - 1;
                if (i - j < k) {
                    k = i - j;
                    p = j;
                }
            }
        }
        return k > m ? "" : s1.substr(p, k);
    }
};
}

// 解法 2 · 二维状态表、字符编码表实现
// 时间 O(s * t)，空间 O(s)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-window-subsequence.cpp
namespace method2 {
// Time:  O(s * t)
// Space: O(s)

class Solution {
public:
    string minWindow(string S, string T) {
        vector<vector<int>> lookup(S.size() + 1, vector<int>(26, -1));
        vector<int> find_char_next_pos(26, -1);
        for (int i = S.length() - 1; i >= 0; --i) {
            find_char_next_pos[S[i] - 'a'] = i + 1;
            lookup[i] = find_char_next_pos;
        }
        
        int min_i = -1, min_len = numeric_limits<int>::max();
        for (int i = 0; i < S.length(); ++i) {
            if (S[i] != T[0]) {
                continue;
            }
            int start = i;
            for (const auto& c : T) {
                start = lookup[start][c - 'a'];
                if (start == -1) {
                    break;
                }
            }
            if (start != -1) {
               if (start - i < min_len) {
                   min_i = i;
                   min_len = start - i;
               }
            }
        }
        return min_i != -1 ? S.substr(min_i, min_len) : "";
    }
};
}

using Solution = method1::Solution;
