// LeetCode 1062 · 最长重复子串的长度 / Longest Repeating Substring · Medium
// 配套笔记  ../LT_1062_动态规划_最长重复子串的长度.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd"] → 0
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1301
// https://leetcode.cn/problems/longest-repeating-substring/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1062.Longest%20Repeating%20Substring/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 最长重复子串可用后缀数组或二分哈希， $n≤ 2000$ 时 $O(n^2)$ 的 DP 更直接。以不同位置 $i>j$ 结尾的公共后缀长度，在 $s[i]=s[j]$ 时比以 $i-1,j-1$ 结尾的长度多 $1$。 令 $f[i][j]$ 为该公共后缀长，枚举 $i$ 与 $j<i$，相等则转移并更新全局最大。 答案即最大的 $f[i][j]$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1062.Longest%20Repeating%20Substring/README.md
namespace method1 {
class Solution {
public:
    int longestRepeatingSubstring(string s) {
        int n = s.length();
        vector<vector<int>> f(n, vector<int>(n));
        int ans = 0;
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (s[i] == s[j]) {
                    f[i][j] = 1 + (j > 0 ? f[i - 1][j - 1] : 0);
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, f[i][j]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找、哈希计数
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-repeating-substring.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    int longestRepeatingSubstring(string S) {
        // right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        auto left = 1ul, right = S.length() - 1;
        while (left <= right) {
            const auto mid = left + (right - left) / 2;
            if (!check(S, mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return right;
    }
    
private:
    uint64_t check(const string& S, uint64_t L) {
        static const uint64_t M = 1e9 + 7;
        static const uint64_t D = 26;
        uint64_t p = power(D, L, M);
        uint64_t curr = 0;
        for (uint64_t i = 0; i < L; ++i) {
            curr = ((D * curr) + S[i] - 'a') % M;
        }
        unordered_map<uint64_t, vector<uint64_t>> lookup;
        lookup[curr].emplace_back(L - 1);
        for (uint64_t i = L; i < S.length(); ++i) {
            curr = (D * curr) % M;
            curr = (curr + (S[i] - 'a')) % M;
            curr = (curr + (M - ((S[i - L] - 'a') * p) % M)) % M;
            if (lookup.count(curr)) {
                for (const auto& j : lookup[curr]) {  // check if string is the same when hash is the same
                    if (S.substr(j - L + 1, L) == S.substr(i - L + 1, L)) {
                        return i - L + 1;
                    }
                }
            }
            lookup[curr].emplace_back(i);
        }
        return 0;
    }
    
    uint64_t power(uint64_t D, uint64_t L, uint64_t M) {
        uint64_t result = 1;
        for (uint64_t i = 0; i < L; ++i) {
            result = (result * D) % M;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
