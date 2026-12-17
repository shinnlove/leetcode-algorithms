// LeetCode 686 · 重复叠加字符串匹配 / Repeated String Match · Medium
// 配套笔记  ../LT_0686_字符串专项_重复叠加字符串匹配.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd","cdabcdab"] → 3
// 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
// 17_字符串专项 / 04_模式匹配 · 全局 #528
// https://leetcode.cn/problems/repeated-string-match/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0686.Repeated%20String%20Match/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 扩展周期串并查找目标
// $a$ 重复若干次后要包含 $b$。次数下界是 $⌈ |b|/|a|⌉$，再多两三次即可覆盖跨边界的匹配； $|a|,|b|$ 不大，直接拼接判断即可。 从该下界起至多再追加 $3$ 个 $a$，若 `b in t` 则返回次数，否则无法构成。
// m、n 为两串长度。扩展到 O(m+n) 个字符，若使用普通子串匹配，保守上界 O((m+n)n)，辅助 O(m+n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0686.Repeated%20String%20Match/README.md
namespace method1 {
class Solution {
public:
    int repeatedStringMatch(string a, string b) {
        int m = a.size(), n = b.size();
        int ans = (n + m - 1) / m;
        string t = "";
        for (int i = 0; i < ans; ++i) t += a;
        for (int i = 0; i < 3; ++i) {
            if (t.find(b) != -1) return ans;
            ++ans;
            t += a;
        }
        return -1;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n + m)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/repeated-string-match.cpp
namespace method2 {
// Time:  O(n + m)
// Space: O(1)

// Rabin-Karp Algorithm (rolling hash)
class Solution {
public:
    int repeatedStringMatch(string A, string B) {
        static const uint64_t M = 1000000007;
        static const uint64_t p = 113; 
        static const uint64_t p_inv = pow(p, M - 2, M);

        const auto q = (B.length() + A.length() - 1) / A.length();
    
        uint64_t b_hash = 0, power = 1;
        for (int i = 0; i < B.length(); ++i) {
            b_hash += power * B[i];
            b_hash %= M;
            power = (power * p) % M;
        }

        uint64_t a_hash = 0; power = 1;
        for (int i = 0; i < B.length(); ++i) {
            a_hash += power * A[i % A.length()];
            a_hash %= M;
            power = (power * p) % M;
        }
        if (a_hash == b_hash && check(0, A, B)) {
            return q;
        }
        
        power = (power * p_inv) % M;
        for (int i = B.length(); i < (q + 1) * A.length(); ++i) {
            a_hash -= A[(i - B.length()) % A.length()];
            a_hash *= p_inv;
            a_hash += power * A[i % A.length()];
            a_hash %= M;
            if (a_hash == b_hash && check(i - B.length() + 1, A, B)) {
                return i < q * A.length() ? q : q + 1;
            }
        }
        return -1;
    }

private:
    bool check(int index, const string& A, const string& B) {
        for (int i = 0; i < B.length(); ++i) {
            if (A[(i + index) % A.length()] != B[i]) {
                return false;
            }
        }
        return true;
    }

    uint64_t pow(uint64_t a,uint64_t b, uint64_t m) {
        a %= m;
        uint64_t result = 1;
        while (b) {
            if (b & 1) {
                result = (result * a) % m;
            }
            a = (a * a) % m;
            b >>= 1;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
