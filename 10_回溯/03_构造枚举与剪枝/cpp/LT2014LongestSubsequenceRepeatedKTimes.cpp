// LeetCode 2014 · 重复 K 次的最长子序列 / Longest Subsequence Repeated k Times · Hard
// 配套笔记  ../LT_2014_回溯_重复_K_次的最长子序列.md
// 手算样例 1（参数列表 → 参考结果）  ["letsleetcode",2] → "let"
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1032
// https://leetcode.cn/problems/longest-subsequence-repeated-k-times/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 仅保留出现次数至少k的字符。按长度BFS扩展候选，对每个候选扫描原串判断能否重复k次作为子序列；升序扩展使同层最后成功者字典序最大。 我们可以先统计字符串中每个字符出现的次数，然后将出现次数大于等于 $k$ 的字符按从小到大的顺序存入一个列表 $cs$ 中。接下来，我们可以使用 BFS 来枚举所有可能的子序列。 我们定义一个队列 $q$，初始时将空字符串放入队列中。然后，我们从队列中取出一个字符串 $cur$，并尝试将每个字符 $c \in cs$ 添加到 $cur$ 的末尾，形成一个新的字符串 $nxt$。如果 $nxt$ 是一个重复 $k$ 次的子序列，我们就将其加入到答案中，并将 $nxt$ 放入队列中继续处理。 我们需要一个辅助函数 $check(t, k)$ 来判断字符串 $t$ 是否是字符串 $s$ 的一个重复 $k$ 次的子序列。
// 设候选字符数a、最长答案L=floor(n/k)<8、实际尝试候选数C，时间O(n·C)，粗略C≤sum(a^i,i=1..L+1)；队列空间O(L·a^L)，另存原串字符数组O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
namespace method1 {
class Solution {
public:
    string longestSubsequenceRepeatedK(string s, int k) {
        auto check = [&](const string& t, int k) -> bool {
            int i = 0;
            for (char c : s) {
                if (c == t[i]) {
                    i++;
                    if (i == t.size()) {
                        if (--k == 0) {
                            return true;
                        }
                        i = 0;
                    }
                }
            }
            return false;
        };
        int cnt[26] = {};
        for (char c : s) {
            cnt[c - 'a']++;
        }

        vector<char> cs;
        for (char c = 'a'; c <= 'z'; ++c) {
            if (cnt[c - 'a'] >= k) {
                cs.push_back(c);
            }
        }

        queue<string> q;
        q.push("");
        string ans;
        while (!q.empty()) {
            string cur = q.front();
            q.pop();
            for (char c : cs) {
                string nxt = cur + c;
                if (check(nxt, k)) {
                    ans = nxt;
                    q.push(nxt);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数、回溯
// 时间 O(n * (n/k)!)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-subsequence-repeated-k-times.cpp
namespace method2 {
// Time:  O(n * (n/k)!)
// Space: O(n)

class Solution {
public:
    string longestSubsequenceRepeatedK(string s, int k) {
        vector<int> cnts(26);
        for (const auto& c : s) {
            ++cnts[c - 'a'];
        }
        string new_s;
        for (const auto& c : s) {
            if (cnts[c - 'a'] < k) {
                continue;
            }
            new_s.push_back(c);
        }
        string result, curr;
        backtracking(new_s, k, &curr, &cnts, &result);
        return result;
    }

private:    
    void backtracking(const string& s, int k, string *curr, vector<int> *cnts, string *result) {
        if (!check(s, k, *curr)) {
            return;
        }
        if (size(*curr) > size(*result)) {
            *result = *curr;
        }
        for (char c = 'z'; c >= 'a'; --c) {;
            if ((*cnts)[c -'a'] < k) {
                continue;
            }
            (*cnts)[c -'a'] -= k;
            curr->push_back(c);
            backtracking(s, k, curr, cnts, result);
            curr->pop_back();
            (*cnts)[c -'a'] += k;
        }
    }

    bool check(const string& s, int k, const string& curr) {
        if (empty(curr)) {
            return true;
        }
        int i = 0;
        for (const auto& c: s) {
            if (curr[i] != c || ++i != size(curr)) {
                continue;
            }
            i = 0, --k;
            if (k == 0) {
                return true;
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
