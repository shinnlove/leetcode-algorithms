// LeetCode 1147 · 段式回文 / Longest Chunked Palindrome Decomposition · Hard
// 配套笔记  ../LT_1147_双指针_段式回文.md
// 手算样例 1（参数列表 → 参考结果）  ["ghiabcdefhelloadamhelloabcdefghi"] → 7
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1980
// https://leetcode.cn/problems/longest-chunked-palindrome-decomposition/
// 贪心 + 双指针、字符串哈希
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 双指针
// 段式回文要求左右段文字相等。为使段数最多，应尽量切出最短的一对相等前后缀：更长的一对总可以再拆。双指针从两端增长长度 $k$，一旦 `text[i:i+k]` 与右端对应串相等就切下并各进 $2$，中间剩一段则再加 $1$。
// 时间复杂度 O(n^2)，空间复杂度 O(n) 或 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
namespace method1 {
class Solution {
public:
    int longestDecomposition(string text) {
        int ans = 0;
        auto check = [&](int i, int j, int k) -> bool {
            while (k--) {
                if (text[i++] != text[j++]) {
                    return false;
                }
            }
            return true;
        };
        for (int i = 0, j = text.size() - 1; i <= j;) {
            bool ok = false;
            for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                if (check(i, j - k + 1, k)) {
                    // 1. 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 2;
                    i += k;
                    j -= k;
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                // 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1;
                break;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 字符串哈希
// 方法一每次用切片比较，最坏 $O(n^2)$。预计算前缀哈希后，等长子串的相等性可 $O(1)$ 判定，贪心切分策略不变，比较不再扫字符。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1147.Longest%20Chunked%20Palindrome%20Decomposition/README.md
namespace method2 {
class Solution {
public:
    int longestDecomposition(string text) {
        using ull = unsigned long long;
        int n = text.size();
        int base = 131;
        ull p[n + 10];
        ull h[n + 10];
        p[0] = 1;
        h[0] = 0;
        for (int i = 0; i < n; ++i) {
            int t = text[i] - 'a' + 1;
            p[i + 1] = p[i] * base;
            h[i + 1] = h[i] * base + t;
        }

        int ans = 0;
        auto get = [&](int l, int r) {
            return h[r] - h[l - 1] * p[r - l + 1];
        };
        for (int i = 0, j = n - 1; i <= j;) {
            bool ok = false;
            for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                if (get(i + 1, i + k) == get(j - k + 2, j + 1)) {
                    // 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 2;
                    i += k;
                    j -= k;
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                ++ans;
                break;
            }
        }
        return ans;
    }
};
}

// 解法 3 · Rabin-Karp Algorithm
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-chunked-palindrome-decomposition.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

// Rabin-Karp Algorithm
class Solution {
public:
    int longestDecomposition(string text) {  
        static const uint64_t MOD = 1e9 + 7;
        static const uint64_t D = 26;
        int result = 0;
        int left = 0, right = 0, l = 0;
        uint64_t pow_D = 1;
        for (int i = 0; i < text.length(); ++i) {
            left = (D * left + (text[i] - 'a')) % MOD;
            right = (pow_D * (text[text.length() - 1 - i] - 'a') + right) % MOD;
            ++l;
            pow_D = (pow_D * D) % MOD;
            if (left == right &&
                compare(text, l, i - l + 1, text.length() - 1 - i)) {
                ++result;
                left = 0, right = 0, l = 0, pow_D = 1;
            }
        }
        return result;
    }

private:
    bool compare(const string& text, size_t l, int s1, int s2) {
        for (int i = 0; i < l; ++i) {
            if (text[s1 + i] != text[s2 + i]) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
