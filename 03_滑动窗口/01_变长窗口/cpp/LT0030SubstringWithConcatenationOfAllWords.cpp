// LeetCode 30 · 串联所有单词的子串 / Substring with Concatenation of All Words · Hard
// 03_滑动窗口 / 01_变长窗口 · 全局 #174
// https://leetcode.cn/problems/substring-with-concatenation-of-all-words/
// 哈希表 + 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 滑动窗口
// 串联子串的长度固定为 $n· k$。若枚举 $s$ 的每个起点再判断该窗口是否为 $words$ 的某个排列，每个窗口还需切成 $n$ 段，时间约为 $O(mnk)$。在 $m ≤ 10^4$、 $n ≤ 5000$、 $k ≤ 30$ 的范围下无法通过。 单词等长，合法窗口的起点必然落在模 $k$ 的同一剩余类中，且相邻窗口只相差一个单词。因此词频可以用哈希表沿窗口差分维护，而不必每个起点重新统计。对齐方式只有 $k$ 种。 为此对每个余数 $i \in [0, k)$ 维护一个滑动窗口：右端每次纳入一个长为 $k$ 的词；词不在 $cnt$ 中则整窗作废；某词次数过多则收缩左端；窗口恰好含 $n$ 个词时记下左端。每个字符进出窗口常数次，总时间 $O(mk)$。 我们用哈希表 $cnt$ 统计 $words$ 中每个单词出现的次数，用哈希表 $cnt1$ 统计当前滑动窗口中每个单词出现的次数。
// 时间复杂度 O(mk)，空间复杂度 O(nk)。其中 m 和 n 分别是字符串 s 和字符串数组 words 的长度，而 k 是字符串数组 words 中单词的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
namespace method1 {
class Solution {
public:
    vector<int> findSubstring(string s, vector<string>& words) {
        unordered_map<string, int> cnt;
        for (const auto& w : words) {
            cnt[w]++;
        }

        vector<int> ans;
        int m = s.length(), n = words.size(), k = words[0].length();

        for (int i = 0; i < k; ++i) {
            int l = i, r = i;
            unordered_map<string, int> cnt1;
            while (r + k <= m) {
                string t = s.substr(r, k);
                r += k;

                if (!cnt.contains(t)) {
                    cnt1.clear();
                    l = r;
                    continue;
                }

                cnt1[t]++;

                while (cnt1[t] > cnt[t]) {
                    string w = s.substr(l, k);
                    if (--cnt1[w] == 0) {
                        cnt1.erase(w);
                    }
                    l += k;
                }

                if (r - l == n * k) {
                    ans.push_back(l);
                }
            }
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
