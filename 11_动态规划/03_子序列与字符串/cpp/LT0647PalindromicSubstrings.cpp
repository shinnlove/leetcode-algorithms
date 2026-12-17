// LeetCode 647 · 回文子串 / Palindromic Substrings · Medium
// 配套笔记  ../LT_0647_动态规划_回文子串.md
// 统计连续回文数量，每个中心分别扩展。
// 手算样例 1（参数列表 → 参考结果）  ["abc"] → 3
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #361
// https://leetcode.cn/problems/palindromic-substrings/
// 从中心向两侧扩展回文串、Manacher 算法、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindromic-substrings.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 从中心向两侧扩展回文串
// 统计回文子串个数。DP 填 $n^2$ 个区间位也能做，但只需计数、不必存表。 枚举 $2n-1$ 个中心（奇偶长度），向两侧扩展直到失配，每成功一步计一个回文。 我们可以枚举回文串的中心位置，然后向两侧扩展，统计回文串的数量。对于长度为 $n$ 的字符串，回文串的中心位置共有 $2n-1$ 个（包括奇数长度和偶数长度的回文串）。对于每个中心位置，我们向两侧扩展，直到不满足回文串的条件为止，统计回文串的数量。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
namespace method1 {
class Solution {
public:
    int countSubstrings(string s) {
        int ans = 0;
        int n = s.size();
        for (int k = 0; k < n * 2 - 1; ++k) {
            int i = k / 2, j = (k + 1) / 2;
            while (~i && j < n && s[i] == s[j]) {
                ++ans;
                --i;
                ++j;
            }
        }
        return ans;
    }
};
}

// 解法 2 · Manacher 算法
// 中心扩展最坏仍是 $O(n^2)$。Manacher 在插入分隔符后线性求出每个中心的臂长 $p[i]$，该中心贡献 $⌊ p[i]/2⌋$ 个回文。 在 Manacher 算法的计算过程中，用 $p[i]-1$ 表示以第 $i$ 位为中心的最大回文长度，以第 $i$ 位为中心的回文串数量为 $≤ft ⌈ \frac{p[i]-1}{2} \right ⌉$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
namespace method2 {
class Solution {
public:
    int countSubstrings(string s) {
        string t = "^#";
        for (char c : s) {
            t += c;
            t += '#';
        }
        t += "$";

        int n = t.size();
        vector<int> p(n, 0);
        int pos = 0, maxRight = 0;
        int ans = 0;

        for (int i = 1; i < n - 1; ++i) {
            // 边界自测  令 maxRight 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (maxRight > i) {
                p[i] = min(maxRight - i, p[2 * pos - i]);
            } else {
                p[i] = 1;
            }

            while (t[i - p[i]] == t[i + p[i]]) {
                ++p[i];
            }

            if (i + p[i] > maxRight) {
                maxRight = i + p[i];
                pos = i;
            }

            ans += p[i] / 2;
        }

        return ans;
    }
};
}

// 解法 3 · 动态规划
// 推演 dp[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// A substring `s[i..j]` is palindromic if: - The end characters match: `s[i] == s[j]` - The inside substring `s[i+1..j-1]` is also a palindrome (or the length is ≤ 2, which is always a palindrome if ends match) So instead of re-checking characters every time, we reuse previous results: - Store whether a substring is palindromic in a DP table - Build solutions for longer substrings using shorter ones
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindromic-substrings.md
namespace method3 {
class Solution {
public:
    int countSubstrings(string s) {
        int res = 0, n = s.length();
        vector<vector<bool>> dp(n, vector<bool>(n, false));

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s[i] == s[j] &&
                    (j - i <= 2 || dp[i + 1][j - 1])) {

                    dp[i][j] = true;
                    res++;
                }
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
