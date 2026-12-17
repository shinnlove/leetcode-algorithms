// LeetCode 3455 · 最短匹配子字符串 / Shortest Matching Substring · Hard
// 配套笔记  ../LT_3455_二分查找_最短匹配子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["abaacbaecebce","ba*c*ce"] → 8
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1880
// https://leetcode.cn/problems/shortest-matching-substring/
// 题解实现、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// $p$ 恰含两个 $*$，把模式拆成三段字面量 $a$、 $b$、 $c$。 $|s|,|p|≤ 10^5$，不能对每个起点做朴素匹配。 最短匹配由三段在 $s$ 中的出现位置决定：找到 $a$ 的一次出现后，在其右侧找最早的 $b$，再找最早的 $c$。 用 KMP 或 Z 函数预处理三段的全部出现下标，再对 $a$ 的每个出现做双指针推进 $b$、 $c$。长度取 $c$ 的右端减 $a$ 的左端，没有则返回 $-1$。
// 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是 s 和 p 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
namespace method1 {
class Solution {
public:
    int shortestMatchingSubstring(string s, string p) {
        int star = p.find('*');
        int star2 = p.find('*', star + 1);
        string a = p.substr(0, star);
        string b = p.substr(star + 1, star2 - star - 1);
        string c = p.substr(star2 + 1);
        vector<int> A = starts(s, a), B = starts(s, b), C = starts(s, c);
        int ans = s.size() + 1;
        int j = 0, k = 0;
        for (int i : A) {
            while (j < (int) B.size() && B[j] < i + (int) a.size()) {
                ++j;
            }
            if (j == (int) B.size()) {
                break;
            }
            while (k < (int) C.size() && C[k] < B[j] + (int) b.size()) {
                ++k;
            }
            if (k == (int) C.size()) {
                break;
            }
            // ans 是滚动维护的历史最小值。新候选 C[k] + (int) c.size() - i 不能改进时保留原值。
            ans = min(ans, C[k] + (int) c.size() - i);
        }
        return ans > (int) s.size() ? -1 : ans;
    }

private:
    vector<int> starts(const string& s, const string& pat) {
        int n = s.size();
        if (pat.empty()) {
            vector<int> res(n + 1);
            iota(res.begin(), res.end(), 0);
            return res;
        }
        int m = pat.size();
        vector<int> lps(m);
        for (int i = 1, len = 0; i < m;) {
            if (pat[i] == pat[len]) {
                lps[i++] = ++len;
            } else if (len) {
                len = lps[len - 1];
            } else {
                ++i;
            }
        }
        vector<int> res;
        for (int i = 0, j = 0; i < n;) {
            if (s[i] == pat[j]) {
                ++i;
                ++j;
                if (j == m) {
                    res.push_back(i - m);
                    j = lps[j - 1];
                }
            } else if (j) {
                j = lps[j - 1];
            } else {
                ++i;
            }
        }
        return res;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(／s／ + ／p／)，空间 O(／s／ + ／p／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
namespace method2 {
class Solution {
 public:
  int shortestMatchingSubstring(string s, string p) {
    const auto [a, b, c] = split(p);
    const int ns = s.length();
    const int na = a.length();
    const int nb = b.length();
    const int nc = c.length();
    const vector<int> lpsA = getLPS(a + '#' + s);
    const vector<int> lpsB = getLPS(b + '#' + s);
    const vector<int> lpsC = getLPS(c + '#' + s);
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MAX;

    for (int i = 0, j = 0, k = 0; i + nb + nc < ns; ++i) {
      while (i < ns && lpsA[na + 1 + i] != na)
        ++i;
      while (j < ns && (j < i + nb || lpsB[nb + 1 + j] != nb))
        ++j;
      while (k < ns && (k < j + nc || lpsC[nc + 1 + k] != nc))
        ++k;
      if (k == ns)
        break;
      // 2. ans 是滚动维护的历史最小值。新候选 k - i + na 不能改进时保留原值。
      ans = min(ans, k - i + na);
    }

    return ans == INT_MAX ? -1 : ans;
  }

 private:
  // Returns the lps array, where lps[i] is the length of the longest prefix of
  // pattern[0..i] which is also a suffix of this substring.
  vector<int> getLPS(const string& pattern) {
    vector<int> lps(pattern.length());
    for (int i = 1, j = 0; i < pattern.length(); ++i) {
      while (j > 0 && pattern[j] != pattern[i])
        j = lps[j - 1];
      if (pattern[i] == pattern[j])
        lps[i] = ++j;
    }
    return lps;
  }

  tuple<string, string, string> split(const string& p) {
    const int i = p.find('*');
    const int j = p.find('*', i + 1);
    return {p.substr(0, i), p.substr(i + 1, j - i - 1), p.substr(j + 1)};
  }
};
}

using Solution = method1::Solution;
