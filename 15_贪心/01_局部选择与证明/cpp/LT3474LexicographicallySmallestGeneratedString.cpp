// LeetCode 3474 · 字典序最小的生成字符串 / Lexicographically Smallest Generated String · Hard
// 配套笔记  ../LT_3474_贪心_字典序最小的生成字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["TFTF","ab"] → "ababa"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1666
// https://leetcode.cn/problems/lexicographically-smallest-generated-string/
// 贪心、暴力修改
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3474.Lexicographically%20Smallest%20Generated%20String/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/439/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// $s[i]=T$ 强制 $ans[i..i+m)$ 等于 $t$； $F$ 则禁止相等。答案长 $n+m-1$，希望字典序最小，故先全部填 $a$。 T 约束可能互相冲突，必须先落盘并标记 $fixed$。F 约束若此时仍等于 $t$，只能改一个未固定位置。 从右往左把未固定格改成 $b$，尽量不动更靠左的 $a$。找不到可改位置则无解。
// 时间复杂度 O(nm)，空间复杂度 O(n + m)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3474.Lexicographically%20Smallest%20Generated%20String/README.md
namespace method1 {
class Solution {
public:
    string generateString(string s, string t) {
        int n = s.size(), m = t.size();
        string ans(n + m - 1, 'a');
        vector<bool> fixed(n + m - 1, false);

        for (int i = 0; i < n; i++) {
            if (s[i] != 'T') continue;
            for (int j = 0; j < m; j++) {
                int k = i + j;
                if (fixed[k] && ans[k] != t[j]) return "";
                ans[k] = t[j];
                fixed[k] = true;
            }
        }

        for (int i = 0; i < n; i++) {
            if (s[i] != 'F') continue;

            bool same = true;
            for (int j = 0; j < m; j++) {
                if (ans[i + j] != t[j]) {
                    same = false;
                    break;
                }
            }
            if (!same) continue;

            bool ok = false;
            for (int j = i + m - 1; j >= i; j--) {
                if (!fixed[j]) {
                    ans[j] = 'b';
                    ok = true;
                    break;
                }
            }
            if (!ok) return "";
        }

        return ans;
    }
};
}

// 解法 2 · 暴力修改
// 首先说做法。下文把 $str_1$ 简记为 $s$，把 $str_2$ 简记为 $t$。 先模拟：处理 $s$ 中的 $T$，把字符串 $t$ 填入答案的对应位置，如果发现矛盾，就返回空串。没填的位置（待定位置）初始化为 $a$。 再贪心：从左到右检查 $F$ 对应的答案子串，如果发现子串和 $t$ 相同，那么把子串的最后一个待定位置改成 $b$。 本题的贪心策略是简单的，难点在正确性上。 按照上述贪心策略，是否存在一种情况，当我们把待定位置改成 $b$ 后，前面的某个 $F$ 对应子串反而变成和 $t$ 相同了？ 如下图，这只会发生在 $t = A + a + B + b + C$ 的情况。下图的 $?$ 原来是 $a$，为了让从 $i$ 开始的子串不等于 $t$，我们把 $a$ 改成 $b$，但这可能会导致之前的某个子串变成 $t$。
// 时间复杂度：O(nm)，其中 n 是 s 的长度，m 是 t 的长度。 空间复杂度：O(n+m)。如果不考虑切片和返回值的话是 O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/439/d/README.md
namespace method2 {
class Solution {
public:
    string generateString(string s, string t) {
        int n = s.size(), m = t.size();
        string ans(n + m - 1, '?'); // ? 表示待定位置

        // 处理 T
        for (int i = 0; i < n; i++) {
            if (s[i] != 'T') {
                continue;
            }
            // 子串必须等于 t
            for (int j = 0; j < m; j++) {
                char v = ans[i + j];
                if (v != '?' && v != t[j]) {
                    return "";
                }
                ans[i + j] = t[j];
            }
        }

        string old_ans = ans;
        for (char& c : ans) {
            if (c == '?') {
                c = 'a'; // 待定位置的初始值为 a
            }
        }

        // 处理 F
        for (int i = 0; i < n; i++) {
            if (s[i] != 'F') {
                continue;
            }
            // 子串必须不等于 t
            if (string(ans.begin() + i, ans.begin() + i + m) != t) {
                continue;
            }
            // 找最后一个待定位置
            bool ok = false;
            for (int j = i + m - 1; j >= i; j--) {
                if (old_ans[j] == '?') { // 之前填 a，现在改成 b
                    ans[j] = 'b';
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                return "";
            }
        }

        return ans;
    }
};
}

// 解法 3 · kmp, 双指针, 滑动窗口, deque, 贪心
// 时间 O(n + m)，空间 O(n + m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-generated-string.cpp
namespace method3 {
// Time:  O(n + m)
// Space: O(n + m)

// kmp, two pointers, sliding window, deque, greedy
class Solution {
public:
    string generateString(string str1, string str2) {
        const auto& getPrefix = [](const string& pattern) {
            vector<int> prefix(pattern.length(), -1);
            int j = -1;
            for (int i = 1; i < pattern.length(); ++i) {
                while (j > -1 && pattern[j + 1] != pattern[i]) {
                    j = prefix[j];
                }
                if (pattern[j + 1] == pattern[i]) {
                    ++j;
                }
                prefix[i] = j;
            }
            return prefix;
        };

        const int n = size(str1), m = size(str2);
        string candidate(n + m - 1, '*');
        auto prefix = getPrefix(str2);
        for (int i = 0, prev = -m; i < size(str1); ++i) {
            if (str1[i] != 'T') {
                continue;
            }
            const int diff = i - prev;
            // 边界自测  令 diff 恰好等于 m，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (diff < m) {
                if (prefix[m - 1] + 1 == m - diff) {
                    for (int j = 0; j < diff; ++j) {
                        candidate[(prev + m) + j] = str2[m - diff + j];
                    }
                } else {
                    return "";
                }
            } else {
                for (int j = 0; j < m; ++j) {
                    candidate[i + j] = str2[j];
                }
            }
            prev = i;
        }
        string result = str2 + '#' + candidate;
        vector<int> idxs;
        for (int i = m + 1; i < size(result); ++i) {
            if (result[i] == '*') {
                result[i] = 'a';
                idxs.emplace_back(i);
            }
        }
        prefix = getPrefix(result);
        deque<int> dq;
        for (int i = m + 1, j = 0; i - (m + 1) < n;) {
            while (!empty(dq) && dq[0] < i) {
                dq.pop_front();
            }
            for (; j < size(idxs) && idxs[j] <= i + (m - 1); ++j) {
                dq.emplace_back(idxs[j]);
            }
            if (str1[i - (m + 1)] == 'F' && prefix[i + (m - 1)] + 1 == m) {
                if (empty(dq)) {
                    return "";
                }
                result[dq.back()] = 'b';
                i += m;
            } else {
                ++i;
            }
        }
        return result.substr(m + 1);
    }
};
}

using Solution = method1::Solution;
